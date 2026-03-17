package com.EndToEnd.automationQA.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigUtil {
    private static Properties props = new Properties();

    static {
        try (FileInputStream fis = new FileInputStream("src/test/resources/config.properties")) {
            props.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    public static String get(String key) {
        return props.getProperty(key);
    }

    public static String getBaseUrl()     { return get("base.url"); }
    public static String getBrowser()     { return get("browser"); }
    public static int getTimeout()        { return Integer.parseInt(get("timeout")); }
    public static String getEnvironment() { return get("environment"); }
}
