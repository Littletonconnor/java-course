package com.example;

// TODO: Import StringUtils from org.apache.commons.lang3

/**
 * Exercise 2: Using external dependencies.
 *
 * Use Apache Commons Lang's StringUtils to implement these methods.
 * You'll need to add the dependency to pom.xml first!
 */
public class App {

    /**
     * Reverses the given string using StringUtils.reverse().
     * Returns null if input is null.
     */
    public static String reverseString(String input) {
        // TODO: Use StringUtils.reverse(input)
        return null;
    }

    /**
     * Checks if a string is blank (null, empty, or only whitespace)
     * using StringUtils.isBlank().
     */
    public static boolean isBlank(String input) {
        // TODO: Use StringUtils.isBlank(input)
        return false;
    }

    /**
     * Capitalizes the first letter of each word using StringUtils.capitalize().
     */
    public static String capitalize(String input) {
        // TODO: Use StringUtils.capitalize(input)
        return null;
    }

    public static void main(String[] args) {
        System.out.println("Reversed: " + reverseString("Hello Maven"));
        System.out.println("Is blank: " + isBlank("   "));
        System.out.println("Capitalized: " + capitalize("hello world"));
    }
}
