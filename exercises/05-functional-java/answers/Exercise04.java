import java.util.*;
import java.util.stream.Collectors;

/**
 * Exercise 04 - Stream Reduction (ANSWER)
 */
public class Exercise04 {

    static class Order {
        private final String orderId;
        private final String customer;
        private final double amount;
        private final String status;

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

    public static double totalAmount(List<Order> orders) {
        return orders.stream()
            .mapToDouble(Order::getAmount)
            .sum();
    }

    public static double averageAmount(List<Order> orders) {
        return orders.stream()
            .mapToDouble(Order::getAmount)
            .average()
            .orElse(0.0);
    }

    public static Optional<Double> maxAmount(List<Order> orders) {
        return orders.stream()
            .map(Order::getAmount)
            .reduce(Double::max);
    }

    public static Optional<Double> minAmount(List<Order> orders) {
        return orders.stream()
            .map(Order::getAmount)
            .reduce(Double::min);
    }

    public static double totalCompletedAmount(List<Order> orders) {
        return orders.stream()
            .filter(o -> "completed".equals(o.getStatus()))
            .mapToDouble(Order::getAmount)
            .sum();
    }

    public static Optional<Order> largestOrder(List<Order> orders) {
        return orders.stream()
            .max(Comparator.comparingDouble(Order::getAmount));
    }

    public static Map<String, Double> totalPerCustomer(List<Order> orders) {
        return orders.stream()
            .collect(Collectors.groupingBy(
                Order::getCustomer,
                Collectors.summingDouble(Order::getAmount)
            ));
    }

    public static String chainOrderIds(List<Order> orders) {
        return orders.stream()
            .map(Order::getOrderId)
            .reduce((a, b) -> a + " -> " + b)
            .orElse("");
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
        totalPerCustomer(orders).forEach((customer, total) ->
            System.out.println("  " + customer + ": $" + String.format("%.2f", total)));

        System.out.println("\n=== Order Chain ===");
        System.out.println(chainOrderIds(orders));
    }
}
