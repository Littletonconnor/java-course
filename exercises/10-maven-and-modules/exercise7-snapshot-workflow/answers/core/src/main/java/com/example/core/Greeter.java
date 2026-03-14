package com.example.core;

/**
 * Modified version of Greeter for the SNAPSHOT exercise.
 * The greeting message has been changed to demonstrate that
 * consumers need 'mvn install' or a reactor build to see changes.
 */
public class Greeter {

    private final String name;

    public Greeter(String name) {
        this.name = name;
    }

    public String greet() {
        // Changed message -- consumers won't see this until you run 'mvn install'
        // or build from the parent directory (reactor build)
        return "Hey there, " + name + "! This is the UPDATED greeting from SNAPSHOT.";
    }

    public String getVersion() {
        return "1.0.0-SNAPSHOT";
    }
}
