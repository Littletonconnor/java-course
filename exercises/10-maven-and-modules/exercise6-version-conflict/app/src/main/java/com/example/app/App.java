package com.example.app;

import com.example.old.OldProcessor;
import com.example.newer.NewProcessor;

import java.util.Map;

/**
 * This app depends on both library-old and library-new.
 * Both bring in different versions of commons-text (and transitively commons-lang3).
 *
 * Run 'mvn dependency:tree' to see which versions Maven selected.
 * Then try the different resolution strategies in the POM.
 */
public class App {

    public static void main(String[] args) {
        OldProcessor oldProcessor = new OldProcessor();
        NewProcessor newProcessor = new NewProcessor();

        System.out.println("Old processor: " +
                oldProcessor.wrapWords("This is a long sentence that should be wrapped at a reasonable width", 30));

        System.out.println("New processor: " +
                newProcessor.interpolate("Hello ${name}, you are ${age} years old",
                        Map.of("name", "Alice", "age", "30")));
    }
}
