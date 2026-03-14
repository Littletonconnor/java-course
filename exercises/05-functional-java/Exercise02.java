import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Exercise 02 - Predicate Composition
 *
 * Chain predicates to filter a list of products by price, category,
 * and availability. Practice composing predicates with and(), or(), negate().
 *
 * Learning objectives:
 * - Creating predicates from lambdas
 * - Composing predicates with and(), or(), negate()
 * - Using predicates with stream filter()
 */
public class Exercise02 {

    static class Product {
        private final String name;
        private final String category;
        private final double price;
        private final boolean inStock;

        public Product(String name, String category, double price, boolean inStock) {
            this.name = name;
            this.category = category;
            this.price = price;
            this.inStock = inStock;
        }

        public String getName() { return name; }
        public String getCategory() { return category; }
        public double getPrice() { return price; }
        public boolean isInStock() { return inStock; }

        @Override
        public String toString() {
            return String.format("%s (%s, $%.2f, %s)",
                name, category, price, inStock ? "in stock" : "out of stock");
        }
    }

    /**
     * Create a predicate that checks if a product's price is below the given max.
     */
    public static Predicate<Product> priceBelowPredicate(double maxPrice) {
        // TODO: Return a predicate that tests if product.getPrice() < maxPrice
        return null;
    }

    /**
     * Create a predicate that checks if a product's price is in a range (inclusive).
     */
    public static Predicate<Product> priceInRangePredicate(double min, double max) {
        // TODO: Return a predicate using and() to combine two price checks
        return null;
    }

    /**
     * Create a predicate that checks if a product is in the given category.
     */
    public static Predicate<Product> categoryPredicate(String category) {
        // TODO: Return a predicate that tests if product.getCategory().equals(category)
        return null;
    }

    /**
     * Create a predicate that checks if a product is in stock.
     */
    public static Predicate<Product> inStockPredicate() {
        // TODO: Return a predicate that tests product.isInStock()
        return null;
    }

    /**
     * Filter products that are affordable AND in stock.
     * Use predicate composition with and().
     */
    public static List<Product> findAffordableInStock(List<Product> products, double maxPrice) {
        // TODO: Compose priceBelowPredicate and inStockPredicate using and()
        // Then use stream().filter() to apply the composed predicate
        return null;
    }

    /**
     * Filter products that are either in "Electronics" OR "Books" category,
     * AND are in stock.
     */
    public static List<Product> findElectronicsOrBooks(List<Product> products) {
        // TODO: Compose predicates:
        // (category == "Electronics" OR category == "Books") AND inStock
        // Hint: use or() to combine category predicates, then and() with inStock
        return null;
    }

    /**
     * Filter products that are NOT in the given category.
     * Use negate() on a predicate.
     */
    public static List<Product> findNotInCategory(List<Product> products, String category) {
        // TODO: Use categoryPredicate(category).negate()
        return null;
    }

    /**
     * Apply a dynamic list of predicates (AND them all together).
     * This is useful when building filters from user input.
     */
    @SafeVarargs
    public static List<Product> findMatching(List<Product> products,
                                             Predicate<Product>... predicates) {
        // TODO: Combine all predicates using and(), starting with a predicate
        // that always returns true: p -> true
        // Then filter the product list with the combined predicate
        return null;
    }

    public static void main(String[] args) {
        List<Product> products = List.of(
            new Product("Laptop", "Electronics", 999.99, true),
            new Product("Mouse", "Electronics", 29.99, true),
            new Product("Keyboard", "Electronics", 79.99, false),
            new Product("Java in Action", "Books", 45.00, true),
            new Product("Clean Code", "Books", 35.00, true),
            new Product("Desk Lamp", "Home", 24.99, true),
            new Product("Coffee Maker", "Home", 89.99, false),
            new Product("Headphones", "Electronics", 199.99, true),
            new Product("Design Patterns", "Books", 50.00, false),
            new Product("Monitor", "Electronics", 349.99, true)
        );

        System.out.println("=== All Products ===");
        products.forEach(System.out::println);

        System.out.println("\n=== Affordable & In Stock (under $50) ===");
        List<Product> affordable = findAffordableInStock(products, 50.0);
        if (affordable != null) affordable.forEach(p -> System.out.println("  " + p));
        else System.out.println("  Not yet implemented");

        System.out.println("\n=== Electronics or Books (In Stock) ===");
        List<Product> elecOrBooks = findElectronicsOrBooks(products);
        if (elecOrBooks != null) elecOrBooks.forEach(p -> System.out.println("  " + p));
        else System.out.println("  Not yet implemented");

        System.out.println("\n=== Not in Electronics ===");
        List<Product> notElec = findNotInCategory(products, "Electronics");
        if (notElec != null) notElec.forEach(p -> System.out.println("  " + p));
        else System.out.println("  Not yet implemented");

        System.out.println("\n=== Dynamic Filter: Electronics, In Stock, Under $200 ===");
        List<Product> dynamic = findMatching(products,
            categoryPredicate("Electronics"),
            inStockPredicate(),
            priceBelowPredicate(200.0)
        );
        if (dynamic != null) dynamic.forEach(p -> System.out.println("  " + p));
        else System.out.println("  Not yet implemented");
    }
}
