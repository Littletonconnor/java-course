package com.example;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.text.StringSubstitutor;

import java.util.Map;

/**
 * Exercise 8: Dependency Analysis.
 *
 * This class deliberately has dependency issues:
 * 1. It uses StringUtils (from commons-lang3) -- properly declared
 * 2. It uses StringSubstitutor (from commons-text) -- properly declared
 * 3. Guava is declared in the POM but NEVER used here -- unused dependency
 * 4. Jackson is declared in the POM but NEVER used here -- unused dependency
 *
 * Run 'mvn dependency:analyze' to find these issues.
 * Then clean up the POM by removing unused dependencies.
 */
public class App {

    public static String processTemplate(String template, Map<String, String> values) {
        if (StringUtils.isBlank(template)) {
            return "";
        }
        StringSubstitutor substitutor = new StringSubstitutor(values);
        return substitutor.replace(template);
    }

    public static String cleanWhitespace(String input) {
        return StringUtils.normalizeSpace(input);
    }

    public static void main(String[] args) {
        String result = processTemplate(
                "Hello ${name}, welcome to ${place}!",
                Map.of("name", "Developer", "place", "Maven Analysis"));
        System.out.println(result);
        System.out.println(cleanWhitespace("  too   many    spaces  "));
    }
}
