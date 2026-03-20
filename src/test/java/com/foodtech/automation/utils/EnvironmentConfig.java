package com.foodtech.automation.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class EnvironmentConfig {

    private static final String DEFAULT_ENVIRONMENT = "local";
    private static final String ENVIRONMENT_SELECTOR = "environment";
    private static final Properties PROPERTIES = loadProperties();

    private EnvironmentConfig() {
    }

    public static String selectedEnvironment() {
        return firstNonBlank(
                System.getProperty(ENVIRONMENT_SELECTOR),
                System.getenv("TEST_ENV"),
                DEFAULT_ENVIRONMENT
        );
    }

    public static String apiBaseUrl() {
        return resolveRequiredProperty("api.base.url", "API_BASE_URL");
    }

    public static String seededOperatorIdentifier() {
        return resolveRequiredProperty("auth.identifier", "AUTH_IDENTIFIER");
    }

    public static String seededOperatorPassword() {
        return resolveRequiredProperty("auth.password", "AUTH_PASSWORD");
    }

    private static String resolveRequiredProperty(String propertyKey, String environmentKey) {
        String value = firstNonBlank(
                System.getProperty(propertyKey),
                System.getenv(environmentKey),
                PROPERTIES.getProperty(propertyKey)
        );

        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Missing required configuration value for " + propertyKey);
        }
        return value;
    }

    private static Properties loadProperties() {
        String resourcePath = "config/application-" + selectedEnvironment() + ".properties";
        Properties properties = new Properties();

        try (InputStream inputStream = EnvironmentConfig.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (inputStream == null) {
                throw new IllegalStateException("Configuration resource not found: " + resourcePath);
            }
            properties.load(inputStream);
            return properties;
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to load configuration resource: " + resourcePath, exception);
        }
    }

    private static String firstNonBlank(String... values) {
        for (String value : values) {
            if (value != null && !value.isBlank()) {
                return value;
            }
        }
        return null;
    }
}
