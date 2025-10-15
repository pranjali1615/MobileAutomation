package util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Config {
    private static Properties properties = new Properties();
    private static final String DEFAULT_ENV = "local";

    static {
        loadProperties();
    }

    private static void loadProperties() {
        String env = System.getProperty("env", DEFAULT_ENV);
        String configFile = "config/" + env + ".properties";
        
        try (InputStream input = Config.class.getClassLoader().getResourceAsStream(configFile)) {
            if (input != null) {
                properties.load(input);
                System.out.println("Loaded configuration from: " + configFile);
            } else {
                System.out.println("Configuration file not found: " + configFile + ", using defaults");
            }
        } catch (IOException e) {
            System.out.println("Error loading configuration: " + e.getMessage());
        }
    }

    public static String getProperty(String key, String defaultValue) {
        // System properties override file properties
        String systemProperty = System.getProperty(key);
        if (systemProperty != null) {
            return systemProperty;
        }
        return properties.getProperty(key, defaultValue);
    }

    public static String getAppiumServer() {
        return getProperty("appium.server", "http://127.0.0.1:4723");
    }

    public static String getDeviceName() {
        return getProperty("device.name", "emulator-5554");
    }

    public static String getAppPackage() {
        return getProperty("app.package", "com.example");
    }

    public static String getAppActivity() {
        return getProperty("app.activity", ".MainActivity");
    }

    public static String getPlatformName() {
        return getProperty("platform.name", "Android");
    }
}
