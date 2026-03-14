package com.example;

import org.apache.commons.lang3.StringUtils;

public class App {

    public static String reverseString(String input) {
        return StringUtils.reverse(input);
    }

    public static boolean isBlank(String input) {
        return StringUtils.isBlank(input);
    }

    public static String capitalize(String input) {
        return StringUtils.capitalize(input);
    }

    public static void main(String[] args) {
        System.out.println("Reversed: " + reverseString("Hello Maven"));
        System.out.println("Is blank: " + isBlank("   "));
        System.out.println("Capitalized: " + capitalize("hello world"));
    }
}
