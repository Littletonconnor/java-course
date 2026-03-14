import java.util.*;
import java.util.stream.Collectors;

/**
 * Exercise 04 - Stream Reduction
 *
 * Calculate total, average, min, and max of order amounts using streams.
 * Practice using reduce(), and summary statistics.
 *
 * Learning objectives:
 * - Stream reduce() with identity and accumulator
 * - IntStream/DoubleStream summary statistics
 * - mapToDouble() and mapToInt() for primitive streams
 * - Collectors.summarizingDouble()
 */
public class Exercise04 {

    static class Order {
        private final String orderId;
        private final String customer;
        private final double amount;
        private final String status; // "completed", "pending", "cancelled"

        public Order(String orderId, String customer, double amount, String status) {
            this.orderId = orderId;
            this.customer = customer;
            this.amount = amount;
            this.status = status;
        }

        public String getOrderId() { return orderId; }
        public String getCustomer() { return customer; }
        public double getAmount() { return amount; }
        public String getStatus() { return status; }

        @Override
        public String toString() {
            return String.format("Order{id='%s', customer='%s', amount=$%.2f, status='%s'}",
                orderId, customer, amount, status);
        }
    }

    /**
     * Calculate the total amount of all orders using reduce().
     */
    public static double totalAmount(List<Order> orders) {
        // TODO: Use stream().map().reduce() or stream().mapToDouble().sum()
        return 0.0;
    }

    /**
     * Calculate the average order amount.
     * Return 0.0 if the list is empty.
     */
    public static double averageAmount(List<Order> orders) {
        // TODO: Use stream().mapToDouble().average()
        // Note: average() returns OptionalDouble -- use orElse(0.0)
        return 0.0;
    }

    /**
     * Find the maximum order amount.
     * Return Optional.empty() if the list is empty.
     */
    public static Optional<Double> maxAmount(List<Order> orders) {
        // TODO: Use stream().map().reduce(Double::max) or
        //       stream().mapToDouble().max()
        return Optional.empty();
    }

    /**
     * Find the minimum order amount.
     * Return Optional.empty() if the list is empty.
     */
    public static Optional<Double> minAmount(List<Order> orders) {
        // TODO: Use streams to find the minimum amount
        return Optional.empty();
    }

    /**
     * Calculate the total amount of only completed orders.
     */
    public static double totalCompletedAmount(List<Order> orders) {
        // TODO: Filter by status "completed", then sum the amounts
        return 0.0;
    }

    /**
     * Find the order with the highest amount.
     * Return Optional.empty() if the list is empty.
     */
    public static Optional<Order> largestOrder(List<Order> orders) {
        // TODO: Use stream().max() with Comparator.comparingDouble()
        return Optional.empty();
    }

    /**
     * Calculate total amount per customer.
     * Return a Map<String, Double> where key is customer name and value is total.
     */
    public static Map<String, Double> totalPerCustomer(List<Order> orders) {
        // TODO: Use Collectors.groupingBy() with Collectors.summingDouble()
        return null;
    }

    /**
     * Using reduce(), concatenate all order IDs into a single string
     * separated by " -> ". For example: "ORD-001 -> ORD-002 -> ORD-003"
     *
     * Use reduce() rather than Collectors.joining() for practice.
     */
    public static String chainOrderIds(List<Order> orders) {
        // TODO: Use stream().map(Order::getOrderId).reduce() with a combiner
        // Hint: reduce((a, b) -> a + " -> " + b) returns Optional<String>
        return null;
    }

    public static void main(String[] args) {
        List<Order> orders = List.of(
            new Order("ORD-001", "Alice", 250.00, "completed"),
            new Order("ORD-002", "Bob", 125.50, "completed"),
            new Order("ORD-003", "Alice", 89.99, "pending"),
            new Order("ORD-004", "Charlie", 340.00, "completed"),
            new Order("ORD-005", "Bob", 55.25, "cancelled"),
            new Order("ORD-006", "Alice", 175.00, "completed"),
            new Order("ORD-007", "Charlie", 430.00, "pending"),
            new Order("ORD-008", "Diana", 99.99, "completed")
        );

        System.out.println("=== Orders ===");
        orders.forEach(o -> System.out.println("  " + o));

        System.out.println("\n=== Statistics ===");
        System.out.println("Total amount: $" + String.format("%.2f", totalAmount(orders)));
        System.out.println("Average amount: $" + String.format("%.2f", averageAmount(orders)));
        System.out.println("Max amount: " + maxAmount(orders).map(d -> "$" + String.format("%.2f", d)).orElse("N/A"));
        System.out.println("Min amount: " + minAmount(orders).map(d -> "$" + String.format("%.2f", d)).orElse("N/A"));
        System.out.println("Total completed: $" + String.format("%.2f", totalCompletedAmount(orders)));

        System.out.println("\n=== Largest Order ===");
        largestOrder(orders).ifPresentOrElse(
            o -> System.out.println("  " + o),
            () -> System.out.println("  No orders")
        );

        System.out.println("\n=== Total Per Customer ===");
        Map<String, Double> perCustomer = totalPerCustomer(orders);
        if (perCustomer != null) {
            perCustomer.forEach((customer, total) ->
                System.out.println("  " + customer + ": $" + String.format("%.2f", total)));
        } else {
            System.out.println("  Not yet implemented");
        }

        System.out.println("\n=== Order Chain ===");
        String chain = chainOrderIds(orders);
        System.out.println(chain != null ? chain : "Not yet implemented");
    }
}
