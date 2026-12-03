package com.smartjobai.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * ConfigReader manages framework configuration.
 *
 * Configuration priority:
 *
 * 1. JVM system properties supplied through Maven.
 * 2. Values defined in config.properties.
 *
 * Example:
 * mvn clean test -Dbrowser=firefox
 */
public final class ConfigReader {

    private static final Logger logger =
            LogManager.getLogger(ConfigReader.class);

    private static final Properties PROPERTIES = new Properties();

    // Static block loads configuration once when the class is initialized.
    static {

        try (InputStream input = ConfigReader.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {

            if (input == null) {

                throw new IllegalStateException(
                        "config.properties not found in classpath."
                );
            }

            PROPERTIES.load(input);

            logger.info("Configuration properties loaded successfully.");

            System.out.println(
                    "SmartJob AI configuration loaded successfully."
            );

        } catch (IOException e) {

            logger.error("Unable to load config.properties.", e);

            throw new ExceptionInInitializerError(e);
        }
    }

    // Prevent object creation because this is a utility class.
    private ConfigReader() {

        throw new IllegalStateException("Utility class");
    }

    /**
     * Retrieves a configuration value.
     *
     * JVM system properties take priority over properties file values.
     *
     * @param key Configuration property name.
     * @return Configuration value.
     */
    public static String get(String key) {

        if (key == null || key.isBlank()) {

            throw new IllegalArgumentException(
                    "Configuration key cannot be null or empty."
            );
        }

        // First check whether Maven supplied a JVM system property.
        String systemValue = System.getProperty(key);

        if (systemValue != null && !systemValue.isBlank()) {

            logger.info(
                    "Using system property override for '{}': {}",
                    key,
                    systemValue.trim()
            );

            return systemValue.trim();
        }

        // If no system override exists, read from config.properties.
        String propertyValue = PROPERTIES.getProperty(key);

        if (propertyValue == null || propertyValue.isBlank()) {

            throw new IllegalArgumentException(
                    "Missing configuration property: " + key
            );
        }

        return propertyValue.trim();
    }

    /**
     * Retrieves a Boolean configuration value.
     *
     * @param key Configuration property name.
     * @return Boolean value.
     */
    public static boolean getBoolean(String key) {

        String value = get(key);

        if (!value.equalsIgnoreCase("true")
                && !value.equalsIgnoreCase("false")) {

            throw new IllegalArgumentException(
                    "Invalid Boolean configuration for "
                            + key + ": " + value
            );
        }

        return Boolean.parseBoolean(value);
    }

    /**
     * Retrieves an integer configuration value.
     *
     * @param key Configuration property name.
     * @return Integer value.
     */
    public static int getInt(String key) {

        try {

            return Integer.parseInt(get(key));

        } catch (NumberFormatException e) {

            throw new IllegalArgumentException(
                    "Invalid integer configuration for: " + key,
                    e
            );
        }
    }
}