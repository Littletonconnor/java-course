import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Exercise 02 - Predicate Composition (ANSWER)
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

    public static Predicate<Product> priceBelowPredicate(double maxPrice) {
        return product -> product.getPrice() < maxPrice;
    }

    public static Predicate<Product> priceInRangePredicate(double min, double max) {
        return ((Predicate<Product>) product -> product.getPrice() >= min)
            .and(product -> product.getPrice() <= max);
    }

    public static Predicate<Product> categoryPredicate(String category) {
        return product -> product.getCategory().equals(category);
    }

    public static Predicate<Product> inStockPredicate() {
        return Product::isInStock;
    }

    public static List<Product> findAffordableInStock(List<Product> products, double maxPrice) {
        Predicate<Product> affordableAndInStock = priceBelowPredicate(maxPrice)
            .and(inStockPredicate());

        return products.stream()
            .filter(affordableAndInStock)
            .collect(Collectors.toList());
    }

    public static List<Product> findElectronicsOrBooks(List<Product> products) {
        Predicate<Product> electronicsOrBooks = categoryPredicate("Electronics")
            .or(categoryPredicate("Books"));
        Predicate<Product> combined = electronicsOrBooks.and(inStockPredicate());

        return products.stream()
            .filter(combined)
            .collect(Collectors.toList());
    }

    public static List<Product> findNotInCategory(List<Product> products, String category) {
        return products.stream()
            .filter(categoryPredicate(category).negate())
            .collect(Collectors.toList());
    }

    @SafeVarargs
    public static List<Product> findMatching(List<Product> products,
                                             Predicate<Product>... predicates) {
        Predicate<Product> combined = p -> true;
        for (Predicate<Product> predicate : predicates) {
            combined = combined.and(predicate);
        }

        return products.stream()
            .filter(combined)
            .collect(Collectors.toList());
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
        findAffordableInStock(products, 50.0).forEach(p -> System.out.println("  " + p));

        System.out.println("\n=== Electronics or Books (In Stock) ===");
        findElectronicsOrBooks(products).forEach(p -> System.out.println("  " + p));

        System.out.println("\n=== Not in Electronics ===");
        findNotInCategory(products, "Electronics").forEach(p -> System.out.println("  " + p));

        System.out.println("\n=== Dynamic Filter: Electronics, In Stock, Under $200 ===");
        findMatching(products,
            categoryPredicate("Electronics"),
            inStockPredicate(),
            priceBelowPredicate(200.0)
        ).forEach(p -> System.out.println("  " + p));
    }
}
