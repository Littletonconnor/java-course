package com.example.core;

import org.apache.commons.lang3.StringUtils;

/**
 * Formats text using commons-lang3 utilities.
 * The version of commons-lang3 comes from the parent POM's dependencyManagement.
 */
public class TextFormatter {

    public String center(String text, int width) {
        return StringUtils.center(text, width, '-');
    }

    public String repeat(String text, int times) {
        return StringUtils.repeat(text, times);
    }

    public boolean isPalindrome(String text) {
        if (text == null) return false;
        String cleaned = text.toLowerCase().replaceAll("\\s+", "");
        return cleaned.equals(StringUtils.reverse(cleaned));
    }
}
