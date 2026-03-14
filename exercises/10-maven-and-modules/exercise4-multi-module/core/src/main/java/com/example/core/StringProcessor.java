package com.example.core;

import org.apache.commons.lang3.StringUtils;

/**
 * A utility class in the core module that other modules can use.
 * This demonstrates how shared code lives in a "core" module.
 */
public class StringProcessor {

    /**
     * Reverses and uppercases a string.
     */
    public String reverseAndUpperCase(String input) {
        if (input == null) {
            return null;
        }
        String reversed = StringUtils.reverse(input);
        return reversed.toUpperCase();
    }

    /**
     * Abbreviates a string to the given max width, adding "..." if truncated.
     */
    public String abbreviate(String input, int maxWidth) {
        return StringUtils.abbreviate(input, maxWidth);
    }

    /**
     * Counts how many times a character appears in a string.
     */
    public int countOccurrences(String input, char target) {
        if (input == null) {
            return 0;
        }
        return StringUtils.countMatches(input, target);
    }
}
