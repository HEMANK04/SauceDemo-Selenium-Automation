package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Reads values from src/test/resources/config.properties
 * Example: ConfigReader.get("url") returns https://www.saucedemo.com/
 */
public class ConfigReader {

    private static Properties properties = new Properties();

    // Runs once, when the class is used for the first time
    static {
        try {
            FileInputStream file = new FileInputStream("src/test/resources/config.properties");
            properties.load(file);
            file.close();
        } catch (IOException e) {
            throw new RuntimeException("config.properties file not found: " + e.getMessage());
        }
    }

    public static String get(String key) {
        return properties.getProperty(key);
    }
}
