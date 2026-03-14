package com.example;

import org.apache.commons.lang3.StringUtils;
// This import works because commons-lang3 has compile scope

// TODO: Try uncommenting this line and running 'mvn compile'.
// It will FAIL because JUnit has test scope -- not available in main code.
// import org.junit.jupiter.api.Test;

/**
 * Exercise 3: Dependency Scopes.
 *
 * This class demonstrates compile-scoped and provided-scoped dependencies.
 */
public class App {

    /**
     * Uses compile-scoped commons-lang3.
     * This works because compile scope is available in main code.
     */
    public static String padLeft(String input, int size) {
        // TODO: Use StringUtils.leftPad(input, size, '*')
        return null;
    }

    /**
     * Uses provided-scoped servlet API.
     * This compiles fine, but the servlet JAR won't be in your packaged artifact.
     * In a real app, Tomcat/Jetty provides this class at runtime.
     */
    public static String getServletApiInfo() {
        // This compiles because javax.servlet-api has "provided" scope
        // It's on the compile classpath, just not packaged into the JAR
        return "Servlet API version: " + javax.servlet.http.HttpServletRequest.class.getName();
    }

    public static void main(String[] args) {
        System.out.println(padLeft("hello", 10));
        System.out.println(getServletApiInfo());
    }
}
