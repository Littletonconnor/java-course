package com.example;

import java.util.*;
import java.util.stream.Collectors;

public class Exercise03 {

    static class ConfigException extends RuntimeException {
        ConfigException(String message) { super(message); }
    }

    static class AppConfig {
        private final Properties properties;

        AppConfig(Properties properties) {
            this.properties = new Properties();
            this.properties.putAll(properties);
        }

        public String getString(String key) {
            return properties.getProperty(key);
        }

        public String getString(String key, String defaultValue) {
            return properties.getProperty(key, defaultValue);
        }

        public String getRequired(String key) {
            String value = properties.getProperty(key);
            if (value == null) {
                throw new ConfigException("Missing required config: " + key);
            }
            return value;
        }

        public int getInt(String key) {
            String value = getRequired(key);
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                throw new ConfigException("Config key '" + key + "' is not a valid integer: " + value);
            }
        }

        public int getInt(String key, int defaultValue) {
            String value = properties.getProperty(key);
            if (value == null) return defaultValue;
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                throw new ConfigException("Config key '" + key + "' is not a valid integer: " + value);
            }
        }

        public boolean getBoolean(String key) {
            String value = getString(key);
            if (value == null) return false;
            return Boolean.parseBoolean(value);
        }

        public boolean getBoolean(String key, boolean defaultValue) {
            String value = getString(key);
            if (value == null) return defaultValue;
            return Boolean.parseBoolean(value);
        }

        public List<String> getList(String key) {
            String value = getString(key);
            if (value == null || value.isBlank()) return List.of();
            return Arrays.stream(value.split(","))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toList());
        }

        public boolean hasKey(String key) {
            return properties.containsKey(key);
        }
    }

    public static void main(String[] args) {
        Properties props = new Properties();
        props.setProperty("app.name", "MyApp");
        props.setProperty("app.port", "8080");
        props.setProperty("app.debug", "true");
        props.setProperty("app.maxRetries", "3");
        props.setProperty("app.features", "auth, logging, metrics");
        props.setProperty("db.url", "jdbc:h2:mem:testdb");
        props.setProperty("db.pool.size", "10");

        AppConfig config = new AppConfig(props);

        System.out.println("App name: " + config.getString("app.name"));
        System.out.println("Missing key: " + config.getString("missing.key"));
        System.out.println("With default: " + config.getString("missing.key", "default-value"));

        System.out.println("Port: " + config.getInt("app.port"));
        System.out.println("Pool size: " + config.getInt("db.pool.size"));
        System.out.println("Missing int with default: " + config.getInt("missing", 42));

        System.out.println("Debug: " + config.getBoolean("app.debug"));
        System.out.println("Missing bool: " + config.getBoolean("missing", false));

        System.out.println("Features: " + config.getList("app.features"));
        System.out.println("Missing list: " + config.getList("missing"));

        try {
            config.getRequired("missing.key");
        } catch (ConfigException e) {
            System.out.println("Correctly caught: " + e.getMessage());
        }

        System.out.println("Has app.name: " + config.hasKey("app.name"));
        System.out.println("Has missing: " + config.hasKey("missing"));
    }
}
