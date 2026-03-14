package com.example;

import org.apache.commons.lang3.StringUtils;

public class App {

    public static String padLeft(String input, int size) {
        return StringUtils.leftPad(input, size, '*');
    }

    public static String getServletApiInfo() {
        return "Servlet API version: " + javax.servlet.http.HttpServletRequest.class.getName();
    }

    public static void main(String[] args) {
        System.out.println(padLeft("hello", 10));
        System.out.println(getServletApiInfo());
    }
}
