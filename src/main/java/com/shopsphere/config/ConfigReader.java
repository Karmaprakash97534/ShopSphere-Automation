package com.shopsphere.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import java.util.Properties;

/**
 * Loads classpath configuration and allows environment variables to override it.
 * Example: SHOPSPHERE_BASE_URL overrides the baseUrl property.
 */
public final class ConfigReader {
    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream input = ConfigReader.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new IllegalStateException("config.properties was not found on the classpath");
            }
            PROPERTIES.load(input);
        } catch (IOException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private ConfigReader() { }

    public static String get(String key) {
        String value = getOrDefault(key, null);
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Missing configuration key: " + key);
        }
        return value;
    }

    public static String getOrDefault(String key, String defaultValue) {
        String environmentKey = "SHOPSPHERE_" + key.replaceAll("([a-z])([A-Z])", "$1_$2")
                .toUpperCase(Locale.ROOT);
        String environmentValue = System.getenv(environmentKey);
        if (environmentValue != null && !environmentValue.isBlank()) {
            return environmentValue.trim();
        }

        String propertyValue = PROPERTIES.getProperty(key);
        return propertyValue == null ? defaultValue : propertyValue.trim();
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }
}
