package com.qa.opencart.tests;
import com.github.javafaker.Faker;
import com.google.gson.JsonObject;
import com.qa.opencart.base.BaseApiTest;
import com.qa.opencart.models.UserRequest;
import com.qa.opencart.pages.Payload;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.RestAssured;
import io.restassured.RestAssured.*;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.apache.http.client.methods.RequestBuilder;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import java.util.ArrayList;
import java.util.List;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;


import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class Users_Data_API extends BaseApiTest {
    private final String uniqueValue = String.valueOf(System.currentTimeMillis());
    private String token;
    @BeforeClass
    public void setupUserApiTest() {
        token = getRequiredProperty("gorest_bearer_token");
    }

    @DataProvider(name = "UserDataProvider_Data")
    public Object[][] getUsersData() {
        return new Object[][]{{"piyush wadhwa " + uniqueValue,
       "piyush" + uniqueValue + "@example.com",
        "male",
        "active"},
                {"riti chawla " + uniqueValue,
                        "riti" + uniqueValue + "@example.com",
                        "female",
                        "active"}};
    }


    @Test(priority = 1, dataProvider = "UserDataProvider_Data", description = "Creates a user with valid data using POST /users and validates the response status, headers, and body")
    @Severity(SeverityLevel.CRITICAL)
    public void createUserApiTest(String createdUserName , String createdUserEmail, String createdUserGender , String createdUserStatus ) {
        //validate create_Users API is working or not
        // methods to verify the API : Given , When, Then
        String userPayload = Payload.userData(createdUserName, createdUserEmail, createdUserGender, createdUserStatus);
        RestAssured.baseURI = "https://gorest.co.in/public/v2/";
        String response = given().auth().oauth2(token)
                .header("Content-Type", "application/json")
                .body(userPayload)
                .when()
                .post("/users")
                .then()
                .assertThat()
                .statusCode(201)
                .time(lessThan(3000L))
                .header("Content-Type", containsString("application/json"))
                .header("Location", matchesPattern("https://gorest.co.in/public/v2/users/\\d+"))
                .header("Cache-Control", containsString("max-age=0"))
                .header("x-content-type-options", equalTo("nosniff"))
                .header("x-frame-options", equalTo("SAMEORIGIN"))
//                .header("x-request-id", matchesPattern("^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$"))
//                .header("x-ratelimit-limit", matchesPattern("\\d+"))
//                .header("x-ratelimit-remaining", matchesPattern("\\d+"))
                .body("id", notNullValue())
                .body("id", instanceOf(Integer.class))
                .body("id", greaterThan(0))
                .body("name", instanceOf(String.class))
                .body("name", matchesPattern("^[a-zA-Z ]+\\d+$"))
                .body("name", equalTo(createdUserName))
                .body("email", instanceOf(String.class))
                .body("email", matchesPattern("^[a-zA-Z]+\\d+@example\\.com$"))
                .body("email", equalTo(createdUserEmail))
                .body("gender", instanceOf(String.class))
                .body("gender", anyOf(equalTo("male"), equalTo("female")))
                .body("gender", equalTo(createdUserGender))
                .body("status", instanceOf(String.class))
                .body("status", anyOf(equalTo("active"), equalTo("inactive")))
                .body("status", equalTo(createdUserStatus))
                .extract()
                .response().asString();
        JsonPath jPath= new  JsonPath(response);
        System.out.println("Created user reponse : " + response);
        int createdUserId =jPath.getInt("id");
        System.out.println("Created User ID: " + createdUserId);

//        Integer createdUserId = response.path("id");
//        Payload.saveCreatedUserId(createdUserEmail, createdUserId);
//        System.out.println("Response as json / string "+ response.asString());
//        Assert.assertTrue(
//                response.getHeader("Location").endsWith("/" + createdUserId),
//                "Location header should end with created user id"
        //);
    }

    @Test(priority = 2, description = "Retrieves all users using GET /users and validates the response list and required user fields")
    @Severity(SeverityLevel.CRITICAL)
    public void listOfUserApiTest() {
        RestAssured.baseURI = "https://gorest.co.in/public/v2/";
        given().auth().oauth2(token)
                .header("Content-Type", "application/json")
                .when()
                .get("/users")
                .then()
                .assertThat()
                .statusCode(200)
                .time(lessThan(3000L))
                .body("$", instanceOf(List.class))
                .body("size()", greaterThan(0))
                .body("id", everyItem(notNullValue()))
                .body("name", everyItem(notNullValue()))
                .body("email", everyItem(notNullValue()))
                .body("gender", everyItem(notNullValue()))
                .body("status", everyItem(notNullValue()));
    }

    @Test(priority = 3, dataProvider = "UserDataProvider_Data", dependsOnMethods = "createUserApiTest", description = "Retrieves a created user using GET /users/{userId} and validates the returned user data")
    @Severity(SeverityLevel.CRITICAL)
    public void getUserCreatedApiTest(String createdUserName , String createdUserEmail, String createdUserGender , String createdUserStatus) {
        Integer createdUserId = Payload.getCreatedUserId(createdUserEmail);
        RestAssured.baseURI = "https://gorest.co.in/public/v2/";
        given().auth().oauth2(token)
                .header("Content-Type", "application/json")
                .when()
                .get("/users/{userId}", createdUserId)// path paramter
                .then()
                .assertThat()
                .statusCode(200)
                .time(lessThan(3000L))
                .body("id", equalTo(createdUserId))
                .body("name", equalTo(createdUserName))
                .body("email", equalTo(createdUserEmail))
                .body("gender", equalTo(createdUserGender))
                .body("status", equalTo(createdUserStatus));
    }
    @Test(priority = 4, dataProvider = "UserDataProvider_Data", dependsOnMethods = "getUserCreatedApiTest", description = "Updates a created user using PUT /users/{userId} and validates the updated name and status")
    @Severity(SeverityLevel.CRITICAL)
    public void updateUserApiTest(String createdUserName , String createdUserEmail, String createdUserGender , String createdUserStatus) {
        Integer createdUserId = Payload.getCreatedUserId(createdUserEmail);
        String updatedUserName = createdUserName + " updated";
        String updatedUserStatus = "inactive";
        RestAssured.baseURI = "https://gorest.co.in/public/v2/";
        String userUpdatePayload = Payload.userUpdateData(updatedUserName, updatedUserStatus);
        given().auth().oauth2(token)
                .header("Content-Type", "application/json")
                .body(userUpdatePayload)
                .when()
                .put("/users/{userId}", createdUserId)
                .then()
                .assertThat()
                .statusCode(200)
                .time(lessThan(3000L))
                .body("id", equalTo(createdUserId))
                .body("name", equalTo(updatedUserName))
                .body("email", equalTo(createdUserEmail))
                .body("gender", equalTo(createdUserGender))
                .body("status", equalTo(updatedUserStatus));
    }
    @Test(priority = 5, dataProvider = "UserDataProvider_Data", dependsOnMethods = "updateUserApiTest", description = "Retrieves the updated user using GET /users/{userId} and validates that the changes persisted")
    @Severity(SeverityLevel.CRITICAL)
    public void getUpdatedUserCreatedApiTest(String createdUserName , String createdUserEmail, String createdUserGender , String createdUserStatus) {
        Integer createdUserId = Payload.getCreatedUserId(createdUserEmail);
        String updatedUserName = createdUserName + " updated";
        String updatedUserStatus = "inactive";
        RestAssured.baseURI = "https://gorest.co.in/public/v2/";
        String getUpdatedValues=given().auth().oauth2(token)
                .header("Content-Type", "application/json")
                .when()
                .get("/users/{userId}", createdUserId)// path paramter
                .then()
                .assertThat()
                .statusCode(200)
                .time(lessThan(3000L))
                .body("id", equalTo(createdUserId))
                .body("name", equalTo(updatedUserName))
                .body("email", equalTo(createdUserEmail))
                .body("gender", equalTo(createdUserGender))
                .body("status", equalTo(updatedUserStatus))
                .extract().response().asString();
        JsonPath jsonPath = new JsonPath(getUpdatedValues);
        String actualUpdatedValue1=jsonPath.getString("name");
        System.out.println("actualUpdatedValue1=    "+actualUpdatedValue1);
        //assertion testing framewroks : 1. Junit and TestNg
        Assert.assertEquals( actualUpdatedValue1, updatedUserName, "=======CREATED USER NAME IS NOT GETTING UPDATED THROUGH THE UPDATE ( PUT )========");
    }
    @Test(priority = 6, dataProvider = "UserDataProvider_Data", dependsOnMethods = "getUpdatedUserCreatedApiTest", description = "Deletes the created user using DELETE /users/{userId} and verifies that a subsequent GET returns 404")
    @Severity(SeverityLevel.CRITICAL)
    public void deleteUserApiTest(String createdUserName , String createdUserEmail, String createdUserGender , String createdUserStatus) {
        Integer createdUserId = Payload.getCreatedUserId(createdUserEmail);
        RestAssured.baseURI = "https://gorest.co.in/public/v2/";
        Response deleteResponse = given().auth().oauth2(token)
                .header("Content-Type", "application/json")
                .when()
                .delete("/users/{userId}", createdUserId)
                .then()
                .assertThat()
                .statusCode(204)
                .time(lessThan(3000L))
                .extract()
                .response();

        Assert.assertTrue(deleteResponse.asString().isEmpty(), "Delete response body should be empty for 204 response");

        given().auth().oauth2(token)
                .header("Content-Type", "application/json")
                .when()
                .get("/users/{userId}", createdUserId)
                .then()
                .assertThat()
                .statusCode(404)
                .body("message", equalTo("Resource not found"));

        Payload.removeCreatedUserId(createdUserEmail);
    }

    @Test(description = "Parses a mock course JSON response with JsonPath and reads event and pagination data")
    public void mockResponseCheck(){
        JsonPath js=new JsonPath(Payload.coursePrice());
        int count=js.getInt("data.size()");
        System.out.println("count="+count);
        int pagecount=js.getInt("pagination.totalPages");
        System.out.println("pagecount="+pagecount);
        String dataTitle=js.get("data[1].title");
        System.out.println("dataTitle="+dataTitle);
        for(int i=0;i<count;i++){
            String dataTitlesNames =js.get("data["+i+"].title");
            int dataPrices=js.getInt("data["+i+"].price");
            System.out.println("dataTitlesNames="+dataTitlesNames);
            System.out.println("dataPrices="+dataPrices);
        }

    }
    // This is practice api test for path paramter
    @Test(description = "Retrieves pets filtered by availability using GET /pet/findByStatus with a status query parameter")
    public void postmanJobsTest(){
        RestAssured.baseURI = "https://petstore3.swagger.io/api/v3/";
        given().pathParam("petStatus","available")
                .when().get("pet/findByStatus?status={petStatus}")
                .then().log().all().statusCode(200);

    }
    @Test(description = "Validates the filtered pet response status, headers, response time, IDs, and category data")
    public void postmanJobsTest2(){
        RestAssured.baseURI = "https://petstore3.swagger.io/api/v3/";
        given().pathParam("petStatus","available")
                .when().get("pet/findByStatus?status={petStatus}")
                .then().log().all()
                .statusCode(200)
                .statusLine("HTTP/1.1 200 OK")
                .body("id", hasItems(100, 705737037, 222050969, 404078024, 987654, 1794746857618L, 1794752472679L, 81663, 1794761227, 1794761622, 987654321, 1794764843, 99, 15, -886591636, 667, 2, 123))
                .body("category.name",hasItem("Dogs"))
                .header("Content-Type", "application/json")
                .time(lessThan(3000L));

    }

    /**
     * How ro extract or parse the json from the API response
     * We will be using the class called JSonPath Class
     */
    @Test(description = "Extracts pet names from a filtered response using JsonPath")
    public void postmanJobsJsonExtractTest(){
        RestAssured.baseURI = "https://petstore3.swagger.io/api/v3/";
        String response =given().pathParam("petStatus","available")
                .when().get("pet/findByStatus?status={petStatus}")
                .then().extract().response().asString();

        JsonPath jsonPath = new JsonPath(response);
        String allNames=jsonPath.getString("name");
        System.out.println("allNames from the reponse ="+allNames); // get all the name in form of array
        String particularName=jsonPath.getString("name[3]");
        System.out.println("particularName from the array ="+particularName);// get particular name from the array
        String nestedNames=jsonPath.getString("category.name[2]");
        System.out.println("nestedNames from the array object reponse ="+nestedNames);// get names from the nexted aray object reponse



    }

    /**
     * This test is using the POJO class for creation of user using
     * Getter and Setter ojbjects
     */
    @Test(description = "Creates a user by serializing a UserRequest POJO as the POST /users request body")
    public void userDataUsingPojoTest(){
        UserRequest userRequest = new UserRequest();// class ko initalize karna hai with object
        userRequest.setName("piyush " + uniqueValue);
        userRequest.setEmail("piyush"+ uniqueValue +"@gmail.com");
        userRequest.setGender("female");
        userRequest.setStatus("active");

        RestAssured.baseURI = "https://gorest.co.in/public/v2/";
         given().auth().oauth2(token)
                .header("Content-Type", "application/json")
                .body(userRequest)
                .when()
                .post("/users")
                .then().log().all().statusCode(201);

    }

    @Test(description = "Creates multiple users by iterating over UserRequest POJOs and sending individual POST /users requests")
    public void userDataUsingPojoArrayTest(){
        UserRequest userRequest = new UserRequest();
        userRequest.setName("piyush " + uniqueValue);
        userRequest.setEmail("piyush"+ uniqueValue +"@gmail.com");
        userRequest.setGender("male");
        userRequest.setStatus("active");
        //Creation for user data 2
        UserRequest userRequest2 = new UserRequest();

        userRequest2.setName("riti " + uniqueValue);
        userRequest2.setEmail("riti"+ uniqueValue +"@gmail.com");
        userRequest2.setGender("female");
        userRequest2.setStatus("active");
        // creation of user data 3
        UserRequest userRequest3 = new UserRequest();
        userRequest3.setName("rahul " + uniqueValue);
        userRequest3.setEmail("rahul"+ uniqueValue +"@gmail.com");
        userRequest3.setGender("male");
        userRequest3.setStatus("active");
        // creating an array list which will store the data for all 3 users
        List<UserRequest> userRequests = new ArrayList<UserRequest>();
        userRequests.add(userRequest);
        userRequests.add(userRequest2);
        userRequests.add(userRequest3);

        // API end point does not supoort the array end point so we added a loop which will
        //iterate through our array objects one by one
        for (UserRequest ud : userRequests) {

            RestAssured.baseURI = "https://gorest.co.in/public/v2/";
            given().auth().oauth2(token)
                    .header("Content-Type", "application/json")
                    .body(ud)
                    .when()
                    .post("/users")
                    .then().log().all().statusCode(201);
        }
    }

    @Test(description = "Deserializes the GET /users response into UserRequest objects and reads user fields")
    public void desrialisationUserList() {
        RestAssured.baseURI = "https://gorest.co.in/public/v2/";
        UserRequest[] userdata =given().auth().oauth2(token)
                .header("Content-Type", "application/json")
                .when()
                .get("/users")
                .then().log().all().extract().as(UserRequest[].class);
        System.out.println("userData lenth : " +  userdata.length);
        System.out.println("userData email :" + userdata[9].getEmail());
        System.out.println("userData Gender :" + userdata[9].getGender());
        System.out.println("userData Id :" + userdata[9].getId());
    }
    @Test
    public void reponseSpecTest(){
        ResponseSpecBuilder responseBuilder= new ResponseSpecBuilder();
        responseBuilder.expectStatusCode(200);
        responseBuilder.expectStatusLine("HTTP/1.1 200 OK");
        responseBuilder.expectContentType("application/json");

        ResponseSpecification responseSpecification = responseBuilder.build();


        RestAssured.baseURI = "https://gorest.co.in/public/v2/";
         given().auth().oauth2(token)
                .header("Content-Type", "application/json")
                .when()
                .get("/users")
                .then().spec(responseSpecification)
                 .log().all();
    }
    @Test
    public void requestSpecBuilderTest(){
        RequestSpecBuilder requestBuilder= new RequestSpecBuilder();
        requestBuilder
                .setBaseUri("https://gorest.co.in/public/v2/")
                .setContentType("application/json")
                .setBasePath("/users");

        RequestSpecification requestSpecification = requestBuilder.build();
        //list of all users
        given()
                .spec(requestSpecification)
                .when().get()
                .then().log().all().statusCode(200);

    }
    @Test
    public void jsonStructureValidationTest(){
        RequestSpecBuilder requestBuilder= new RequestSpecBuilder();
        requestBuilder
                .setBaseUri("https://gorest.co.in/public/v2/")
                .setContentType("application/json")
                .setBasePath("/users");

        RequestSpecification requestSpecification = requestBuilder.build();
        //list of all users
        given()
                .spec(requestSpecification)
                .when().get()
                .then()
                .body(matchesJsonSchemaInClasspath("productSchema.json"))
                .log().all().statusCode(200);
    }

    @Test
    public void jsonObjectClassDataTest(){
        JSONObject userdata = new JSONObject();
        userdata.put("name", "piyush");
        userdata.put("email", "piyush"+ uniqueValue +"@gmail.com");
        userdata.put("gender", "male");
        userdata.put("status", "active");

        RestAssured.baseURI = "https://gorest.co.in/public/v2/";
        given().auth().oauth2(token)
                .header("Accept", "application/json")
                .header("Content-Type", "application/json")
                .body(userdata.toString())
                .when()
                .post("/users")
                .then().log().all().statusCode(201);
    }
    @Test
    public void fakerDataTest(){
        Faker faker = new Faker();
        UserRequest userdata = new UserRequest();
        userdata.setName(faker.name().fullName());
        userdata.setEmail(faker.internet().emailAddress());
        userdata.setGender("Male");
        userdata.setStatus("active");

        RestAssured.baseURI = "https://gorest.co.in/public/v2/";
        given().auth().oauth2(token)
                .header("Accept", "application/json")
                .header("Content-Type", "application/json")
                .body(userdata)
                .when()
                .post("/users")
                .then().log().all().statusCode(201);
    }





}
