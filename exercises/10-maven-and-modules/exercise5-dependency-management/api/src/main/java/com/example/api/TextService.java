package com.example.api;

import com.example.core.TextFormatter;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableList;

import java.util.List;

/**
 * A service that uses both the core module and Guava.
 * Version of Guava comes from the parent POM's dependencyManagement.
 */
public class TextService {

    private final TextFormatter formatter = new TextFormatter();

    /**
     * Creates a formatted banner from a list of lines.
     */
    public String createBanner(List<String> lines, int width) {
        ImmutableList.Builder<String> builder = ImmutableList.builder();
        builder.add(formatter.repeat("=", width));
        for (String line : lines) {
            builder.add(formatter.center(line, width));
        }
        builder.add(formatter.repeat("=", width));
        return Joiner.on("\n").join(builder.build());
    }

    /**
     * Checks if any of the given strings are palindromes.
     */
    public List<String> findPalindromes(List<String> candidates) {
        return candidates.stream()
                .filter(formatter::isPalindrome)
                .collect(ImmutableList.toImmutableList());
    }
}
