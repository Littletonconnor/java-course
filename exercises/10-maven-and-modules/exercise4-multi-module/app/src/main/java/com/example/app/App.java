package com.example.app;

import com.example.core.StringProcessor;

/**
 * The app module uses classes from the core module.
 * This demonstrates inter-module dependencies.
 */
public class App {

    public static void main(String[] args) {
        StringProcessor processor = new StringProcessor();

        String input = "Hello Multi-Module Maven!";
        System.out.println("Original: " + input);
        System.out.println("Reversed & uppercase: " + processor.reverseAndUpperCase(input));
        System.out.println("Abbreviated: " + processor.abbreviate(input, 15));
        System.out.println("Count of 'l': " + processor.countOccurrences(input, 'l'));
    }
}
