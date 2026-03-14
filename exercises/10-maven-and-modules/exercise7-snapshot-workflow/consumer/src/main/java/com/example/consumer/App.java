package com.example.consumer;

import com.example.core.Greeter;

/**
 * The consumer module depends on the core module.
 * This class uses the Greeter from core.
 *
 * When you modify Greeter.greet() in the core module, this class
 * will only see the change if:
 * - You run 'mvn install' on core first (updates ~/.m2/repository), OR
 * - You build from the parent directory (reactor handles it)
 */
public class App {

    public static void main(String[] args) {
        Greeter greeter = new Greeter("Developer");
        System.out.println(greeter.greet());
        System.out.println("Core version: " + greeter.getVersion());
    }
}
