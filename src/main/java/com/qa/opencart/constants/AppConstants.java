package com.qa.opencart.constants;

/**
 * Central place for constant expected values (page titles, etc.) used across
 * tests, so they live in one spot instead of being hardcoded in each test.
 */
public class AppConstants {
    /** Expected browser title of the OpenCart home page. */
    public static final String HOME_PAGE_TITLE= "Your Store";
    /** Expected browser title of the OpenCart login page. */
    public static final String LOGIN_PAGE_TITLE= "Account Login";
    public static final String UPDATED_USERNAME= "piyush wadhwa updated";
    public static final String PROD_CONFIGURATION_FILE = "./src/test/resources/config/config.properties";
    public static final String QA_CONFIGURATION_FILE =
            "./src/test/resources/config/QA.Config.properties";
    public static final String UAT_CONFIGURATION_FILE =
            "./src/test/resources/config/UAT.Config.properties";
    public static final String DEV_CONFIGURATION_FILE =
            "./src/test/resources/config/Dev.Config.properties";




}
