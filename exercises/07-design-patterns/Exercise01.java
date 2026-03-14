/**
 * Exercise 01 - Builder Pattern: Pizza Builder
 *
 * Build a Pizza class using the Builder pattern with a fluent API.
 *
 * Requirements:
 * - Pizza should have: size (required), crust, sauce, cheese, and a list of toppings
 * - Pizza should be immutable once built
 * - Builder should support method chaining (fluent API)
 * - Builder should validate that size is provided
 * - Provide a meaningful toString() for displaying the pizza order
 *
 * Example usage:
 *   Pizza pizza = new Pizza.Builder("Large")
 *       .crust("Thin")
 *       .sauce("Marinara")
 *       .cheese("Mozzarella")
 *       .addTopping("Mushrooms")
 *       .addTopping("Olives")
 *       .addTopping("Peppers")
 *       .build();
 *   System.out.println(pizza);
 */

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class Exercise01 {

    // TODO: Create the Pizza class with the following:
    //   - Private final fields: size, crust, sauce, cheese, toppings (List<String>)
    //   - Private constructor that takes a Builder
    //   - Getter methods for all fields
    //   - toString() method that describes the pizza
    //   - A static nested Builder class with:
    //       - Constructor that takes required field: size
    //       - Methods: crust(), sauce(), cheese(), addTopping() - each returning Builder
    //       - A build() method that returns an immutable Pizza
    //       - Validation: size must not be null or empty

    public static void main(String[] args) {
        // TODO: Uncomment and test after implementing

        // Pizza pizza1 = new Pizza.Builder("Large")
        //     .crust("Thin")
        //     .sauce("Marinara")
        //     .cheese("Mozzarella")
        //     .addTopping("Mushrooms")
        //     .addTopping("Olives")
        //     .addTopping("Peppers")
        //     .build();
        // System.out.println("Order 1: " + pizza1);

        // Pizza pizza2 = new Pizza.Builder("Medium")
        //     .crust("Stuffed")
        //     .sauce("BBQ")
        //     .cheese("Cheddar")
        //     .addTopping("Chicken")
        //     .addTopping("Bacon")
        //     .build();
        // System.out.println("Order 2: " + pizza2);

        // // Minimal pizza - only required fields
        // Pizza pizza3 = new Pizza.Builder("Small").build();
        // System.out.println("Order 3: " + pizza3);

        // // Should throw IllegalArgumentException
        // try {
        //     Pizza bad = new Pizza.Builder(null).build();
        // } catch (IllegalArgumentException e) {
        //     System.out.println("Caught expected error: " + e.getMessage());
        // }
    }
}
