package com.example.old;

import org.apache.commons.text.WordUtils;

/**
 * A library that uses an older version of commons-text.
 */
public class OldProcessor {

    public String wrapWords(String input, int wrapLength) {
        return WordUtils.wrap(input, wrapLength);
    }
}
