import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Exercise 05 - ANSWER: Sorting with Comparable and Comparator
 *
 * Demonstrates both sorting mechanisms:
 * - Comparable: defines ONE natural ordering inside the class itself
 * - Comparator: defines alternative orderings as separate objects
 *
 * Product implements Comparable to sort by price ascending (natural ordering).
 * We then create Comparators for name, rating, and price-descending.
 */
public class Exercise05 {

    static class Product implements Comparable<Product> {
        private String name;
        private double price;
        private int rating;

        public Product(String name, double price, int rating) {
            this.name = name;
            this.price = price;
            this.rating = rating;
        }

        public String getName() { return name; }
        public double getPrice() { return price; }
        public int getRating() { return rating; }

        /**
         * Natural ordering: by price ascending.
         * compareTo must return:
         *   negative if this < other
         *   0 if this == other
         *   positive if this > other
         */
        @Override
        public int compareTo(Product other) {
            return Double.compare(this.price, other.price);
        }

        @Override
        public String toString() {
            return String.format("%-12s $%7.2f  (%d stars)", name, price, rating);
        }
    }

    /** Helper method to print a list of products with a header */
    public static void printProducts(String header, List<Product> products) {
        System.out.println("=== " + header + " ===");
        for (Product p : products) {
            System.out.println("  " + p);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Create a list of products
        List<Product> products = new ArrayList<>();
        products.add(new Product("Laptop", 999.99, 4));
        products.add(new Product("Phone", 699.99, 5));
        products.add(new Product("Tablet", 499.99, 3));
        products.add(new Product("Watch", 299.99, 4));
        products.add(new Product("Headphones", 149.99, 5));

        // Print original order
        printProducts("Original Order", products);

        // Sort by natural ordering (Comparable -- price ascending)
        Collections.sort(products);
        printProducts("Sorted by Price Ascending (Comparable)", products);

        // Sort by name alphabetically using a Comparator
        Comparator<Product> byName = new Comparator<Product>() {
            @Override
            public int compare(Product a, Product b) {
                return a.getName().compareTo(b.getName());
            }
        };
        Collections.sort(products, byName);
        printProducts("Sorted by Name (Comparator)", products);

        // Sort by rating descending using a lambda Comparator
        // We negate the comparison or swap a and b to reverse the order
        Collections.sort(products, (a, b) -> Integer.compare(b.getRating(), a.getRating()));
        printProducts("Sorted by Rating Descending (Lambda Comparator)", products);

        // Sort by price descending using Comparator.comparing with reversed()
        products.sort(Comparator.comparing(Product::getPrice).reversed());
        printProducts("Sorted by Price Descending (Method Reference)", products);
    }
}
