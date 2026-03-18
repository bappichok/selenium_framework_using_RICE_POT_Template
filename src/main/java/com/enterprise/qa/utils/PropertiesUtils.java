package com.enterprise.qa.utils;

import java.io.InputStream;
import java.util.Properties;

public class PropertiesUtils {
    private static Properties prop;

    public static Properties getProperties() {
        if (prop == null) {
            prop = new Properties();
            try {
                // 1. Load base config from Classpath
                loadConfig("config.properties", prop);
                
                // 2. Load env-specific config overlay (e.g., config-qa.properties)
                String env = System.getProperty("env", prop.getProperty("env", "qa")).toLowerCase();
                String envFile = "config-" + env + ".properties";
                loadConfig(envFile, prop);
                
                // 3. Override properties with dynamic runtime JVM System properties (-D values)
                prop.putAll(System.getProperties());
                
            } catch (Exception e) {
                e.printStackTrace();
                throw new RuntimeException("Could not load config files: " + e.getMessage());
            }
        }
        return prop;
    }

    private static void loadConfig(String fileName, Properties properties) {
        try (InputStream input = PropertiesUtils.class.getClassLoader().getResourceAsStream(fileName)) {
            if (input != null) {
                properties.load(input);
            } else {
                System.out.println("Warning: unable to find classpath resource " + fileName);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
