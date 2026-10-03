package com.qa.opencart.Utilities;

import java.util.Locale;
import java.util.Properties;

/**
 * Shared helpers for resolving runtime configuration in local and CI runs.
 */
public final class ConfigUtil {

    private ConfigUtil() {
        // Utility class.
    }

    /**
     * Resolves the test environment using JVM properties first, then CI
     * environment variables, and finally defaults to LOCAL.
     */
    public static String resolveEnvironmentName() {
        String environment = firstNonBlank(
                System.getProperty("test.env"),
                System.getProperty("env"),
                System.getProperty("envName"),
                System.getenv("TEST_ENV"),
                System.getenv("ENV"),
                System.getenv("ENV_NAME")
        );

        return (environment == null ? "LOCAL" : environment)
                .toUpperCase(Locale.ROOT);
    }

    /**
     * Returns the first non-null, non-blank value after trimming it.
     */
    public static String firstNonBlank(String... values) {
        for (String value : values) {
            if (value != null && !value.isBlank()) {
                return value.trim();
            }
        }
        return null;
    }

    /**
     * Adds a property only when the supplied value is non-null and non-blank.
     */
    public static void setIfPresent(Properties properties, String key, String value) {
        if (value != null && !value.isBlank()) {
            properties.setProperty(key, value);
        }
    }
}
