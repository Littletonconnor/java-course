import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Exercise 05: Sorting with Comparable and Comparator
 *
 * Sort a list of custom objects using both Comparable and Comparator.
 *
 * Requirements:
 * 1. Create a Product class with: name (String), price (double), rating (int 1-5)
 *
 * 2. Implement Comparable<Product> to sort by price (ascending) as the natural ordering
 *
 * 3. Create Comparators for:
 *    a. Sort by name alphabetically
 *    b. Sort by rating descending (highest first)
 *    c. Sort by price descending
 *
 * 4. In main(), create a list of products and demonstrate sorting with:
 *    - Collections.sort(list) -- uses natural ordering (Comparable)
 *    - Collections.sort(list, comparator) -- uses the Comparator
 */
public class Exercise05 {

    static class Product implements Comparable<Product> {
        // TODO: Fields: name, price, rating

        // TODO: Constructor

        // TODO: Getters

        // TODO: Implement compareTo() -- natural ordering by price ascending

        // TODO: toString()
    }

    public static void main(String[] args) {
        // TODO: Create a list of products:
        //   ("Laptop", 999.99, 4)
        //   ("Phone", 699.99, 5)
        //   ("Tablet", 499.99, 3)
        //   ("Watch", 299.99, 4)
        //   ("Headphones", 149.99, 5)

        // TODO: Print original list

        // TODO: Sort by natural ordering (price ascending) and print

        // TODO: Sort by name alphabetically and print

        // TODO: Sort by rating descending and print

        // TODO: Sort by price descending and print
    }
}
