
package com.omkar.automation.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static final Properties properties = new Properties();

    static {

        String configPath =
                "src/test/resources/config.properties";

        try (FileInputStream file =
                     new FileInputStream(configPath)) {

            properties.load(file);

        } catch (IOException e) {

            System.out.println(
                    "Local config.properties not found. "
                    + "Using environment variables where available."
            );
        }
    }

    public static String getProperty(String key) {

        // Environment variable overrides local properties
        String environmentKey = getEnvironmentKey(key);

        String environmentValue =
                System.getenv(environmentKey);

        if (environmentValue != null
                && !environmentValue.isBlank()) {

            return environmentValue;
        }

        String value = properties.getProperty(key);

        if (value == null || value.isBlank()) {

            throw new RuntimeException(
                    "Configuration value missing for: " + key
                    + ". Set it in config.properties "
                    + "or as environment variable "
                    + environmentKey
            );
        }

        return value;
    }

    private static String getEnvironmentKey(String key) {

        switch (key) {

            case "baseUrl":
                return "BASE_URL";

            case "browser":
                return "BROWSER";

            case "explicitWait":
                return "EXPLICIT_WAIT";

            case "testEmail":
                return "TEST_EMAIL";

            case "testPassword":
                return "TEST_PASSWORD";

            default:
                return key.toUpperCase();
        }
    }
}
