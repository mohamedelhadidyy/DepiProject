package com.awesomeqa.config;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties props = new Properties();

    static {
        try {
            InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties");
            props.load(input);
        } catch (Exception e) {
            throw new RuntimeException("Could not load config.properties");
        }
    }

    // a -D value from the command line wins over the file
    public static String get(String key, String defaultValue) {
        return System.getProperty(key, props.getProperty(key, defaultValue)).trim();
    }

    public static String get(String key) {
        return get(key, "");
    }
}
