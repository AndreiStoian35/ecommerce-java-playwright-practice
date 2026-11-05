package utils;


import java.io.InputStream;
import java.util.Objects;
import java.util.Properties;


public class ConfigReader {

    static Properties properties = new Properties();

    static {

        try (InputStream input = ConfigReader.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {

            properties.load(input);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    public static String getBaseUrl() {

        return getValue("baseUrl");
    }

    public static String getStandardUsername() {
        return getValue("standardUser");
    }

    public static String getStandardPassword() {
        return getValue("standardPassword");
    }

    public static Boolean getHeadlessMode() {
        String value = getValue("headless");
        if (!value.equalsIgnoreCase("true")
                && !value.equalsIgnoreCase("false")) {
            throw new IllegalArgumentException(
                    "Invalid headless value: " + value
            );
        }
        return Boolean.parseBoolean(getValue("headless"));
    }

    public static String getBrowser(){
        return getValue("browser");
    }

    public static String getLockedOutUsername(){ return getValue("lockedOutUsername");}


    public static String getValue(String key) {


        String systemPropertyValue= System.getProperty(key);
        String configPropertyValue = properties.getProperty(key);

        if(systemPropertyValue != null){

            return systemPropertyValue;
        }


        if (configPropertyValue == null) {
            throw new RuntimeException(
                    "Config key '" + key + "' is missing from config.properties"
            );
        }

        return configPropertyValue;
    }
}