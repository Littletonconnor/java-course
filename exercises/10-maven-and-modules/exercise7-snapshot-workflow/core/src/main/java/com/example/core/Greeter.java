package com.example.core;

/**
 * A simple class in the core module.
 *
 * For Part 2 of the exercise, modify the greeting message in greet()
 * and observe how the consumer module picks it up (or doesn't).
 */
public class Greeter {

    private final String name;

    public Greeter(String name) {
        this.name = name;
    }

    /**
     * Returns a greeting. Modify this message for the SNAPSHOT workflow exercise.
     */
    public String greet() {
        return "Hello, " + name + "! Welcome to the SNAPSHOT exercise.";
    }

    /**
     * Returns the version of this greeting library.
     */
    public String getVersion() {
        return "1.0.0-SNAPSHOT";
    }
}
