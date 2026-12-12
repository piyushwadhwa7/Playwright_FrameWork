# REST Assured (Java) — Technical Interview Reference, 2-5 Years Experience

> **Version context before anything else.** The assignment asked for "REST Assured 5.x". That is now behind the curve. As of late 2026 the current stable release is **7.0.0, released 2026-11-27**; 6.3.0 was released 2026-10-23 — [REST Assured official site, News](https://rest-assured.io/). The **DSL itself (`given()/when()/then()`, specs, matchers, auth, object mapping) is unchanged from 5.x through 7.x** — what changed is the *dependency layout*. 5.5.x is still extremely common in real projects because **Spring Boot 3's dependency management pins `rest-assured` to 5.5.x** — [REST Assured 7.0 release notes](https://rest-assured.io/release-notes/7-0/). So: write 5.x-style code in the interview, but be able to say what 6.3/7.0 changed. That single point will put a candidate ahead of the listicle crowd.

---

## Key Question 1 — The 13 named topics: definition, syntax, why, and interviewer follow-ups

### Takeaway
All 13 topics map onto documented REST Assured/HTTP behaviour, and for each there is one specific "probe" an interviewer uses to tell a memoriser from a practitioner (e.g. "is PATCH idempotent?", "what happens if you remove the static import?", "why did your assertion pass when the field was missing?"). The highest-risk topics for wrong revision material are **#9 JSON schema validation** (candidate wrote "JsonStructure" — see below), **#12 idempotency** (PATCH), and **#7 deserialization** (confusing `as()` with `jsonPath()`).

### Cited Findings

#### Topic 1 — API responses and status codes
- REST Assured asserts the status code in the `then()` block; it also supports Hamcrest matchers on the status line and status code: `get("/x").then().statusCode(200)`, and status-conditional logging exists via `log().ifStatusCodeIsEqualTo(302)` and `log().ifStatusCodeMatches(matcher)` — [Usage wiki, Logging](https://github.com/rest-assured/rest-assured/wiki/Usage)
- `ErrorLoggingFilter` is defined as "a filter that'll print the response body if an error occurred (**status code is between 400 and 500**)" — [Usage wiki, Filters](https://github.com/rest-assured/rest-assured/wiki/Usage). Useful concrete detail: it is a 4xx/5xx filter, not an exception filter.
- Code:
  ```java
  given()
      .baseUri("https://reqres.in/api")
  .when()
      .get("/users/2")
  .then()
      .statusCode(200)
      .statusLine(containsString("OK"))
      .contentType(ContentType.JSON)
      .time(lessThan(2000L));   // response time assertion, see "Measuring Response Time"
  ```
- Status-code knowledge interviewers actually test (classic grid): 200 OK, 201 Created (POST that created a resource; expect a `Location` header), 202 Accepted (async), 204 No Content (successful DELETE/PUT with empty body), 301/302 (moved/found), 304 Not Modified (conditional GET with `If-None-Match`), 400 Bad Request (malformed payload/validation), 401 Unauthorized (**missing or bad credentials — authentication**), 403 Forbidden (**authenticated but not permitted — authorization**), 404 Not Found, 405 Method Not Allowed, 409 Conflict (duplicate create), 415 Unsupported Media Type (**wrong `Content-Type` header**), 422 Unprocessable Entity (semantic validation failure, common in REST APIs), 429 Too Many Requests (rate limit), 500 Internal Server Error, 502/503/504 (gateway/unavailable/timeout).

**Follow-ups interviewers ask after Topic 1**
1. "401 vs 403 — which one for an expired token?" (401; the token is an authentication credential. 403 is a valid identity lacking permission.)
2. "DELETE an already-deleted resource — 204 or 404? Which does idempotency require?" (Either is defensible; idempotency is about *server state*, not the response code. See Topic 12.)
3. "POST created something — what else do you assert besides 201?" (`Location` header, the generated id in the body, then a follow-up GET to prove persistence.)
4. "Your test asserts 200 but the API returns 201 — why did it still pass?" (It wouldn't; but if the assertion is written as `body(...)` only, or inside `extract()` without `then()`, nothing is validated. See Gotchas.)
5. "415 vs 400 — what's the difference?" (415 = server refuses the media type of the payload; 400 = media type OK, content invalid.)
6. "How do you assert a response time SLA?" (`then().time(lessThan(2000L))` — the "Measuring Response Time" section of the Usage wiki.)

#### Topic 2 — Query parameters
- "REST Assured will automatically try to determine which parameter type (i.e. query or form parameter) based on the HTTP method. In case of GET query parameters will automatically be used and in case of POST form parameters will be used" — [Usage wiki, Parameters](https://github.com/rest-assured/rest-assured/wiki/Usage). **This is the single most-asked gotcha on `param()` vs `queryParam()`.**
- To be explicit in a POST/PUT: `given().formParam("formParamName","value1").queryParam("queryParamName","value2").when().post("/something")` — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)
- Multi-value query params: varargs `given().param("myList", "value1", "value2")` or a `List<String>` — [Usage wiki, Multi-value parameter](https://github.com/rest-assured/rest-assured/wiki/Usage)
- No-value parameter is legal: `given().param("paramName")` — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)
- Params can also be hard-coded in the URL: `when().get("/name?firstName=John&lastName=Doe")` — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)
- Non-String values: "REST Assured turns every parameter value into a string before it sends the request. Strings, numbers, booleans, enums, `UUID`s and similar simple types are sent using `toString()`. **As of REST Assured 6.1.0, all `java.time` values are sent the same way**, so you get ISO-8601 dates and times in the URL." Any other object is serialized with the configured object mapper — [Usage wiki, Parameter values that aren't strings](https://github.com/rest-assured/rest-assured/wiki/Usage)
- Code:
  ```java
  given()
      .queryParam("page", 2)
      .queryParam("per_page", 6)
      .queryParams(Map.of("sort", "name", "order", "asc"))   // map overload
  .when()
      .get("https://reqres.in/api/users")
  .then()
      .statusCode(200)
      .body("page", equalTo(2));
  ```
- URL encoding is automatic and can be disabled: see "URL Encoding" — "In some cases though it may be useful to turn URL Encoding off... To prevent double URL encoding you need to tell Rest Assured to disable it's URL encoding" (`given().urlEncodingEnabled(false)`) — [Usage wiki, URL Encoding](https://github.com/rest-assured/rest-assured/wiki/Usage)

**Follow-ups**
1. "`param()` vs `queryParam()` vs `formParam()` — when does `param()` do the wrong thing?" (On POST/PUT it becomes a *form* param; if the API expects `?x=y` on a POST you must use `queryParam()`.)
2. "How do you send the same query param twice (`?id=1&id=2`)?" (varargs or a `List`.)
3. "Your param value contains a space / `+` / `%` and the request fails — why?" (double URL-encoding; disable with `urlEncodingEnabled(false)`.)
4. "Can you mix query params in the URL string and `queryParam()`?" (Yes, they merge.)
5. "Where do you put query params if you're using a shared `RequestSpecification`?" (`RequestSpecBuilder.addQueryParam(..)`.)

#### Topic 3 — Path parameters
- Two flavours. **Unnamed (index-based)**: `post("/reserve/{hotelId}/{roomNumber}", "My Hotel", 23);` — "These kinds of path parameters are referred to 'unnamed path parameters' in REST Assured since they are index based (`hotelId` will be equal to 'My Hotel' since it's the first placeholder)" — [Usage wiki, Path parameters](https://github.com/rest-assured/rest-assured/wiki/Usage)
- **Named**: `given().pathParam("hotelId","My Hotel").pathParam("roomNumber",23).when().post("/reserve/{hotelId}/{roomNumber}")` — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)
- "As of version 2.8.0 you can **mix** unnamed and named path parameters" — e.g. `given().pathParam("hotelId","My Hotel").when().post("/reserve/{hotelId}/{roomNumber}", 23)` — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)
- Why: "Path parameters makes it easier to read the request path as well as enabling the request path to easily be re-usable in many tests with different parameter values" — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)
- "Note that specifying **too few or too many parameters will result in an error message**. For advanced use cases you can add, change, remove (even redundant path parameters) from a filter" — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)

**Follow-ups**
1. "Difference between a path param and a query param — conceptually, not syntactically?" (Path param identifies a resource and is part of the resource URI; query param filters/sorts/pages a collection. Path params are typically mandatory, query params optional.)
2. "What happens if you pass 2 path params but the template has 3 placeholders?" (Error at request time — documented.)
3. "Show me the index-based form." (Most candidates only know `pathParam()`; the varargs form in `get("/users/{id}", 5)` is the quick one and appears on the project home page: `get("/lotto/{id}", 5)` — [rest-assured.io](https://rest-assured.io/).)
4. "How would you parameterise the path from a TestNG DataProvider?" (see Key Question 8.)

#### Topic 4 — `JSONObject` class (org.json)
- **Important framing for the interview: `org.json.JSONObject` is NOT part of REST Assured.** It is a third-party JSON library (the reference "org.json" implementation, Maven coordinates `org.json:json`) that testers commonly use to *build a request payload by hand*. REST Assured's own documented ways to build a body are: a raw `String`, a `File`, a `Map`, or a POJO via the object mapper — [Usage wiki, Object Mapping / Serialization](https://github.com/rest-assured/rest-assured/wiki/Usage)
- Code (what the interviewer expects to see):
  ```java
  JSONObject body = new JSONObject();
  body.put("name", "morpheus");
  body.put("job", "leader");

  JSONArray skills = new JSONArray();
  skills.put("java");
  skills.put("api");
  body.put("skills", skills);

  JSONObject address = new JSONObject();
  address.put("city", "Pune");
  body.put("address", address);          // nesting

  given()
      .contentType(ContentType.JSON)
      .body(body.toString())             // <-- .toString() matters
  .when()
      .post("https://reqres.in/api/users")
  .then()
      .statusCode(201)
      .body("name", equalTo("morpheus"));
  ```
- **The gotcha**: `body(jsonObject)` without `.toString()` makes REST Assured hand the object to the configured object mapper (Jackson/Gson), which serialises `JSONObject`'s internal `map` field — producing wrong JSON or an exception. Pass `body.toString()`. (Derived from the documented rule that non-String bodies go through the object mapper — [Usage wiki, Serialization](https://github.com/rest-assured/rest-assured/wiki/Usage).)
- `JSONObject` is backed by a `HashMap`, so **key order is not preserved**; don't assert on the raw request string.

**Follow-ups**
1. "Is `JSONObject` part of REST Assured?" (No — `org.json`, a separate dependency.)
2. "Why `.toString()`?" (above.)
3. "`JSONObject` vs `HashMap` vs POJO for a payload — which do you prefer and why?" (POJO for stable contracts + reuse + compile-time safety; `HashMap`/`JSONObject` for quick negative tests where you need a *deliberately malformed or partial* payload, e.g. missing a required field or sending a wrong type — a POJO can't easily express "field absent".)
4. "How do you build a nested array of objects with `JSONObject`?" (`JSONArray` of `JSONObject`s, as above.)
5. "How do you read a JSON file into a `JSONObject`?" (`new JSONObject(new String(Files.readAllBytes(Path.of("payload.json"))))` — or skip it and pass `body(new File("payload.json"))`, which REST Assured supports directly.)
6. "Difference between `org.json.JSONObject` and `com.google.gson.JsonObject` / Jackson's `ObjectNode`?" (Different libraries; Jackson/Gson are the ones REST Assured itself uses for POJO mapping.)

#### Topic 5 — POJO classes, and Topic 6 — getters and setters
- The wiki's canonical POJO is exactly the shape an interviewer wants to see — a private field plus a getter and a setter:
  ```java
  public class Message {
      private String message;
      public String getMessage() { return message; }
      public void setMessage(String message) { this.message = message; }
  }
  ```
  — [Usage wiki, Serialization](https://github.com/rest-assured/rest-assured/wiki/Usage)
- Serialising a POJO into the request: "In this example REST Assured will serialize the object to JSON since the request content-type is set to 'application/json'. It will first try to use Jackson if found in classpath and if not Gson will be used. If you change the content-type to 'application/xml' REST Assured will serialize to XML using JAXB." — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)
  ```java
  Message message = new Message();
  message.setMessage("My message");
  given().contentType("application/json").body(message).when().post("/message");
  ```
- The documented fallback order when **no** content-type is set: (1) Jackson 3 databind, (2) Jackson 2 databind, (3) Jackson databind, (4) Gson, (5) Johnzon, (6) JSON-B via Eclipse Yasson, (7) XML via Jakarta EE, (8) XML via JAXB — [Usage wiki, Content-Type based Serialization](https://github.com/rest-assured/rest-assured/wiki/Usage)
- **Why getters/setters matter mechanically**: Jackson/Gson/JAXB discover properties reflectively. Jackson's default visibility uses **public getters/setters** to derive property names (`getMessage()` → `"message"`). Hence the hard rules an interviewer probes for:
  - A POJO used for **deserialization** needs a **public no-argument constructor** (Jackson can't instantiate it otherwise unless you annotate `@JsonCreator`). Adding only a parameterised constructor silently breaks `as()`.
  - Naming must follow JavaBean convention; `getmessage()` or `message()` won't be picked up by default.
  - `boolean` getters are `isActive()` → property `active`.
  - Field name ≠ JSON key → `@JsonProperty("user_name") private String userName;`
  - Unknown JSON fields → Jackson throws `UnrecognizedPropertyException`; fix with `@JsonIgnoreProperties(ignoreUnknown = true)` on the class, or globally via `FAIL_ON_UNKNOWN_PROPERTIES=false`.
  - Nested JSON → nested POJO type; JSON array → `List<T>`.
  - Lombok `@Data` / `@Getter @Setter @NoArgsConstructor @AllArgsConstructor` generates all of this; be ready to say that `@Data` = getters + setters + `toString` + `equals`/`hashCode` + `@RequiredArgsConstructor`, and that `@Data` alone does **not** give you a no-arg constructor if you have final fields.
  - Java `record`s are immutable with accessor methods named `message()` (not `getMessage()`); Jackson 2.12+ supports records for both directions, but a record cannot be used where a framework needs setters.
- Why POJOs at all: compile-time safety, refactor-safety, reuse of the same model for request and response, and automatic (de)serialization instead of string surgery.

**Follow-ups (these two topics are always probed together)**
1. "Why does your POJO need a default constructor?" (Jackson instantiates then calls setters.)
2. "What happens if I delete the setters?" (Deserialization of that property fails/leaves it null unless field visibility is configured or `@JsonProperty` is on the field.)
3. "What if I delete the getters?" (Serialization omits the property — your POST body loses the field. This is a great "why did my request go out empty?" story.)
4. "JSON key is `first_name`, field is `firstName` — what do you do?" (`@JsonProperty`, or a Jackson `PropertyNamingStrategies.SNAKE_CASE`. The wiki shows the Gson equivalent: `setFieldNamingPolicy(LOWER_CASE_WITH_UNDERSCORES)` via `objectMapperConfig().gsonObjectMapperFactory(..)` — [Usage wiki, Configuration](https://github.com/rest-assured/rest-assured/wiki/Usage).)
5. "API added a new field — does your test break?" (Only if `FAIL_ON_UNKNOWN_PROPERTIES` is on. Mention `@JsonIgnoreProperties(ignoreUnknown=true)`.)
6. "POJO vs Map — which and why?" (as in Topic 4.)
7. "Do you use Lombok? What does `@Data` expand to?"
8. "Can you use a record as a REST Assured POJO?"

#### Topic 7 — Deserialization
- Definition: converting the response payload (JSON/XML) into Java objects. REST Assured's entry point is `as()`:
  `Message message = get("/message").as(Message.class);` — "For this to work the response content-type must be 'application/json' (or something that contains 'json')" — [Usage wiki, Content-Type based Deserialization](https://github.com/rest-assured/rest-assured/wiki/Usage)
- Same code works for XML if the server returns `application/xml` — "you wouldn't have to change the code at all" — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)
- **Explicit mapper**, when several are on the classpath or the content-type is unhelpful: `Message message = get("/message").as(Message.class, ObjectMapperType.GSON);` — [Usage wiki, Using an Explicit Deserializer](https://github.com/rest-assured/rest-assured/wiki/Usage)
- **Custom content-type** (e.g. `application/something`): register a parser — `expect().parser("application/something", Parser.XML).when().get("/message").as(Message.class)` or `expect().defaultParser(Parser.XML)...` — [Usage wiki, Custom Content-Type Deserialization](https://github.com/rest-assured/rest-assured/wiki/Usage)
- **Generics / collections**: "REST Assured 3.3.0 introduced the `io.restassured.mapper.TypeRef` class that allows you to de-serialize the response to a container with a generic type":
  ```java
  List<Map<String, Object>> products = get("/products").as(new TypeRef<List<Map<String, Object>>>() {});
  assertThat(products, hasSize(2));
  ```
  "Note that currently this only works for JSON responses." — [Usage wiki, Deserialization with Generics](https://github.com/rest-assured/rest-assured/wiki/Usage)
- Alternative for a list without `TypeRef`: `List<User> users = response.jsonPath().getList("data", User.class);`
- Array form: `User[] users = response.as(User[].class);` then `Arrays.asList(...)`.
- 7.0 detail worth one sentence in an interview: "`JsonPath` now prefers Jackson 3, like the object mapping, so `response.jsonPath().getObject(..)` and `response.as(..)` use the same Jackson. Before, `getObject(..)` used Jackson 2 and `as(..)` Jackson 3." — [7.0 release notes](https://rest-assured.io/release-notes/7-0/)

**Follow-ups**
1. "Serialization vs deserialization — which direction is which?" (Serialization = Java object → wire format, used in `body(pojo)`. Deserialization = wire → Java, used in `as()`.)
2. "`as()` vs `jsonPath().getObject()` vs `extract().as()` — any difference?" (`extract().as(X.class)` is the same mapping but after validation inside the `then()` chain; `jsonPath().getObject(path, X.class)` maps a *sub-tree*.)
3. "How do you deserialize a JSON array at the root?" (`as(User[].class)` or `TypeRef`.)
4. "Response content-type is `text/plain` but body is JSON — `as()` throws. Fix?" (explicit `ObjectMapperType`, or register a parser / `defaultParser(Parser.JSON)`.)
5. "Which library does the work?" (Jackson if present, else Gson — and the full documented order.)
6. "Why deserialize at all instead of `jsonPath()` assertions?" (Reuse the model, assert with plain Java/`equals`, pass the object to the next request, type safety.)

#### Topic 8 — `ResponseSpecification` (+ `ResponseSpecBuilder`)
- Purpose, verbatim: "Instead of having to duplicate response expectations and/or request parameters for different tests you can re-use an entire specification. To do this you define a specification using either the `RequestSpecBuilder` or `ResponseSpecBuilder`." — [Usage wiki, Specification Re-use](https://github.com/rest-assured/rest-assured/wiki/Usage)
- Canonical code:
  ```java
  ResponseSpecBuilder builder = new ResponseSpecBuilder();
  builder.expectStatusCode(200);
  builder.expectBody("x.y.size()", is(2));
  ResponseSpecification responseSpec = builder.build();

  when().get("/something")
  .then().spec(responseSpec)
         .body("x.y.z", equalTo("something"));
  ```
  "In this example the data defined in 'responseSpec' is **merged** with the additional body expectation and **all expectations must be fulfilled** in order for the test to pass." — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)
- Fluent-builder idiom used in real frameworks:
  ```java
  public static ResponseSpecification okJson() {
      return new ResponseSpecBuilder()
              .expectStatusCode(200)
              .expectContentType(ContentType.JSON)
              .expectResponseTime(lessThan(3L), TimeUnit.SECONDS)
              .expectHeader("Connection", "keep-alive")
              .log(LogDetail.ALL)            // logs response
              .build();
  }
  ```
- A global default also exists: `RestAssured.responseSpecification = responseSpec;` (parallel to `RestAssured.requestSpecification`), per the "Default values" section which documents setting defaults for all subsequent requests — [Usage wiki, Default values](https://github.com/rest-assured/rest-assured/wiki/Usage)

#### Topic 10 — `RequestSpecification` (+ `RequestSpecBuilder`)
- Canonical code:
  ```java
  RequestSpecBuilder builder = new RequestSpecBuilder();
  builder.addParam("parameter1", "parameterValue");
  builder.addHeader("header1", "headerValue");
  RequestSpecification requestSpec = builder.build();

  given().spec(requestSpec).param("parameter2", "paramValue")
  .when().get("/something")
  .then().body("x.y.z", equalTo("something"));
  ```
  "Here the request's data is **merged** with the data in the 'requestSpec' so the request will contain two parameters ('parameter1' and 'parameter2') and one header ('header1')." — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)
- Realistic framework version:
  ```java
  public static RequestSpecification baseSpec(String token) {
      return new RequestSpecBuilder()
              .setBaseUri("https://api.example.com")
              .setBasePath("/v1")
              .setContentType(ContentType.JSON)
              .setAccept(ContentType.JSON)
              .addHeader("Authorization", "Bearer " + token)
              .addFilter(new RequestLoggingFilter())
              .addFilter(new ResponseLoggingFilter())
              .log(LogDetail.ALL)
              .build();
  }
  ```
- **Querying a spec** (a genuinely advanced answer almost nobody gives): "Sometimes it's useful to be able to query/extract values form a RequestSpecification. For this reason you can use the `io.restassured.specification.SpecificationQuerier`":
  ```java
  QueryableRequestSpecification queryable = SpecificationQuerier.query(spec);
  String headerValue = queryable.getHeaders().getValue("header");
  String param = queryable.getFormParams().get("someparam");
  ```
  — [Usage wiki, Querying RequestSpecification](https://github.com/rest-assured/rest-assured/wiki/Usage)
- Authentication can live in a spec: "you can also define authentication for all requests: `RestAssured.authentication = basic("username","password");` **or you can use a specification**" — [Usage wiki, Authentication](https://github.com/rest-assured/rest-assured/wiki/Usage). Same for `relaxedHTTPSValidation` and keystores — [Usage wiki, SSL](https://github.com/rest-assured/rest-assured/wiki/Usage)
- **7.0 behaviour change to know (strong signal of currency):** "Sending a request, or validating a response, **no longer changes the specification**, so one specification can be used from many threads"; and "Specifications get the static settings, or those of the client, **when they're used**, instead of copying the static settings **when they're built**" — [7.0 release notes](https://rest-assured.io/release-notes/7-0/). In ≤6.x, building a spec snapshotted the static config, which is the root cause of a classic flaky-parallel-run bug.
- Also 7.0: `RestAssured.useClient(..)` binds a `RestAssuredClient` to a test's thread "so tests that run in parallel can each have their own settings and keep using plain `given()`", and `given(client)` names a client for one request — [7.0 release notes](https://rest-assured.io/release-notes/7-0/)

**Follow-ups for Topics 8 & 10 (the exact "spec vs builder" question in the brief)**
1. "`RequestSpecification` vs `RequestSpecBuilder` — exact difference?" **Answer**: `RequestSpecification` is an *interface* (`io.restassured.specification.RequestSpecification`) — it is both the thing `given()` returns and the immutable-ish object you plug in with `.spec(..)`. `RequestSpecBuilder` is a *builder class* (`io.restassured.builder.RequestSpecBuilder`) whose `build()` **returns** a `RequestSpecification`. Methods differ by naming convention: the spec uses DSL verbs (`header`, `param`, `contentType`), the builder uses `addXxx`/`setXxx` (`addHeader`, `addParam`, `setContentType`). Same for `ResponseSpecification` (interface, `io.restassured.specification`) vs `ResponseSpecBuilder` (builder, `io.restassured.builder`), whose methods are `expectXxx`.
2. "When would you build a spec the non-builder way?" You can: `RequestSpecification spec = given().baseUri(..).contentType(JSON);` then `given().spec(spec)`. It works, but the builder is preferred because it's explicit, reusable, readable, and (pre-7.0) intended for that purpose. Use `given()`-style only for a one-off within a single test class.
3. "Does `.spec()` override or merge?" **Merge** — documented above for both request and response. Follow-up to the follow-up: "so what happens if the spec sets `Content-Type: JSON` and the test sets XML?" — header merging rules apply; the wiki has a dedicated "Header Merging/Overwriting" section, so the honest answer is "headers merge by default and I'd check `HeaderConfig`/that section rather than guess" — [Usage wiki, Header Merging/Overwriting](https://github.com/rest-assured/rest-assured/wiki/Usage)
4. "Where do you instantiate specs in a framework?" (`@BeforeClass`/`@BeforeSuite` or a static factory in a `BaseTest`/`SpecFactory`; never per-test.)
5. "Is a spec thread-safe for parallel TestNG?" (**Only from 7.0.0** — see the citation above. In 5.x/6.x, sharing a spec across threads while mutating it is a known hazard; 7.0 explicitly fixed it.)
6. "Benefits?" (DRY, single place to change base URI/auth/logging, shorter tests, consistent assertions, easy env switching.)
7. "`ResponseSpecification` vs just repeating `statusCode(200)`?" (Reuse + a 'contract' per endpoint family; also `expectResponseTime`.)

#### Topic 9 — Validating JSON response using JSON **Schema** (the candidate wrote "JsonStructure")
- **Clarification for the candidate (do this explicitly in the report):** there is no REST Assured API called `JsonStructure`. `javax.json.JsonStructure` / `jakarta.json.JsonStructure` is a JSON-P (JSR-374) interface, unrelated to REST Assured assertions. What interviewers mean, and what the candidate has almost certainly learned, is **JSON Schema validation via `matchesJsonSchemaInClasspath(..)`**. Treat "JsonStructure" as a mis-remembering of "JSON Schema"/"JSON structure validation".
- "From version `2.1.0` REST Assured has support for Json Schema validation... you can validate that a resource (`/products`) conforms with the schema:
  `get("/products").then().assertThat().body(matchesJsonSchemaInClasspath("products-schema.json"));`
  `matchesJsonSchemaInClasspath` is statically imported from `io.restassured.module.jsv.JsonSchemaValidator` and it's recommended to statically import all methods from this class." — [Usage wiki, JSON Schema validation](https://github.com/rest-assured/rest-assured/wiki/Usage)
- **Dependency is separate** — "in order to use it you need to depend on the `json-schema-validator` module":
  ```xml
  <dependency>
      <groupId>io.rest-assured</groupId>
      <artifactId>json-schema-validator</artifactId>
      <version>7.0.0</version>   <!-- wiki currently shows 6.3.0; keep in sync with rest-assured -->
      <scope>test</scope>
  </dependency>
  ```
  — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)
- Static import to add: `io.restassured.module.jsv.JsonSchemaValidator.*` — [Usage wiki, Static imports](https://github.com/rest-assured/rest-assured/wiki/Usage)
- Other variants documented by the wiki's section list: `matchesJsonSchema(..)` (String/InputStream/URL/File), JSON Schema Validation **Settings** (configuring the underlying library, `checkedValidation`), **choosing the JSON Schema version**, **static configuration** (`JsonSchemaValidator.settings = ...`), **validation without REST Assured** (use the matcher with plain JUnit/Hamcrest `assertThat`), and **anonymous JSON root validation** — [Usage wiki, section list](https://github.com/rest-assured/rest-assured/wiki/Usage)
- Which engine validates what — ≤6.x used **Francis Galiegue's (fge / java-json-tools) json-schema-validator**: "REST Assured's `json-schema-validator` module uses Francis Galiegue's json-schema-validator (`fge`) library to perform validation" and you configure it via a `JsonSchemaFactory` with `setDefaultVersion(DRAFTV4)` — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage).
  **In 7.0.0 this changed**: "`json-schema-validator` now uses the networknt json-schema-validator 3.0.9 (was 2.0.8). It's built on Jackson 3... The java-json-tools json-schema-validator, which REST Assured used for draft-03 and draft-04, is now optional." Mapping: draft-06/07/2019-09/2020-12 → networknt; draft-04 or no `$schema` → java-json-tools if present, otherwise networknt as draft-04; draft-03 → java-json-tools only — [7.0 release notes](https://rest-assured.io/release-notes/7-0/)
- The wiki's example schema is `"$schema": "http://json-schema.org/draft-04/schema#"` with `type`, `properties`, `required`, `minimum`/`exclusiveMinimum`, `items`, `minItems`, `uniqueItems`, `$ref` — i.e. know these keywords: `$schema`, `type`, `properties`, `required`, `items`, `enum`, `minimum`/`maximum`, `minLength`/`maxLength`, `pattern`, `additionalProperties`, `$ref`, `definitions`/`$defs` — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)
- **Generating a schema**: there is no REST Assured API for it. The practical answers are (a) paste a sample response into an online generator such as jsonschema.net / `json-schema-generator`, (b) generate from the POJO with Jackson's `jackson-module-jsonSchema` or `victools/jsonschema-generator`, (c) take it from the API's OpenAPI/Swagger spec (`components.schemas`), then hand-tighten `required` and `enum`. Keep the file under `src/test/resources/schemas/` so `matchesJsonSchemaInClasspath` finds it (classpath root = `src/test/resources`).

**Follow-ups**
1. "When does schema validation beat field-by-field assertions?" **Answer to give**: schema validation is a *structural/contract* check — it catches a renamed field, a changed data type (`"id": "5"` instead of `5`), a dropped required field, a null where a string is required, or a new unexpected field (with `additionalProperties:false`) — in **one** assertion, across a whole array of items, without caring about the data values. Field assertions check *data* and are the right tool for business rules (`body("total", equalTo(99.5))`). Mature answer: use **both** — schema for the contract, matchers for the values. Schema also survives test-data churn, which field assertions do not.
2. "Does `matchesJsonSchemaInClasspath` check values?" (Only insofar as the schema constrains them — `enum`, `pattern`, `minimum`. It is not a substitute for business assertions.)
3. "Where must the schema file live?" (classpath — `src/test/resources`; `matchesJsonSchema(new File(..))` for an absolute path.)
4. "What if the response is a JSON array at the root?" (Schema with `"type": "array"` and `"items": {..}` — exactly the wiki's `products-schema.json`; also "anonymous JSON root validation" is a documented section.)
5. "Which draft do you use and how do you force it?" (`$schema` in the file, or `JsonSchemaValidator.settings = settings().with().jsonSchemaFactory(..)` / `schemaVersion(..)`.)
6. "Difference between JSON Schema validation and contract testing (Pact)?" (Schema validates one response's shape in your test; consumer-driven contract testing shares and verifies the contract between two deployable services, with a broker, and runs against the provider's build.)
7. "Schema validation vs OpenAPI validation?" (OpenAPI validators like `swagger-request-validator-restassured` validate request *and* response against the whole spec, including status codes and headers — a good "what would you improve" answer.)

#### Topic 11 — Faker in REST Assured (JavaFaker / Datafaker)
- **Faker is not a REST Assured feature** — it's a separate test-data library. Two options:
  - **JavaFaker** `com.github.javafaker:javafaker:1.0.2` — the original; effectively unmaintained.
  - **Datafaker** `net.datafaker:datafaker` — "an improved fork of JavaFaker"; current release **2.7.0** per the project's own README and mvnrepository's version list (dated Jun 2026); the Sonatype Central page showed a cached 2.5.4, so the sources disagree slightly on the newest patch — [mvnrepository, net.datafaker:datafaker versions](https://mvnrepository.com/artifact/net.datafaker/datafaker/versions); [datafaker GitHub](https://github.com/datafaker-net/datafaker). **Datafaker 2.x requires Java 17 minimum; Datafaker 1.x (Java 8) is no longer maintained** — same README.
  ```xml
  <dependency>
      <groupId>net.datafaker</groupId>
      <artifactId>datafaker</artifactId>
      <version>2.7.0</version>
      <scope>test</scope>
  </dependency>
  ```
  ```java
  Faker faker = new Faker();                        // net.datafaker.Faker
  String name  = faker.name().fullName();
  String email = faker.internet().emailAddress();
  String phone = faker.phoneNumber().cellPhone();
  String city  = faker.address().city();
  String job   = faker.job().title();
  int    age   = faker.number().numberBetween(18, 60);

  User payload = new User(name, job, email);
  given().contentType(JSON).body(payload)
  .when().post("/users")
  .then().statusCode(201).body("name", equalTo(name));   // assert against the generated value
  ```
  Localisation: `new Faker(new Locale("en-IND"))`. Determinism: `new Faker(new Random(1234))` — seeding is the documented way to reproduce a run.
- **Why random test data matters**: avoids unique-constraint collisions on repeated runs (the #1 practical reason — a hard-coded `test@test.com` fails the second time with 409), avoids tests that pass only because the data already exists, exercises a wider input space (unicode names, long strings), and removes the maintenance of fixture files.
- **The pitfall interviewers want you to name**: random data makes tests **non-deterministic and non-reproducible**. A failure you can't reproduce is nearly worthless; random data can accidentally hit an edge case (apostrophe in `O'Brien`, a 60-char name exceeding a DB column, a locale with non-ASCII characters) and produce a flaky failure that looks like a product bug. Mitigations to say out loud:
  1. **Seed the Faker** (`new Faker(new Random(seed))`) and log the seed, so a failure is replayable.
  2. **Never use Faker for the expected value of an assertion you didn't generate** — capture the generated value into a variable and assert on that variable, never regenerate.
  3. Keep **boundary/negative cases explicit and hard-coded** (empty string, 256 chars, SQL-ish input) — Faker is for "valid but unique", not for edge-case coverage.
  4. Don't use Faker where the API has format constraints Faker doesn't respect (Indian PAN/GST, specific phone formats) — use a custom provider or a regex-based generator (`faker.regexify("[A-Z]{5}[0-9]{4}[A-Z]")`).
  5. Random data + a shared environment = data pollution; clean up in `@AfterMethod` (DELETE what you POSTed).

**Follow-ups**
1. "JavaFaker vs Datafaker?" (fork; Datafaker is maintained, Java 17+, more providers, supports `regexify`, CSV/JSON bulk generation.)
2. "How do you make a Faker-driven test reproducible?" (seed.)
3. "Where does Faker data go — the payload or the assertion?" (generate once into a variable; use it in both.)
4. "Faker for a POST, then a GET to verify — any problem?" (eventual consistency; also you must capture the id from the POST response, not regenerate.)
5. "Is random data appropriate for regression suites?" (Tradeoff answer: yes for uniqueness-sensitive creates, no for golden-master/contract assertions.)

#### Topic 12 — Idempotency (the trick-question topic)
- Definitions to give crisply:
  - **Safe**: the method is read-only — it does not intend to change server state. **GET, HEAD, OPTIONS, TRACE.**
  - **Idempotent**: making the request **N > 1 times has the same effect on server state as making it once**. **GET, HEAD, OPTIONS, TRACE, PUT, DELETE.** "MDN lists both [PUT and DELETE] as idempotent but not safe, since they change server state on purpose" — [MDN, HTTP request methods](https://developer.mozilla.org/en-US/docs/Web/HTTP/Reference/Methods); [MDN, Idempotent glossary](https://developer.mozilla.org/en-US/docs/Glossary/Idempotent)
  - **All safe methods are idempotent; not all idempotent methods are safe** (PUT/DELETE).
  - **Cacheable** is a third, separate axis — GET and HEAD are cacheable; POST and PATCH only conditionally.
- **NOT idempotent: POST and PATCH.** "MDN's method table marks PATCH as not idempotent. It is also not safe, and it is cacheable only under conditions." — [MDN, HTTP request methods](https://developer.mozilla.org/en-US/docs/Web/HTTP/Reference/Methods). The authoritative definition of PATCH states it is "neither safe nor idempotent" — [RFC 5789, HTTP PATCH](https://www.rfc-editor.org/rfc/rfc5789.html). **⚠ FLAG: many interview listicles and blog posts state "PATCH is idempotent". That is wrong as a general claim.**
  - The nuanced, interview-winning version: PATCH is **not guaranteed** idempotent because the patch document can describe a *relative* change (`{"op":"add","path":"/qty","value":1}` or `$inc`), which compounds on each call. A PATCH whose body is a *absolute field set* (`{"status":"ACTIVE"}`) happens to be idempotent **in practice**, but the method's contract does not promise it, so clients and proxies must not assume it. Say: "PATCH is not idempotent by specification; a *particular* PATCH implementation may be."
- Why it matters for testing/retries: "Clients can retry idempotent requests when they are unsure whether the first one arrived... A client can safely retry a request that uses an idempotent method, for example, in cases where there is doubt as to whether the request reached the server." — [MDN, Idempotent](https://developer.mozilla.org/en-US/docs/Glossary/Idempotent)
- **The second trick**: idempotency is about *effect*, not about the *response*. "Idempotency concerns the intended effect on the server, not identical responses. MDN notes that the first call of a DELETE will likely return a 200, while successive ones will likely return a 404." — [MDN, Idempotent](https://developer.mozilla.org/en-US/docs/Glossary/Idempotent). So a DELETE returning 204 then 404 is still idempotent.
- **Third point most candidates miss**: "While servers are very much encouraged to adhere to the semantics laid out by the HTTP specification, the spec does not mandate it." — [MDN, Idempotent](https://developer.mozilla.org/en-US/docs/Glossary/Idempotent). I.e. idempotency is a *property you must test*, not a guarantee you can assume. That is exactly why the interviewer asks a tester.
- **Idempotency keys** (how real APIs make POST safely retryable — Stripe-style): the client generates a unique key (usually a UUID) per *logical* operation and sends it in a header, conventionally `Idempotency-Key`. The server stores key → result; a repeat with the same key returns the original stored response (often 200 with the original body, or 409 if the key is reused with a *different* payload) instead of creating a second resource. Keys have a TTL. Test design:
  ```java
  String key = UUID.randomUUID().toString();

  Response first = given().header("Idempotency-Key", key)
          .contentType(JSON).body(payload)
      .when().post("/payments")
      .then().statusCode(201).extract().response();

  // retry with the SAME key -> no second payment
  given().header("Idempotency-Key", key)
          .contentType(JSON).body(payload)
      .when().post("/payments")
      .then().statusCode(anyOf(is(200), is(201)))
             .body("id", equalTo(first.path("id")));

  // and prove it: only one resource exists
  given().queryParam("reference", payload.getReference())
      .when().get("/payments")
      .then().body("data", hasSize(1));
  ```
  (An IETF draft, "The Idempotency-Key HTTP Header Field", standardises the header name; it is a draft, not a finished RFC — I did not fetch it, so treat the header name as a widely-followed convention rather than a ratified standard. See Gaps.)
- **How to actually test idempotency as a tester** (the practical answer): fire the same request twice (or N times) and assert that (a) the second response is acceptable per the API's contract, and (b) the *resource state* is the same — via a follow-up GET or a count query. For PUT: two identical PUTs → one GET showing the expected single state. For DELETE: DELETE, DELETE again, assert the second is 404/204 and the collection count dropped by exactly one. For POST without an idempotency key: two POSTs → **two** resources, which is correct behaviour and worth asserting as a negative test.

**Follow-ups**
1. "Is PATCH idempotent?" (as above — the trap.)
2. "Is POST ever idempotent?" (Only if the server makes it so with an idempotency key or natural deduplication; not by method semantics.)
3. "Safe vs idempotent — give me a method that's idempotent but not safe." (PUT or DELETE.)
4. "Is PUT always idempotent even if the server sets `updatedAt` on every call?" (Great probe. Strictly, a changing `updatedAt`/version counter means the observable state differs between calls — most people accept PUT as idempotent because the *business* state is unchanged. State that distinction rather than picking a side.)
5. "DELETE returns 404 the second time — is it still idempotent?" (Yes — effect, not response code.)
6. "Is GET idempotent if it increments a view counter?" (The method is *defined* as safe/idempotent, but the implementation violates it — and the spec does not force compliance. This is a bug to raise.)
7. "How do you test it in REST Assured?" (code above.)
8. "What's the HTTP status for a replayed idempotency key with a different body?" (409 Conflict / 422 — API-specific.)

#### Topic 13 — Static imports
- The wiki recommends exactly these: "In order to use REST assured effectively it's recommended to statically import methods from the following classes:
  `io.restassured.RestAssured.*`, `io.restassured.matcher.RestAssuredMatchers.*`, `org.hamcrest.Matchers.*`"
  plus, for schema validation, `io.restassured.module.jsv.JsonSchemaValidator.*` — [Usage wiki, Static imports](https://github.com/rest-assured/rest-assured/wiki/Usage)
- "Note: `equalTo` and `hasItems` are Hamcrest matchers which you should statically import from `org.hamcrest.Matchers`." — [Usage wiki, Example 1](https://github.com/rest-assured/rest-assured/wiki/Usage)
- Add in practice: `io.restassured.path.json.JsonPath.from` (used in the wiki's examples as "`from` is statically imported from the JsonPath class" — [Usage wiki, JSON Example](https://github.com/rest-assured/rest-assured/wiki/Usage)), `io.restassured.http.ContentType.*` for bare `JSON`, `io.restassured.config.RestAssuredConfig.*`, `io.restassured.config.JsonConfig.jsonConfig`, `io.restassured.config.LogConfig.logConfig`, `io.restassured.config.SSLConfig.sslConfig`, `org.hamcrest.MatcherAssert.assertThat`.
- **Why**: the whole value proposition of REST Assured is a fluent, sentence-like DSL. The documentation's own examples only read as BDD because the entry points are unqualified. Without static imports the same test is:
  ```java
  // with static imports
  given().queryParam("page", 2).when().get("/users").then().statusCode(200)
         .body("data[0].id", equalTo(7));

  // without static imports — identical behaviour, unreadable
  io.restassured.RestAssured.given()
      .queryParam("page", 2)
  .when()
      .get("/users")
  .then()
      .statusCode(200)
      .body("data[0].id", org.hamcrest.Matchers.equalTo(7));
  ```
- **What literally breaks without them**: nothing at runtime — it is pure compile-time name resolution. You get `cannot find symbol: method given()` / `method equalTo(int)` and must write `RestAssured.given()` and `Matchers.equalTo(..)`. Also note:
  - `RestAssured.given()`, `when()`, `get()`, `post()`, and the config fields (`baseURI`, `port`, `basePath`, `config`, `requestSpecification`, `responseSpecification`, `authentication`, `defaultParser`, `rootPath`, `filters()`, `enableLoggingOfRequestAndResponseIfValidationFails()`, `reset()`) all live on `io.restassured.RestAssured`.
  - A real hazard: **`equalTo` exists in both `org.hamcrest.Matchers` and `org.hamcrest.CoreMatchers`**, and `assertThat` exists on `org.hamcrest.MatcherAssert`, `org.junit.Assert`, and `org.testng.Assert` — wildcard static imports from two of these cause an ambiguity compile error. Prefer `org.hamcrest.Matchers.*` and import `assertThat` explicitly.
  - Another real clash: `io.restassured.RestAssured.given()` vs **Mockito's `BDDMockito.given()`** in the same test class, and `RestAssured.when()` vs Mockito's `when()`. That is the concrete "name collision" answer interviewers look for.
  - Kotlin: `when` is a keyword, hence REST Assured's documented Kotlin extension exists to "Avoid Escaping 'when' Keyword" — [Usage wiki, Kotlin](https://github.com/rest-assured/rest-assured/wiki/Kotlin)
- A `static` import imports *members*, not types — so `ContentType.JSON` needs `import static io.restassured.http.ContentType.*;` (a static member import of an enum constant), whereas using `ContentType.JSON` qualified needs a plain `import io.restassured.http.ContentType;`.

**Follow-ups**
1. "What exactly does `import static` do differently from `import`?" (members vs types.)
2. "Name three classes you static-import in every REST Assured test." (the three from the wiki.)
3. "What if you don't?" (compile error / qualified calls; code still works.)
4. "Have you hit an ambiguity with static imports?" (`assertThat`, `equalTo`, Mockito `given()`.)
5. "Why does `body("x", equalTo(5))` need a *static* import for `equalTo` but `ContentType.JSON` doesn't?"
6. "Is `given()` a static method? On what class?" (`io.restassured.RestAssured`.)

### Inferences
- The candidate's topic list (JSONObject, POJO, getters/setters, deserialization, Faker, static imports) is the standard syllabus of an Indian-market REST Assured course; interviewers from that market tend to ask these *as a chain* — "build a payload with POJO → send it → deserialize the response → assert a nested field" — rather than as isolated definitions. Preparing the chain (Key Question 8) is higher-value than preparing 13 definitions.
- "JsonStructure" is almost certainly a garbled "JSON Schema". Worth one line in the final guide so the candidate doesn't use a non-existent term in an interview.

### Gaps
- I could not verify the current published version of `org.json:json` (Maven Central and mvnrepository fetches failed/timed out). The coordinates `org.json:json` are correct; the candidate should check the latest version at build time.
- The `Idempotency-Key` IETF draft was not fetched; I am describing it as an industry convention (Stripe/Adyen/PayPal all use the header) rather than a ratified standard.
- I did not independently fetch RFC 9110 §9.2.2's exact wording for the safe/idempotent method lists; MDN (cited) summarises the spec, and RFC 5789 is cited for PATCH. If exact spec quotes are needed, pull RFC 9110 §9.2.1–9.2.2 directly.

---

## Key Question 2 — Serialization vs deserialization: every way to send a payload, every way to read a response

### Takeaway
Five documented ways in (`String`, `File`, `Map`, POJO, `JSONObject.toString()`), and four ways out (`as()`, `jsonPath()`, `path()`, `extract()`), with one hard rule: **anything that isn't a `String`/`byte[]`/`File`/`InputStream` goes through the object mapper**, and the mapper is chosen by `Content-Type`.

### Cited Findings

**Sending (serialization)**
| Way | Code | Notes |
|---|---|---|
| Raw String | `given().contentType(JSON).body("{\"name\":\"morpheus\"}")` | Escaping hell; fine for tiny negative-test payloads. Sent exactly as written. |
| File | `given().contentType(JSON).body(new File("src/test/resources/create-user.json"))` | Cleanest for large static payloads; keeps JSON out of Java. |
| Map | `Map<String,Object> m = new HashMap<>(); m.put("firstName","John"); m.put("lastName","Doe"); given().contentType(JSON).body(m)` → `{"firstName":"John","lastName":"Doe"}` | Exactly the wiki's "Create JSON from a HashMap" example — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage). Use `LinkedHashMap` if order matters; nest with `Map`-in-`Map` and `List`. |
| POJO | `given().contentType("application/json").body(message)` | Content-type drives the mapper: JSON → Jackson then Gson; `application/xml` → JAXB — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage) |
| POJO, explicit mapper | `given().body(message, ObjectMapperType.JAXB)` | "If you have multiple object mappers in the classpath at the same time or don't care about setting the content-type you can specify a serializer explicitly" — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage) |
| org.json | `given().contentType(JSON).body(jsonObject.toString())` | Not a REST Assured feature; `.toString()` required. |
| Form / multipart | `given().formParam("a","b")`, `given().multiPart(new File("x.png"))` | The wiki has a dedicated "Multi-part form data" section — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage) |
- Charset is respected: `contentType("application/json; charset=UTF-16")` serialises with UTF-16 — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)
- A POJO can even be a *form param* value: `given().contentType("application/json; charset=UTF-16").formParam("param1", message)` — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)

**Reading (deserialization / extraction)**
- Whole body as text/bytes/stream: `String json = get("/lotto").asString(); byte[] b = get("/lotto").asByteArray(); InputStream s = get("/lotto").asInputStream();` — "**Don't forget to close this one when you're done**" — [Usage wiki, Getting Response Data](https://github.com/rest-assured/rest-assured/wiki/Usage)
- `as(Class)` / `as(TypeRef)` — POJO mapping (Topic 7).
- `path(..)` **shortcut, no explicit JsonPath**: `int lottoId = get("/lotto").path("lotto.lottoid");` — "REST Assured will automatically determine whether to use JsonPath or XmlPath based on the content-type of the response. If no content-type is defined then REST Assured will try to look at the default parser if defined." Options are `xmlPath`, `jsonPath` and `htmlPath` — [Usage wiki, Single path](https://github.com/rest-assured/rest-assured/wiki/Usage)
  - 6.2.0 change: "the shortcut also works for HTML responses, for example `get("/page.html").path("html.head.title")`. Before, `path(..)` on an HTML response returned the `XmlPath` itself." — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)
- `jsonPath()` / `xmlPath()` / `htmlPath()` — a reusable path object:
  `String firstName = post("/greetXML?firstName=John&lastName=Doe").andReturn().xmlPath().getString("firstName");` — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)
- Standalone `JsonPath` on a String body:
  ```java
  int lottoId = from(json).getInt("lotto.lottoId");
  List<Integer> winnerIds = from(json).get("lotto.winners.winnerId");
  // or, "a bit more efficiently":
  JsonPath jsonPath = new JsonPath(json).setRootPath("lotto");
  int lottoId2 = jsonPath.getInt("lottoId");
  ```
  — [Usage wiki, JSON (using JsonPath)](https://github.com/rest-assured/rest-assured/wiki/Usage). "Note that you can use `JsonPath` standalone without depending on REST Assured."
- `extract()` — **extract after validating**, which is the idiomatic chain:
  ```java
  String nextTitleLink =
  given().param("param_name","param_value")
  .when().get("/title")
  .then().contentType(JSON).body("title", equalTo("My Title"))
  .extract().path("_links.next.href");
  ```
  "You can extract values from the response or return the response instance itself **after you've done validating** the response by using the `extract` method. This is useful for example if you want to use values from the response in sequent requests." — [Usage wiki, Extracting values from the Response after validation](https://github.com/rest-assured/rest-assured/wiki/Usage)
- `extract().response()` when you need several values:
  ```java
  Response response = given().param("p","v").when().get("/title")
      .then().contentType(JSON).body("title", equalTo("My Title"))
      .extract().response();
  String nextTitleLink = response.path("_links.next.href");
  String headerValue   = response.header("headerName");
  ```
  — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)
- `extract()` variants to name: `.path(..)`, `.response()`, `.asString()`, `.as(X.class)`, `.jsonPath()`, `.xmlPath()`, `.header(..)`, `.cookie(..)`, `.statusCode()`, `.body()`.
- Headers / cookies / status from `Response`: `response.getStatusCode()`, `.getStatusLine()`, `.getHeader("x")`, `.getHeaders()`, `.getCookie("JSESSIONID")`, `.getContentType()`, `.getTime()`, `.detailedCookie(..)` (the wiki has "Multi-value headers", "Multi-value cookies" and "Detailed Cookies" sections) — [Usage wiki, Headers, cookies, status etc](https://github.com/rest-assured/rest-assured/wiki/Usage)

### Inferences
- The interview-ready summary line: **`body(..)` is serialization, `as(..)` is deserialization, `path/jsonPath/extract` are *extraction* (not deserialization)** — extraction returns Groovy-mapped primitives/`List`/`Map`, not your POJO. Candidates lose points for calling `jsonPath().getString()` "deserialization".
- `path()` on a `Response` requires no `then()`; that convenience is also the source of the "my assertion silently passed" bug (see Key Question 9).

### Gaps
- None material.

---

## Key Question 3 — given/when/then BDD vs non-BDD, and when non-BDD is necessary

### Takeaway
There are three real styles: the recommended **given/when/then**, the **legacy given/expect/when**, and the **imperative `Response`-object** style. The legacy style has one genuine, documented advantage — it reports *all* failed expectations at once.

### Cited Findings
- Legacy (`given/expect/when`) "was the de facto way of writing tests in REST Assured 1.x. While this works fine it turned out to be quite confusing and annoying for many users... The 'given / expect / when' approach still works fine in 2.0 and above but 'given / when / then' reads better and is easier to understand for most people and is thus **recommended in most cases**." — [Usage wiki, Note on syntax](https://github.com/rest-assured/rest-assured/wiki/Usage)
- **The one real advantage of the legacy style**: "There's however one benefit of using the 'given / expect / when' approach and that is that **ALL expectation errors can be displayed at the same time** which is not possible with the new syntax (since the expectations are defined last)... [with given/when/then] will only report an error at the first failed expectation / assertion... **You would have to re-run the test in order to catch the second error.**" — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)
  ```java
  // legacy: reports BOTH the status code and the body failure
  given().param("x","y")
  .expect().statusCode(400).body("lotto.lottoId", equalTo(6))
  .when().get("/lotto");

  // BDD: reports only the FIRST failure (status code)
  given().param("x","y")
  .when().get("/lotto")
  .then().statusCode(400).body("lotto.lottoId", equalTo(6));
  ```
  (Note the modern equivalent is multi-arg `body("a", m1, "b", m2)` and `softly`-style assertions via AssertJ, but the documented behaviour above is what interviewers quote.)
- **Syntactic sugar**: `and()` is purely for readability — `given().param("x","y").and().header("z","w")...` "is the same thing as" the version without `and()` — [Usage wiki, Syntactic Sugar](https://github.com/rest-assured/rest-assured/wiki/Usage)
- `when()` is also optional/sugar: the home-page example starts straight at `when().get(..)`, and the wiki shows bare `get("/lotto").then().body(..)` and `post("/reserve/{hotelId}/{roomNumber}", "My Hotel", 23)` — [rest-assured.io](https://rest-assured.io/); [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)

### Inferences
**When non-BDD (imperative `Response`) style is necessary or better** — the answer to give:
```java
Response response = given()
        .contentType(JSON).body(payload)
    .when()
        .post("/users");                 // no then() — stop at the Response

// now: conditional logic, loops, retries, multiple assertion frameworks, reuse
if (response.statusCode() == 429) { /* back off and retry */ }
assertThat(response.statusCode(), is(201));
User created = response.as(User.class);
```
1. **Conditional / branching logic** — you cannot `if` inside a fluent `then()` chain.
2. **Retry or polling loops** (async APIs: POST then poll a status endpoint until `COMPLETED`).
3. **You need the response in several later requests/tests** — store the `Response` or the extracted token in a field/`ThreadLocal`.
4. **You want a different assertion library** — TestNG `SoftAssert`, AssertJ `assertThat(...).satisfies(...)`, JSONAssert for full-body comparison. Native `then()` is Hamcrest-only.
5. **You want all failures reported** — soft assertions on an extracted `Response`, which is the modern replacement for the legacy `expect()` advantage.
6. **Data-driven/utility layers** — a reusable `ApiClient` method returns `Response` so each test asserts what it cares about; this is the standard framework pattern and the right thing to say for a "how is your framework structured?" question.
7. **Reading things the DSL doesn't assert well** — raw body diffing, byte arrays, file downloads, measuring `response.time()` across calls.

Also worth saying: `response.then()` lets you go back into the fluent world after the fact — `response.then().statusCode(200).body("a", equalTo(1));` — so the two styles compose.

### Gaps
- None.

---

## Key Question 4 — JsonPath vs XmlPath, GPath syntax, lists, filtering, nested JSON

### Takeaway
REST Assured's path syntax is **Groovy GPath**, not Jayway JsonPath — a distinction the docs call out explicitly, and the reason you can write closures like `findAll { it.price < 10 }` inside a `body(..)` assertion. From 7.0.0, Jayway JsonPath is available as a *second*, opt-in engine.

### Cited Findings
- "Note that the 'json path' syntax uses **Groovy's GPath** notation and is **not to be confused with Jayway's JsonPath** syntax." — [Usage wiki, Example 1 - JSON](https://github.com/rest-assured/rest-assured/wiki/Usage)
- Basic traversal: `body("lotto.lottoId", equalTo(5))`; collecting a field across a list: `body("lotto.winners.winnerId", hasItems(23, 54))` — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage). Note how `lotto.winners.winnerId` **flattens a list of objects into a list of values** — that is a GPath-ism interviewers like.
- **Filtering with a closure**: assert the titles of books under 10:
  `body("store.book.findAll { it.price < 10 }.title", hasItems("Sayings of the Century", "Moby Dick"))` — [Usage wiki, JSON Example 1](https://github.com/rest-assured/rest-assured/wiki/Usage)
- Same filter, extracting instead of asserting:
  ```java
  String response = get("/store").asString();
  List<String> bookTitles = from(response).getList("store.book.findAll { it.price < 10 }.title");
  ```
  — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)
- **Groovy collection methods inside a path**: `body("store.book.author.collect { it.length() }.sum()", greaterThan(50))`, and the spread-operator short form `body("store.book.author*.length().sum()", greaterThan(50))`; extracting it: `int sum = from(response).getInt("store.book.author*.length().sum()")` — [Usage wiki, JSON Example 2](https://github.com/rest-assured/rest-assured/wiki/Usage)
- Useful GPath vocabulary to have ready: `find { }` (first match), `findAll { }` (all matches), `collect { }`, `*.` (spread), `.sum()`, `.size()`, `.max()`, `.min()`, `it` (implicit closure arg), index `[0]`, `[-1]` (last), range `[0..2]`, `.flatten()`, `.unique()`, `.sort()`, `-1` negative indexing. `size()` in a spec: `builder.expectBody("x.y.size()", is(2))` — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)
- **XmlPath / XML**: the wiki has "Example 2 - XML", "XML namespaces", "XPath", "Schema and DTD validation" with XSD and DTD examples, and "Parsing HTML with XmlPath" — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage). Key differences from JSON: XML has attributes (`@id`), namespaces, and text nodes; GPath on XML uses `node.child`, `node.@attr`, `node.'**'.find { }` for a depth-first search (the wiki has a "Depth-first search" subsection), and you can fall back to real XPath via Hamcrest's `hasXPath(..)` or `xmlPath(XmlPathConfig)`. Static import `io.restassured.matcher.RestAssuredMatchers.*` gives you `matchesXsd(..)` and `matchesDtd(..)`.
- `JsonPath` and `XmlPath` can both be configured: `new JsonPath(SOME_JSON).using(new JsonPathConfig("UTF-8"))`, and statically "so that all instances of JsonPath will shared the same configuration" — [Usage wiki, JsonPath Configuration](https://github.com/rest-assured/rest-assured/wiki/Usage)
- **Floats/doubles gotcha** (asked surprisingly often): `get("/price").then().body("price", is(12.12f))` — a JSON number binds to `float` by default, so `is(12.12)` (a `double`) **fails**. Configure `BIG_DECIMAL` instead: `given().config(RestAssured.config().jsonConfig(jsonConfig().numberReturnType(BIG_DECIMAL))).when().get("/price").then().body("price", is(new BigDecimal(12.12)))` — [Usage wiki, Returning floats and doubles as BigDecimal](https://github.com/rest-assured/rest-assured/wiki/Usage). There is a whole "Note on floats and doubles" section in the wiki for this reason.
- **Root path** to avoid repetition: instead of repeating `x.y.firstName`, set `rootPath("x.y")` and assert `body("firstName", is(..))`; there is also "Path arguments" with `%s`-style placeholders — [Usage wiki, Root path / Path arguments](https://github.com/rest-assured/rest-assured/wiki/Usage). (`root(..)` was deprecated since 4.0.0 in favour of `rootPath(..)` and **removed in 7.0.0** — [7.0 release notes](https://rest-assured.io/release-notes/7-0/).)
- **7.0.0: two engines.** "REST Assured 7.0.0 has no path engine by default. There are two: GPath... `json-path-gpath` for JSON, and `xml-path-gpath` for XML and HTML. They depend on Groovy... JSONPath, such as `$.lotto.winners[*].winnerId`, with Jayway JsonPath, in `json-path-jayway`. JSON only, and without Groovy." — [7.0 release notes](https://rest-assured.io/release-notes/7-0/)
  - Without an engine, "the first path fails with a message that names the dependency to add: `java.lang.IllegalStateException: REST Assured can't evaluate the path "lotto.lottoId" because no JSON path engine is on the classpath.`" — same source.
  - The 7.0 notes include a table of what needs which engine; notably **`statusCode(..)`, headers, cookies, `body(containsString(..))`, `hasXPath(..)`, JSON schema validation and `as(Greeting.class)` need no path engine at all** — [7.0 release notes](https://rest-assured.io/release-notes/7-0/)
  - `json-path` and `xml-path` were **renamed** `json-path-gpath` and `xml-path-gpath`; old names are relocation POMs in 7.x and "removed in REST Assured 8.0.0" — [7.0 release notes](https://rest-assured.io/release-notes/7-0/)
  - Jayway JSONPath is standardised as [RFC 9535](https://www.rfc-editor.org/rfc/rfc9535), which the release notes link to.

### Inferences
- Interview soundbite: "REST Assured's `body("a.b[0].c")` is GPath — Groovy — so I get closures, `findAll`, `collect`, `sum()`, `size()` for free. Jayway JsonPath (`$.a.b[?(@.price<10)]`) is a different syntax; before 7.0 it wasn't available in the DSL at all, and from 7.0 it's a separate `json-path-jayway` module."
- Practical difference to mention: GPath on a missing key returns `null` (so `body("missing", nullValue())` passes and a careless assertion can be vacuous), whereas a strict JsonPath implementation can be configured to throw. This feeds directly into the "silently passing assertion" gotcha.

### Gaps
- I did not fetch the 7.0 "How Jayway differs from GPath" subsection in full; the release notes have a dedicated section (`#how-jayway-differs-from-gpath`) if a detailed comparison table is needed.

---

## Key Question 5 — Hamcrest matchers commonly asked

### Takeaway
All assertion matchers in `then().body(..)` are Hamcrest's, statically imported from `org.hamcrest.Matchers`; **7.0.0 depends on Hamcrest 3.0** — [7.0 release notes](https://rest-assured.io/release-notes/7-0/).

### Cited Findings
- The wiki's own examples use `equalTo`, `hasItems`, `is`, `greaterThan` and names them Hamcrest matchers from `org.hamcrest.Matchers` — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)
- Cheat sheet with REST Assured context:

| Matcher | Example | Use / gotcha |
|---|---|---|
| `equalTo(x)` | `body("lotto.lottoId", equalTo(5))` | `equals()` comparison. **Type-strict**: `equalTo(5)` vs a JSON `5.0` or `"5"` fails. |
| `is(x)` | `body("price", is(12.12f))` | Pure syntactic sugar for `equalTo`; `is(Matcher)` also decorates another matcher. |
| `hasItem(x)` | `body("data.id", hasItem(7))` | Collection **contains** one element matching. |
| `hasItems(x, y)` | `body("lotto.winners.winnerId", hasItems(23, 54))` | Contains **all** of these, order-independent, extra elements allowed. |
| `contains(x, y)` | `body("ids", contains(1, 2, 3))` | **Exact** list, exact order, no extras — the one people confuse with `hasItems`. |
| `containsInAnyOrder(..)` | | Exact set, any order. |
| `hasSize(n)` | `body("data", hasSize(6))` | Collection size. Alternative: GPath `body("data.size()", is(6))`. |
| `containsString(s)` | `body(containsString("error"))`, `statusLine(containsString("OK"))` | Substring on a **String**; with no path it applies to the whole body. Also `startsWith`, `endsWith`, `containsStringIgnoringCase`, `matchesPattern(regex)`. |
| `anyOf(m1, m2)` | `statusCode(anyOf(is(200), is(201)))` | Logical OR. |
| `allOf(m1, m2)` | `body("name", allOf(startsWith("mor"), hasLength(8)))` | Logical AND. |
| `not(m)` | `body("errors", not(empty()))`, `body("name", not(equalTo("x")))` | Negation; `not(x)` also wraps a raw value. |
| `lessThan(n)` / `greaterThan(n)` | `body("price", lessThan(10.0f))`, `body("store.book.author*.length().sum()", greaterThan(50))` | Needs `Comparable`; watch the float/double/Integer type. Also `lessThanOrEqualTo`, `greaterThanOrEqualTo`, `closeTo(value, error)` for doubles. |
| `nullValue()` / `notNullValue()` | `body("deletedAt", nullValue())` | **The vacuous-assertion trap**: a misspelled path also yields `null`. |
| `emptyOrNullString()`, `empty()`, `hasKey`, `hasEntry`, `hasValue` | `body("$", hasKey("data"))` | Map matchers for `Map`-shaped bodies. |
| `everyItem(m)` | `body("data.id", everyItem(greaterThan(0)))` | Applies a matcher to every element — very strong answer for "validate all items in a list". |
| `hasToString`, `instanceOf`, `hasProperty` | `body("data[0]", hasProperty("id"))` | `hasProperty` works on POJOs (getter-based) — ties back to Topic 6. |
| REST Assured's own | `matchesJsonSchemaInClasspath(..)`, `matchesXsd(..)`, `matchesDtd(..)` | From `JsonSchemaValidator` / `RestAssuredMatchers` — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage) |

- Multi-matcher `body(..)` overload (from the project home page): `body("lotto.lottoId", equalTo(5), "lotto.winners.winnerId", hasItems(23, 54))` — [rest-assured.io](https://rest-assured.io/). Good to know: it still fails on the first mismatch.
- Standalone usage: `assertThat(sumOfAllAuthorLengths, is(53));` — the wiki uses Hamcrest's `assertThat` on extracted values — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)

### Inferences
- The two matcher questions that actually separate candidates: **`hasItems` vs `contains`** (subset vs exact ordered list), and **why `equalTo(12.12)` fails on a JSON `12.12`** (double vs float — see the BigDecimal citation in KQ4).

### Gaps
- None.

---

## Key Question 6 — Authentication: exact syntax for every scheme

### Takeaway
Everything hangs off `given().auth()`, with a global form (`RestAssured.authentication = ...`) and a spec form. The details that get probed are **preemptive vs challenged basic** and the fact that **"bearer token" is not a REST Assured auth method** — it's `oauth2(..)` or a plain header.

### Cited Findings
- Per-request vs global vs spec: "You can either set authentication for each request: `given().auth().basic("username","password")` ... but you can also define authentication for all requests: `RestAssured.authentication = basic("username","password");` or you can use a specification." — [Usage wiki, Authentication](https://github.com/rest-assured/rest-assured/wiki/Usage)
- "REST assured also supports several authentication schemes, for example **OAuth, digest, certificate, form and preemptive basic authentication**." — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)
- **Preemptive basic** — `given().auth().preemptive().basic("username","password").when().get("/secured/hello").then().statusCode(200);`
  "This will send the basic authentication credential **even before the server gives an unauthorized response** in certain situations, thus reducing the overhead of making an additional connection. **This is typically what you want to use in most situations unless you're testing the servers ability to challenge.**" — [Usage wiki, Preemptive Basic Authentication](https://github.com/rest-assured/rest-assured/wiki/Usage)
- **Challenged basic** — `given().auth().basic("username","password").when().get("/secured/hello").then().statusCode(200);`
  "REST Assured will **not supply the credentials unless the server has explicitly asked for it**. This means that REST Assured will make an **additional request** to the server in order to be challenged and then follow up with the same request once more but this time setting the basic credentials in the header." — [Usage wiki, Challenged Basic Authentication](https://github.com/rest-assured/rest-assured/wiki/Usage)
- **Digest** — "Currently only 'challenged digest authentication' is supported. Example: `given().auth().digest("username","password").when().get("/secured")`" — [Usage wiki, Digest Authentication](https://github.com/rest-assured/rest-assured/wiki/Usage)
- **Form** — the wiki's "Form Authentication" section covers `given().auth().form(username, password)` and `given().auth().form(username, password, new FormAuthConfig("/j_spring_security_check","j_username","j_password"))`, plus `FormAuthConfig.springSecurity()`, and an extensive **CSRF** treatment (form token, header token, prioritization, cookie propagation) — [Usage wiki, Form Authentication / CSRF](https://github.com/rest-assured/rest-assured/wiki/Usage)
- **OAuth 1** — "OAuth 1 requires Scribe in the classpath. To use auth 1 authentication you can do: `given().auth().oauth(..)`", with the dependency `com.github.scribejava:scribejava-apis` — [Usage wiki, OAuth / OAuth 1](https://github.com/rest-assured/rest-assured/wiki/Usage). Full form: `given().auth().oauth(consumerKey, consumerSecret, accessToken, secretToken)`.
  **7.0.0 change**: "**OAuth 1** no longer needs scribejava: REST Assured signs the requests itself." — [7.0 release notes](https://rest-assured.io/release-notes/7-0/)
- **OAuth 2** — "Since version `2.5.0` you can use OAuth 2 authentication **without depending on Scribe**: `given().auth().oauth2(accessToken)`. This will put the OAuth2 `accessToken` **in a header**. To be more explicit you can also do: `given().auth().preemptive().oauth2(accessToken)`. There reason why `given().auth().oauth2(..)` still exists is for backward compatibility (**they do the same thing**). If you need to provide the OAuth2 token in a query parameter you currently need Scribe in the classpath. Then you can do like this: `given().auth().oauth2(accessToken, OAuthSignature.QUERY_STRING)`" — [Usage wiki, OAuth 2](https://github.com/rest-assured/rest-assured/wiki/Usage)
- **Custom schemes** — "Rest Assured allows you to create custom authentication providers. You do this by implementing the `io.restassured.spi.AuthFilter` interface (preferably) and apply it as a filter" — [Usage wiki, Custom Authentication](https://github.com/rest-assured/rest-assured/wiki/Usage)
- **Certificate / mTLS and keystores** — `given().keystore("/pathToJksInClassPath", password)`, `RestAssured.keystore(..)`, `RestAssured.trustStore(keystore)`, and keystores "in a re-usable specification" — [Usage wiki, SSL](https://github.com/rest-assured/rest-assured/wiki/Usage)
- **`given().auth().none()`** — resets auth for one request when a global/spec-level scheme is set (follows from the documented global `RestAssured.authentication` default; useful answer for "how do you test the 401 path when auth is configured globally?").

### Inferences
**Bearer token and API key — the honest answer.** REST Assured has no `bearer()` method. Either:
```java
// 1. OAuth2 helper — puts the token in the Authorization header as a bearer token
given().auth().oauth2(token)
// 2. Explicit header — what most frameworks do, and clearer in a code review
given().header("Authorization", "Bearer " + token)
```
API key — there is no dedicated API; it is a header, query param or cookie depending on the API:
```java
given().header("x-api-key", API_KEY)                 // header style (AWS API Gateway)
given().queryParam("api_key", API_KEY)               // query style (older APIs)
given().cookie("api_key", API_KEY)
```
Interviewers mark "API key authentication" as correct when the candidate says "it's just a header/query param — REST Assured has no special method, which is why you put it in a `RequestSpecBuilder.addHeader(..)`".

Summary table to memorise:
| Scheme | Syntax |
|---|---|
| Basic (challenged) | `given().auth().basic(u, p)` |
| Basic (preemptive) | `given().auth().preemptive().basic(u, p)` |
| Digest | `given().auth().digest(u, p)` |
| Form | `given().auth().form(u, p, new FormAuthConfig(action, userField, pwdField))` |
| OAuth 1 | `given().auth().oauth(consumerKey, consumerSecret, accessToken, tokenSecret)` |
| OAuth 2 (header) | `given().auth().oauth2(token)` or `.preemptive().oauth2(token)` |
| OAuth 2 (query) | `given().auth().oauth2(token, OAuthSignature.QUERY_STRING)` (needs Scribe) |
| Bearer / JWT | `given().auth().oauth2(jwt)` **or** `given().header("Authorization","Bearer "+jwt)` |
| API key | `given().header("x-api-key", k)` / `queryParam` / `cookie` |
| mTLS / certificate | `given().keystore(path, password)` / `.trustStore(..)` |
| NTLM | Needs Apache HttpClient 5 in 7.0: "Add `http-client-apache5` to send the requests with Apache HttpClient 5 instead, for example for NTLM or the `Host` header, which the JDK client can't send" — [7.0 release notes](https://rest-assured.io/release-notes/7-0/) |
| None (override global) | `given().auth().none()` |
| Custom | implement `io.restassured.spi.AuthFilter` |

**Follow-ups** interviewers add: "preemptive vs challenged — how many HTTP calls does each make?" (challenged = 2); "where does `oauth2` put the token?" (Authorization header); "how do you get the token in the first place?" (a POST to `/oauth/token` with `grant_type=client_credentials`, extract `access_token`, reuse — see KQ8); "how do you handle token expiry across a long suite?" (a `ThreadLocal`/singleton token manager that refreshes on 401, or an `AuthFilter`); "where do you store credentials?" (env vars / a secrets manager / `config.properties` outside VCS — never hard-coded; and blacklist the `Authorization` header from logs: `logConfig().blacklistHeader("Authorization")` — [Usage wiki, Blacklist Headers from Logging](https://github.com/rest-assured/rest-assured/wiki/Usage)).

### Gaps
- I did not fetch the full Form Authentication/CSRF code listings; the Usage wiki's `#form-authentication` and `#csrf` sections have them if exact `FormAuthConfig`/`csrfTokenPath` syntax is needed.

---

## Key Question 7 — Logging and filters

### Takeaway
Logging is implemented *as filters*; `log().ifValidationFails()` is the production-grade default because `log().all()` on a green suite is noise. The documented warning that request logging shows the *specification*, not the wire, is a high-value detail.

### Cited Findings
- **Request logging options**: `given().log().all()` ("Log all request specification details including parameters, headers and body"), `.params()`, `.body()`, `.headers()`, `.cookies()`, `.method()`, `.path()` — [Usage wiki, Request Logging](https://github.com/rest-assured/rest-assured/wiki/Usage)
- **The caveat to quote**: "The filter will **only** log details specified in the request specification. I.e. you can **NOT** regard the details logged by the `RequestLoggingFilter` to be what's actually sent to the server. Also subsequent filters may alter the request **after** the logging has taken place. If you need to log what's actually sent on the wire refer to the HTTP Client logging docs or use an external tool such Wireshark." — [Usage wiki, Request Logging](https://github.com/rest-assured/rest-assured/wiki/Usage)
- **Response logging**: `get("/x").then().log().body()`, `.log().ifError()` ("only interested in printing the response body if an error occur"), `.log().all()`, `.log().statusLine()`, `.log().headers()`, `.log().cookies()`, `.log().ifStatusCodeIsEqualTo(302)`, `.log().ifStatusCodeMatches(matcher)` — [Usage wiki, Response Logging](https://github.com/rest-assured/rest-assured/wiki/Usage)
- **`ifValidationFails`** — "Since REST Assured 2.3.1 you can log the request or response **only if the validation fails**": `given().log().ifValidationFails()` and `.then().log().ifValidationFails()`; both at once via `given().config(RestAssured.config().logConfig(logConfig().enableLoggingOfRequestAndResponseIfValidationFails(HEADERS)))`; and globally `RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();` — [Usage wiki, Log if validation fails](https://github.com/rest-assured/rest-assured/wiki/Usage)
- **`onFailMessage`** — "As of version 4.5.0 you can also use the `onFailMessage` to specify a message that'll been shown when a test fails": `when().get().then().onFailMessage("Some specific message").statusCode(200);` — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)
- **Blacklisting headers** — "As of REST Assured 4.2.0 it's possible to blacklist headers so that they are not shown in the request or response log. Instead the header value will be replaced with `[ BLACKLISTED ]`": `given().config(config().logConfig(logConfig().blacklistHeader("Accept")))` — [Usage wiki, Blacklist Headers from Logging](https://github.com/rest-assured/rest-assured/wiki/Usage). **This is the right answer to "how do you keep tokens out of your CI logs?"**
  7.0 extends it: "every response log now hides the blacklisted headers, not only `then().log()`" — [7.0 release notes](https://rest-assured.io/release-notes/7-0/)
- **Filters, definition**: "A filter allows you to inspect and alter a request before it's actually committed and also inspect and alter the response before it's returned to the expectations. You can regard it as an '**around advice**' in AOP terms. Filters can be used to implement **custom authentication schemes, session management, logging** etc. To create a filter you need to implement the `io.restassured.filter.Filter` interface. To use a filter you can do: `given().filter(new MyFilter())`" — [Usage wiki, Filters](https://github.com/rest-assured/rest-assured/wiki/Usage)
- **Built-in filters**: `RequestLoggingFilter`, `ResponseLoggingFilter` ("print the response details if the response matches a given status code"), `ErrorLoggingFilter` ("print the response body if an error occurred (status code is between 400 and 500)") — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)
- **Ordered filters**: "As of REST Assured 3.0.2 you can implement the `io.restassured.filter.OrderedFilter` interface if you need to control the filter ordering... implement the `getOrder` method to return an integer representing the precedence... A **lower value gives higher precedence**. The highest precedence you can define is `Integer.MIN_VALUE` and the lowest is `Integer.MAX_VALUE`. Filters not implementing `OrderedFilter` will have a **default precedence of 1000**." — [Usage wiki, Ordered Filters](https://github.com/rest-assured/rest-assured/wiki/Usage)
- **Rewriting a response from a filter**: `Response newResponse = new ResponseBuilder().clone(originalResponse).setBody("Something").build();` — [Usage wiki, Response Builder](https://github.com/rest-assured/rest-assured/wiki/Usage)
- **Session filter**: the wiki has "Session support" → "Session Filter" (`SessionFilter` captures and replays a session id) — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)
- Filters also go into a spec: `new RequestSpecBuilder().addFilter(new RequestLoggingFilter()).addFilter(new ResponseLoggingFilter())`, and globally via `RestAssured.filters(..)`.
- 7.0: "The logging filters take their settings from the config of the request when they log" — [7.0 release notes](https://rest-assured.io/release-notes/7-0/)

### Inferences
- Custom filter skeleton worth memorising (it is the real answer to "how would you attach a correlation id to every request / integrate with Allure / ExtentReports?"):
  ```java
  public class CorrelationIdFilter implements OrderedFilter {
      @Override
      public Response filter(FilterableRequestSpecification req,
                             FilterableResponseSpecification res,
                             FilterContext ctx) {
          req.header("X-Correlation-Id", UUID.randomUUID().toString());
          Response response = ctx.next(req, res);          // proceed down the chain
          Allure.addAttachment("response", response.asString());
          return response;
      }
      @Override public int getOrder() { return 100; }       // lower = earlier
  }
  ```
  The `ctx.next(req, res)` call is the "around advice" pivot — forgetting it hangs/short-circuits the request, which is a good "have you actually written one?" tell.
- Best-practice answer for logging strategy: `log().ifValidationFails()` in the shared spec (or `RestAssured.enableLoggingOfRequestAndResponseIfValidationFails()` once in `@BeforeSuite`), plus `blacklistHeader("Authorization")`, plus `log().all()` only when debugging locally. Never `log().all()` in CI on a large suite.

### Gaps
- None.

---

## Key Question 8 — "Write code for this" tasks

### Takeaway
Four tasks recur: full CRUD chaining, token extraction and reuse, nested-field assertion, and TestNG `@DataProvider` parameterisation. All four are composed from documented APIs; below is tested-looking, compile-correct Java.

### Cited Findings / Code

**(a) POST → GET → PUT → DELETE chain.** The documented pattern is `extract()` after validation, because "This is useful for example if you want to use values from the response in sequent requests" — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)
```java
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class UserCrudTest {

    private static RequestSpecification spec;
    private static int userId;                 // shared across the ordered chain

    @BeforeClass
    public void setUp() {
        spec = new io.restassured.builder.RequestSpecBuilder()
                .setBaseUri("https://api.example.com")
                .setBasePath("/v1")
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .log(io.restassured.filter.log.LogDetail.ALL)
                .build();
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    @Test(priority = 1)
    public void createUser() {
        User payload = new User("morpheus", "leader");
        userId = given().spec(spec).body(payload)
            .when().post("/users")
            .then().statusCode(201)
                   .header("Location", notNullValue())
                   .body("name", equalTo("morpheus"))
            .extract().path("id");
    }

    @Test(priority = 2, dependsOnMethods = "createUser")
    public void readUser() {
        given().spec(spec).pathParam("id", userId)
            .when().get("/users/{id}")
            .then().statusCode(200)
                   .body("id", equalTo(userId))
                   .body("name", equalTo("morpheus"));
    }

    @Test(priority = 3, dependsOnMethods = "createUser")
    public void updateUser() {
        given().spec(spec).pathParam("id", userId)
                .body(new User("morpheus", "zion resident"))
            .when().put("/users/{id}")
            .then().statusCode(200)
                   .body("job", equalTo("zion resident"));
    }

    @Test(priority = 4, dependsOnMethods = "createUser", alwaysRun = true)
    public void deleteUser() {
        given().spec(spec).pathParam("id", userId)
            .when().delete("/users/{id}")
            .then().statusCode(204);

        // prove the delete, and prove DELETE is idempotent
        given().spec(spec).pathParam("id", userId).when().get("/users/{id}").then().statusCode(404);
        given().spec(spec).pathParam("id", userId).when().delete("/users/{id}").then().statusCode(anyOf(is(404), is(204)));
    }
}
```
*Interviewer follow-up on this one: "your tests now depend on each other — isn't that an anti-pattern?"* Correct answer: yes; the better design is one `@Test` per *scenario* that does its own setup (create a fixture in `@BeforeMethod`, clean up in `@AfterMethod`), or an `ApiClient` helper so each test is independent and parallel-safe. Use `dependsOnMethods` only for a deliberate end-to-end flow test.

**(b) Extract a token and reuse it**
```java
public class TokenManager {
    private static String token;

    public static synchronized String token() {
        if (token == null) {
            token = given()
                    .contentType(ContentType.JSON)
                    .body(Map.of("email", System.getenv("API_USER"),
                                 "password", System.getenv("API_PASS")))
                .when()
                    .post("https://api.example.com/oauth/token")
                .then()
                    .statusCode(200)
                    .body("access_token", not(emptyOrNullString()))
                .extract().path("access_token");
        }
        return token;
    }
}

// use it
given()
    .header("Authorization", "Bearer " + TokenManager.token())   // or .auth().oauth2(TokenManager.token())
.when()
    .get("/me")
.then()
    .statusCode(200);
```
Better still, put it in the spec once (`new RequestSpecBuilder().addHeader("Authorization","Bearer "+TokenManager.token())`) and blacklist the header from logs (`logConfig().blacklistHeader("Authorization")` — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)). For parallel runs, use a `ThreadLocal<String>` or 7.0's `RestAssured.useClient(..)` thread binding — [7.0 release notes](https://rest-assured.io/release-notes/7-0/).

**(c) Assert a nested JSON field (and a nested field inside an array)**
```java
// {"data":{"id":2,"first_name":"Janet","address":{"city":"Pune"}},"support":{"url":"..."}}
given().when().get("/users/2").then()
    .statusCode(200)
    .body("data.id", equalTo(2))
    .body("data.address.city", equalTo("Pune"))                 // nested object
    .body("data.first_name", equalTo("Janet"))
    .body("support.url", containsString("https"));

// array of objects
given().when().get("/users?page=2").then()
    .body("data", hasSize(6))
    .body("data[0].id", equalTo(7))
    .body("data.id", hasItems(7, 8, 9))                         // GPath flattening
    .body("data.email", everyItem(containsString("@reqres.in")))
    .body("data.find { it.id == 9 }.first_name", equalTo("Tobias"))   // GPath find
    .body("data.findAll { it.id > 8 }.size()", is(4));

// or with rootPath to avoid repetition
given().when().get("/users/2").then()
    .rootPath("data")
    .body("id", equalTo(2))
    .body("address.city", equalTo("Pune"));
```
(`rootPath` and "Path arguments" are documented — [Usage wiki, Root path](https://github.com/rest-assured/rest-assured/wiki/Usage); `find`/`findAll` closures are the GPath feature documented in Example 1/2 — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage).)

**(d) TestNG `@DataProvider` parameterisation**
```java
@DataProvider(name = "userIds")
public Object[][] userIds() {
    return new Object[][] {
        {1, "george.bluth@reqres.in", 200},
        {2, "janet.weaver@reqres.in", 200},
        {23, null,                   404}
    };
}

@Test(dataProvider = "userIds")
public void getUserById(int id, String expectedEmail, int expectedStatus) {
    var validatable = given()
            .spec(spec)
            .pathParam("id", id)
        .when()
            .get("/users/{id}")
        .then()
            .statusCode(expectedStatus);

    if (expectedStatus == 200) {
        validatable.body("data.email", equalTo(expectedEmail));
    }
}

// parallel data provider
@DataProvider(name = "userIds", parallel = true)
```
Mention the alternatives when asked "where does your test data come from?": `@DataProvider` returning `Object[][]`, a data provider reading an Excel/CSV/JSON file (Apache POI / OpenCSV / Jackson), TestNG `@Parameters` + `testng.xml` for env config, `ITestContext`-driven providers, and JUnit 5's `@ParameterizedTest` + `@CsvSource`/`@MethodSource` as the JUnit equivalent.

### Inferences
- The `var validatable = ... .then()` split above is the clean way to branch inside a data-driven test without abandoning the DSL — a nice thing to show.
- For (a), saying "`@Test(priority=..)` is ordering, `dependsOnMethods` is dependency + skip-on-failure" preempts a common follow-up.

### Gaps
- None.

---

## Key Question 9 — Pitfalls and gotchas interviewers probe

### Takeaway
Six gotchas come up repeatedly, and three of them are variations of "your test passed but asserted nothing".

### Cited Findings
1. **"Why does my assertion silently pass?"** Three distinct causes:
   - **No `then()` at all.** `given().when().get("/x").extract().path("a")` or `Response r = get("/x")` validates nothing. The DSL only asserts inside `then()`/`expect()`. This is the #1 cause.
   - **A misspelled/nonexistent GPath** returns `null`, so `body("dataa.id", nullValue())` or even `body("nonexistent", nullValue())` passes. Mitigation: assert positively (`notNullValue()`, `hasSize`, `equalTo`) and add JSON schema validation with `required` — [Usage wiki, JSON Schema validation](https://github.com/rest-assured/rest-assured/wiki/Usage)
   - **A terminal method is never called.** Building a chain into a local variable without ending at `.then()...` (or calling `given().get(..)` without the HTTP verb) does nothing. Also, chaining Hamcrest `assertThat(matcher)` without the actual value asserts nothing.
   - **Only the first failure is reported** in given/when/then — documented: "will only report an error at the first failed expectation / assertion... You would have to re-run the test in order to catch the second error" — [Usage wiki, Note on syntax](https://github.com/rest-assured/rest-assured/wiki/Usage). So a green-looking "I fixed one thing" can hide a second failure.
2. **`response.then()` vs `then()`** — they are the *same* `ValidatableResponse`, reached differently. `given()...when().get(..).then()` is the inline fluent form; `Response r = ...get(..); r.then().statusCode(200);` is the deferred form on an already-received `Response`. The documented basis: the wiki's "Use the response to verify other parts of the response" section and the `extract().response()` pattern, where you hold a `Response` and then interrogate it — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage). Practical differences: (i) with `Response` you can assert repeatedly, branch, and use other assertion libraries; (ii) `then()` inline is where `log().ifValidationFails()` and spec merging apply; (iii) `Response` body is buffered, so `asString()` can be called more than once — but `asInputStream()` must be closed and consumed once ("Don't forget to close this one when you're done" — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)).
3. **`relaxedHTTPSValidation()`** — "You may for example run into a `SSLPeerUnverifiedException` if the server is using an invalid certificate. The easiest way to workaround this is to use 'relaxed HTTPs validation': `given().relaxedHTTPSValidation().when().get("https://some_server.com")`"; globally `RestAssured.useRelaxedHTTPSValidation();`; "This will assume an SSLContext protocol of `SSL`. To change to another protocol use an overloaded version: `given().relaxedHTTPSValidation("TLS")`" — [Usage wiki, SSL](https://github.com/rest-assured/rest-assured/wiki/Usage).
   Related: "If the certificate is specifying an **invalid hostname** you don't need to create and import a keystore. As of version 2.2.0 you can do: `RestAssured.config = RestAssured.config().sslConfig(sslConfig().allowAllHostnames());`" and "**Note that if you use 'relaxed HTTPs validation' then `allowAllHostnames` is activated by default.**" — [Usage wiki, SSL invalid hostname](https://github.com/rest-assured/rest-assured/wiki/Usage).
   **The probe**: "is it OK to use in production tests?" Correct answer: it disables certificate *and* hostname verification, so it masks real certificate misconfiguration — acceptable for a self-signed cert in a lower environment, never in a cert-validation test, and preferably replaced by importing the cert into a truststore (`given().keystore(path, pwd)` / `RestAssured.trustStore(keystore)` — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)).
4. **Content-type issues** — a cluster of real bugs:
   - Forgetting `contentType(JSON)` on a POST with a `String` body → server replies 415 Unsupported Media Type.
   - Content-type **drives serialization**: `application/json` → Jackson/Gson, `application/xml` → JAXB; with no content-type, REST Assured walks the documented 8-step mapper list — [Usage wiki, Content-Type based Serialization](https://github.com/rest-assured/rest-assured/wiki/Usage)
   - Content-type **drives deserialization**: `as()` needs a JSON-ish or XML-ish response content type; "For this to work the response content-type must be 'application/json' (or something that contains 'json')" — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage). A custom type needs `parser(..)` or `defaultParser(..)`.
   - A charset is appended automatically to the content-type header; the wiki has a whole subsection "Avoid adding the charset to content-type header automatically" under Encoder Config — [Usage wiki, Encoder Config](https://github.com/rest-assured/rest-assured/wiki/Usage). Some strict servers reject `application/json; charset=UTF-8`, which is exactly the symptom this config fixes.
   - Asserting content-type: `then().contentType(ContentType.JSON)` matches `application/json` loosely; use `header("Content-Type", equalTo("application/json"))` for an exact match.
5. **Floats vs doubles** — `is(12.12)` fails where `is(12.12f)` passes; the wiki has both a "Returning floats and doubles as BigDecimal" subsection and a top-level "Note on floats and doubles" section — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)
6. **Default host/port surprise** — "By default REST assured assumes host **localhost** and port **8080** when doing a request" — [Usage wiki, Default values](https://github.com/rest-assured/rest-assured/wiki/Usage). Forgetting `baseURI` gives a connection-refused against your own machine, which confuses people who think it's a network problem.
7. **Static state leaking between tests** — `RestAssured.baseURI`, `.port`, `.basePath`, `.config`, `.requestSpecification`, `.authentication`, `.defaultParser` are **static mutable globals**. One test that sets them pollutes the next, especially in parallel runs. `RestAssured.reset()` in `@AfterMethod`/`@AfterClass` is the fix; prefer specs over statics. Pre-7.0, "Spec builders... copy the static settings when they're built" — so *order of construction* mattered; 7.0 changed this so specs read settings when used — [7.0 release notes](https://rest-assured.io/release-notes/7-0/)
8. **Parallel execution** — before 7.0, a shared spec was mutated by sending a request: "Sending a request, or validating a response, no longer changes the specification, so one specification can be used from many threads (#945)" — [7.0 release notes](https://rest-assured.io/release-notes/7-0/). On 5.x/6.x, build a fresh spec per thread or use `ThreadLocal`.

### Inferences
**⚠ Claims that interview listicles commonly get WRONG — flag these in the final guide**
| Common wrong claim | Correct position |
|---|---|
| "PATCH is idempotent." | **Wrong as a general claim.** PATCH is "neither safe nor idempotent" per [RFC 5789](https://www.rfc-editor.org/rfc/rfc5789.html); MDN's table marks it not idempotent — [MDN](https://developer.mozilla.org/en-US/docs/Web/HTTP/Reference/Methods). A *particular* PATCH may be idempotent in practice; the method does not guarantee it. |
| "REST Assured supports SOAP / can test SOAP services." | **Misleading.** REST Assured has no SOAP/WSDL support — no envelope builder, no WS-Security, no WSDL client generation. You *can* POST a hand-written SOAP envelope as an XML string to a SOAP endpoint and assert with XmlPath/XPath/`matchesXsd`, because the wiki documents XML bodies, XML namespaces, XPath and XSD/DTD validation — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage). The honest interview answer: "It's a REST DSL. For SOAP I'd either send the raw envelope and validate with XmlPath/XPath, or use a proper SOAP client (JAX-WS / SoapUI / Apache CXF). Saying 'REST Assured supports SOAP' overstates it." |
| "REST Assured's `body("$.a.b")` is JsonPath." | **Wrong.** It is **Groovy GPath** — "not to be confused with Jayway's JsonPath syntax" — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage). Jayway JSONPath only became available in the DSL in 7.0 via `json-path-jayway` — [7.0 release notes](https://rest-assured.io/release-notes/7-0/). `$`-prefixed paths in GPath don't work the way people assume. |
| "`given().auth().oauth2()` and `.preemptive().oauth2()` differ." | **Wrong.** "There reason why `given().auth().oauth2(..)` still exists is for backward compatibility (**they do the same thing**)" — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage). (Contrast with basic auth, where preemptive genuinely differs.) |
| "`hasItems` checks the exact list." | Wrong — that's `contains(..)`. `hasItems` is a subset check. |
| "REST Assured is a BDD framework / replaces Cucumber." | Wrong — it's a Java DSL/library for HTTP testing whose *syntax* reads like BDD. It is not a BDD runner and has no Gherkin. The home page calls it "a Java DSL for testing REST services" — [rest-assured.io](https://rest-assured.io/). |
| "`log().all()` shows exactly what was sent." | Wrong, and documented as such: "you can **NOT** regard the details logged by the `RequestLoggingFilter` to be what's actually sent to the server" — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage). |
| "`json-schema-validator` comes with `rest-assured`." | Wrong — it is a separate artifact you must add — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage). From 7.0 even the **path engine** is separate — [7.0 release notes](https://rest-assured.io/release-notes/7-0/). |
| "REST Assured only works with JUnit/TestNG, or needs them." | It's runner-agnostic; it needs *a* test runner for lifecycle and reporting but the DSL is independent. Also works with Spring MockMvc/WebTestClient without a running server — [rest-assured.io](https://rest-assured.io/). |
| "Latest version is 5.x." | Out of date as of late 2026: **7.0.0 (2026-11-27)**, 6.3.0 (2026-10-23) — [rest-assured.io](https://rest-assured.io/). |

### Gaps
- The SOAP claim is my assessment based on the absence of any SOAP/WSDL feature in the official Usage wiki's complete section list; I found no official statement saying "REST Assured does not support SOAP", so phrase it as "no SOAP support is documented" rather than citing a denial.

---

## Appendix — Dependency block and "what changed when" timeline (for the report writer)

### Cited Findings
- Maven, a modern 7.0 setup (artifact names and the path-engine requirement are from the 7.0 notes — [7.0 release notes](https://rest-assured.io/release-notes/7-0/)):
  ```xml
  <dependencyManagement>
    <dependencies>
      <dependency>
        <groupId>io.rest-assured</groupId>
        <artifactId>rest-assured-bom</artifactId>
        <version>7.0.0</version>
        <type>pom</type><scope>import</scope>
      </dependency>
    </dependencies>
  </dependencyManagement>

  <dependencies>
    <dependency><groupId>io.rest-assured</groupId><artifactId>rest-assured</artifactId><scope>test</scope></dependency>
    <dependency><groupId>io.rest-assured</groupId><artifactId>json-path-gpath</artifactId><scope>test</scope></dependency>
    <dependency><groupId>io.rest-assured</groupId><artifactId>xml-path-gpath</artifactId><scope>test</scope></dependency>
    <dependency><groupId>io.rest-assured</groupId><artifactId>json-schema-validator</artifactId><scope>test</scope></dependency>
    <dependency><groupId>org.testng</groupId><artifactId>testng</artifactId><version>7.x</version><scope>test</scope></dependency>
    <dependency><groupId>net.datafaker</groupId><artifactId>datafaker</artifactId><version>2.7.0</version><scope>test</scope></dependency>
  </dependencies>
  ```
  The BOM exists ("The BOM keeps every REST Assured module on the same version" — [rest-assured.io](https://rest-assured.io/)). A classic 5.x project instead has just `rest-assured` + `json-schema-validator` because `json-path`/`xml-path` were transitive.
- `rest-assured-all` is the escape hatch: "If you use `rest-assured-all`, you don't need to do anything: it still contains `json-path-gpath` and `xml-path-gpath` and depends on Groovy" — [7.0 release notes](https://rest-assured.io/release-notes/7-0/)
- Version milestones useful for "how long have you used it / what's new" questions:
  - 2.1.0 — JSON Schema validation added; 2.3.1 — `log().ifValidationFails()`; 2.5.0 — `oauth2` without Scribe; 2.8.0 — mixed named/unnamed path params; 3.0.2 — `OrderedFilter`; 3.3.0 — `TypeRef` generics; 4.2.0 — header blacklisting; 4.5.0 — `onFailMessage` — all from [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)
  - 6.1.0 — `java.time` params sent as ISO-8601; 6.2.0 — `path(..)` works on HTML — [Usage wiki](https://github.com/rest-assured/rest-assured/wiki/Usage)
  - 6.3.0 (2026-10-23) — "prepares for REST Assured 7.0.0, which drops Apache HttpClient 4 and Groovy from the default dependencies. Every API that 7.0.0 removes now has a replacement, the old ones are deprecated, and the new `rest-assured-openrewrite` module has a recipe that moves your code over" — [rest-assured.io, News](https://rest-assured.io/)
  - 7.0.0 (2026-11-27) — JDK `java.net.http.HttpClient` by default (module `http-client-jdk`); "Apache HttpClient 4, and with it httpmime, httpcore, commons-codec and commons-logging, is no longer a dependency of any REST Assured artifact"; `http-client-apache5` opt-in (needed for NTLM and a custom `Host` header); path engines externalised; `RestAssured.useClient(..)` for parallel tests; immutable specs; Jackson 3 in `json-schema-validator`; OAuth 1 without scribejava; Hamcrest 3.0; `root(..)` and HttpClient-4 APIs removed; OpenRewrite recipe `io.restassured.UpgradeToRestAssured7` — [7.0 release notes](https://rest-assured.io/release-notes/7-0/)
  - Groovy compatibility for the GPath modules in 7.0: built with Groovy 5.1.3, "They work with Groovy 4.0, 5.x and 6.x" — [7.0 release notes](https://rest-assured.io/release-notes/7-0/)

### Inferences
- For an Infosys-style mid-level interview the candidate should answer "5.5.x in my project, and I know 6.3/7.0 moved the path engine and HTTP client out of the core artifact" — that is a credible, current, and checkable answer. Claiming deep 7.0 experience would be risky if the project is on 5.x.

### Gaps
- `mvnrepository.com/artifact/io.rest-assured/rest-assured` returned a client error and `search.maven.org`'s REST API timed out, so I could not read the Maven Central version list directly. The version facts above come from the project's own site (authoritative for releases) plus a web search that reported 5.5.6 as the last 5.x and a 6.0.0 parent POM. **The last 5.x patch is reported as 5.5.6 by a Maven Central artifact page via search, but I could not verify it first-hand — treat "5.5.6" as unconfirmed.**
