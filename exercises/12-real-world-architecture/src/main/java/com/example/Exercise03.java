package com.example;

import java.io.*;
import java.util.*;

/**
 * Exercise 3: Configuration System
 *
 * Build a configuration system that reads from properties files with typed
 * accessors and support for default values.
 *
 * TODO:
 * 1. Implement AppConfig that loads from a Properties file
 * 2. Add typed getters: getString, getInt, getBoolean, getLong, getDouble
 * 3. Add versions with default values: getString(key, default)
 * 4. Add getRequired() that throws if the key is missing
 * 5. Add support for environment variable overrides (env vars take precedence)
 * 6. Bonus: Add getList() that splits a comma-separated value into a List<String>
 */
public class Exercise03 {

    static class ConfigException extends RuntimeException {
        ConfigException(String message) { super(message); }
    }

    // TODO: Implement AppConfig
    static class AppConfig {
        // TODO: Store properties loaded from file

        /**
         * Load configuration from a Properties object.
         * (We use Properties directly here instead of a file for testability.)
         */
        AppConfig(Properties properties) {
            // TODO: Store the properties
        }

        /**
         * Get a string value. Returns null if not found.
         */
        public String getString(String key) {
            // TODO
            return null;
        }

        /**
         * Get a string value with a default.
         */
        public String getString(String key, String defaultValue) {
            // TODO
            return defaultValue;
        }

        /**
         * Get a required string value. Throws ConfigException if not found.
         */
        public String getRequired(String key) {
            // TODO
            throw new ConfigException("Missing required config: " + key);
        }

        /**
         * Get an integer value. Throws ConfigException if not found or not a valid integer.
         */
        public int getInt(String key) {
            // TODO
            return 0;
        }

        /**
         * Get an integer value with a default.
         */
        public int getInt(String key, int defaultValue) {
            // TODO
            return defaultValue;
        }

        /**
         * Get a boolean value. Treats "true" (case-insensitive) as true, everything else as false.
         */
        public boolean getBoolean(String key) {
            // TODO
            return false;
        }

        /**
         * Get a boolean value with a default.
         */
        public boolean getBoolean(String key, boolean defaultValue) {
            // TODO
            return defaultValue;
        }

        /**
         * Get a comma-separated list of strings.
         * "a,b,c" -> ["a", "b", "c"]
         * Each value should be trimmed of whitespace.
         */
        public List<String> getList(String key) {
            // TODO
            return List.of();
        }

        /**
         * Check if a key exists in the configuration.
         */
        public boolean hasKey(String key) {
            // TODO
            return false;
        }
    }

    public static void main(String[] args) {
        // Create test properties
        Properties props = new Properties();
        props.setProperty("app.name", "MyApp");
        props.setProperty("app.port", "8080");
        props.setProperty("app.debug", "true");
        props.setProperty("app.maxRetries", "3");
        props.setProperty("app.features", "auth, logging, metrics");
        props.setProperty("db.url", "jdbc:h2:mem:testdb");
        props.setProperty("db.pool.size", "10");

        AppConfig config = new AppConfig(props);

        // Test string
        System.out.println("App name: " + config.getString("app.name"));
        System.out.println("Missing key: " + config.getString("missing.key"));
        System.out.println("With default: " + config.getString("missing.key", "default-value"));

        // Test int
        System.out.println("Port: " + config.getInt("app.port"));
        System.out.println("Pool size: " + config.getInt("db.pool.size"));

        // Test boolean
        System.out.println("Debug: " + config.getBoolean("app.debug"));
        System.out.println("Missing bool: " + config.getBoolean("missing", false));

        // Test list
        System.out.println("Features: " + config.getList("app.features"));

        // Test required
        try {
            config.getRequired("missing.key");
        } catch (ConfigException e) {
            System.out.println("Correctly caught: " + e.getMessage());
        }

        // Test hasKey
        System.out.println("Has app.name: " + config.hasKey("app.name"));
        System.out.println("Has missing: " + config.hasKey("missing"));
    }
}
