package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.commons.lang3.StringUtils;

public class AppTest {

    @Test
    void padLeft_padsWithAsterisks() {
        assertEquals("*****hello", App.padLeft("hello", 10));
    }

    @Test
    void padLeft_noChangeWhenAlreadyLongEnough() {
        assertEquals("hello world", App.padLeft("hello world", 5));
    }

    @Test
    void commonsLangAvailableInTests() {
        assertTrue(StringUtils.isNotBlank("test"));
    }
}
