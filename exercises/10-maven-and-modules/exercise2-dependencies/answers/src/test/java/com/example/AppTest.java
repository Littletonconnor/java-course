package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @Test
    void reverseString_reversesInput() {
        assertEquals("olleH", App.reverseString("Hello"));
    }

    @Test
    void reverseString_handlesNull() {
        assertNull(App.reverseString(null));
    }

    @Test
    void isBlank_trueForWhitespace() {
        assertTrue(App.isBlank("   "));
    }

    @Test
    void isBlank_trueForNull() {
        assertTrue(App.isBlank(null));
    }

    @Test
    void isBlank_falseForContent() {
        assertFalse(App.isBlank("hello"));
    }

    @Test
    void capitalize_capitalizesFirstLetter() {
        assertEquals("Hello world", App.capitalize("hello world"));
    }
}
