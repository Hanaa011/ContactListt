package utilis;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties = new Properties();

    static {
        try {
            // جرب مسارات مختلفة للبحث عن الملف
            String[] possiblePaths = {
                    "src/test/resources/config.properties",
                    "config.properties",
                    "./config.properties"
            };

            boolean fileFound = false;
            for (String path : possiblePaths) {
                try {
                    FileInputStream file = new FileInputStream(path);
                    properties.load(file);
                    file.close();
                    fileFound = true;
                    System.out.println("Config file loaded from: " + path);
                    break;
                } catch (IOException e) {
                    // جرب المسار التالي
                }
            }

            if (!fileFound) {
                System.out.println("Config file not found. Using default values.");
                // قيم افتراضية إذا ما وجد الملف
                properties.setProperty("cl_url", "https://thinking-tester-contact-list.herokuapp.com/");
                properties.setProperty("browser", "chrome");
                properties.setProperty("environment", "test");
            }

        } catch (Exception e) {
            System.out.println("Error loading config file: " + e.getMessage());
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    public static String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }
}