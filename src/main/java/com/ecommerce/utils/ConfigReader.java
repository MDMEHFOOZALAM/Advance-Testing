package com.ecommerce.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * ConfigReader utility class is used to read properties from config.properties file.
 * This is a Singleton class to ensure only one instance of Properties is loaded in memory.
 */
public class ConfigReader {
    private static Properties properties;

    // Static block to initialize the properties file only once when the class is loaded
    static {
        try {
            // Define the path to our config.properties file
            String propertyFilePath = "src/main/resources/config.properties";

            // Open an input stream to read the file
            FileInputStream fis = new FileInputStream(propertyFilePath);

            // Initialize and load the properties
            properties = new Properties();
            properties.load(fis);

            // Close the input stream to avoid memory leaks
            fis.close();
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Configuration.properties not found at src/main/resources/config.properties");
        }
    }

    /**
     * Gets a property value based on its key.
     *
     * @param key The key of the property to fetch (e.g., "browser", "url")
     * @return The value of the property as a String
     */
    public static String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value != null) {
            return value;
        } else {
            throw new RuntimeException("Property " + key + " is not specified in the config.properties file.");
        }
    }
}
