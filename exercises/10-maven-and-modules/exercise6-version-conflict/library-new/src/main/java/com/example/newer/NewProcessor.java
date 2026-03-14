package com.example.newer;

import org.apache.commons.text.StringSubstitutor;

import java.util.Map;

/**
 * A library that uses a newer version of commons-text.
 */
public class NewProcessor {

    public String interpolate(String template, Map<String, String> values) {
        StringSubstitutor substitutor = new StringSubstitutor(values);
        return substitutor.replace(template);
    }
}
