package com.example;

import java.math.BigDecimal;
import java.sql.*;
import java.time.Instant;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * Exercise 6: Full Stack -- Mini Order Processing System
 *
 * Combine ALL patterns from this lesson into a working mini application:
 * - Service layer (OrderService with business logic)
 * - Repository pattern (OrderRepository backed by H2)
 * - Result type (no exceptions for expected failures)
 * - Event system (publish OrderPlaced, OrderCancelled events)
 * - Configuration (read settings from properties)
 * - Circuit breaker (wrap payment service calls)
 *
 * TODO:
 * 1. Implement the Result type (copy from Exercise 2 or implement fresh)
 * 2. Implement the EventBus (copy from Exercise 5 or implement fresh)
 * 3. Implement the CircuitBreaker (copy from Exercise 4 or implement fresh)
 * 4. Implement OrderRepository using JDBC
 * 5. Implement OrderService that orchestrates everything:
 *    - Validate the order
 *    - Process payment (through circuit breaker)
 *    - Save the order
 *    - Publish events
 *    - Return Result<Order>
 * 6. Wire everything together in main() and demonstrate the full flow
 */
public class Exercise06 {

    // ========== Result Type ==========
    // TODO: Implement or copy from Exercise 2
    sealed interface Result<T> {
        record Success<T>(T value) implements Result<T> {}
        record Failure<T>(String error) implements Result<T> {}

        static <T> Result<T> success(T value) { return new Success<>(value); }
        static <T> Result<T> failure(String error) { return new Failure<>(error); }
        default boolean isSuccess() { return this instanceof Success; }
    }

    // ========== Event System ==========
    // TODO: Implement or copy from Exercise 5
    static class EventBus {
        private final Map<Class<?>, List<Consumer<?>>> listeners = new ConcurrentHashMap<>();

        public <T> void subscribe(Class<T> eventType, Consumer<T> listener) {
            // TODO
        }

        @SuppressWarnings("unchecked")
        public <T> void publish(T event) {
            // TODO
        }
    }

    // ========== Circuit Breaker ==========
    // TODO: Implement or copy from Exercise 4
    static class CircuitBreaker {
        // TODO: Implement state machine
        public <T> T execute(Supplier<T> action, Supplier<T> fallback) {
            return fallback.get(); // Placeholder
        }
    }

    // ========== Configuration ==========
    static class AppConfig {
        private final Properties props;
        AppConfig(Properties props) { this.props = props; }
        String getString(String key, String def) { return props.getProperty(key, def); }
        int getInt(String key, int def) {
            String val = props.getProperty(key);
            return val != null ? Integer.parseInt(val) : def;
        }
        BigDecimal getMaxOrderAmount() {
            return new BigDecimal(getString("order.maxAmount", "10000.00"));
        }
        BigDecimal getMinOrderAmount() {
            return new BigDecimal(getString("order.minAmount", "0.01"));
        }
    }

    // ========== Domain Objects ==========
    record OrderItem(String productName, int quantity, BigDecimal unitPrice) {
        BigDecimal total() { return unitPrice.multiply(BigDecimal.valueOf(quantity)); }
    }

    record Order(long id, String customerId, List<OrderItem> items,
                 BigDecimal total, String status, Instant createdAt) {}

    // ========== Events ==========
    record OrderPlacedEvent(Order order, Instant timestamp) {}
    record OrderFailedEvent(String customerId, String reason, Instant timestamp) {}

    // ========== Repository ==========
    // TODO: Implement JdbcOrderRepository
    interface OrderRepository {
        void save(Order order);
        Optional<Order> findById(long id);
        List<Order> findByCustomerId(String customerId);
    }

    // TODO: Implement this class using JDBC
    static class JdbcOrderRepository implements OrderRepository {
        private final Connection connection;

        JdbcOrderRepository(Connection connection) {
            this.connection = connection;
        }

        @Override
        public void save(Order order) {
            // TODO: INSERT INTO orders ...
        }

        @Override
        public Optional<Order> findById(long id) {
            // TODO: SELECT * FROM orders WHERE id = ?
            return Optional.empty();
        }

        @Override
        public List<Order> findByCustomerId(String customerId) {
            // TODO: SELECT * FROM orders WHERE customer_id = ?
            return List.of();
        }
    }

    // ========== Payment Service (external dependency) ==========
    interface PaymentService {
        boolean charge(String customerId, BigDecimal amount);
    }

    // ========== Order Service ==========
    // TODO: Implement OrderService
    static class OrderService {
        private final OrderRepository orderRepository;
        private final PaymentService paymentService;
        private final EventBus eventBus;
        private final CircuitBreaker paymentCircuitBreaker;
        private final AppConfig config;
        private long nextId = 1;

        OrderService(OrderRepository orderRepository, PaymentService paymentService,
                     EventBus eventBus, CircuitBreaker paymentCircuitBreaker, AppConfig config) {
            this.orderRepository = orderRepository;
            this.paymentService = paymentService;
            this.eventBus = eventBus;
            this.paymentCircuitBreaker = paymentCircuitBreaker;
            this.config = config;
        }

        /**
         * Place an order.
         *
         * Steps:
         * 1. Validate: customerId not blank, items not empty
         * 2. Calculate total
         * 3. Validate: total within min/max from config
         * 4. Process payment through circuit breaker
         * 5. Save order to repository
         * 6. Publish OrderPlacedEvent
         * 7. Return Result.success(order)
         *
         * On validation failure: return Result.failure(reason)
         * On payment failure: publish OrderFailedEvent, return Result.failure(reason)
         */
        public Result<Order> placeOrder(String customerId, List<OrderItem> items) {
            // TODO: Implement the full order flow
            return Result.failure("Not implemented yet");
        }
    }

    public static void main(String[] args) throws SQLException {
        // Configuration
        Properties props = new Properties();
        props.setProperty("order.maxAmount", "5000.00");
        props.setProperty("order.minAmount", "1.00");
        AppConfig config = new AppConfig(props);

        // Database setup
        Connection conn = DriverManager.getConnection("jdbc:h2:mem:exercise06", "sa", "");
        try (Statement stmt = conn.createStatement()) {
            stmt.execute("CREATE TABLE orders (" +
                    "id BIGINT PRIMARY KEY, " +
                    "customer_id VARCHAR(100) NOT NULL, " +
                    "total DECIMAL(10,2) NOT NULL, " +
                    "status VARCHAR(50) NOT NULL, " +
                    "created_at TIMESTAMP NOT NULL)");
        }

        // Components
        OrderRepository orderRepo = new JdbcOrderRepository(conn);
        EventBus eventBus = new EventBus();
        CircuitBreaker breaker = new CircuitBreaker();

        // Payment service (simulated)
        PaymentService paymentService = (customerId, amount) -> {
            System.out.println("  [Payment] Charging " + customerId + " $" + amount);
            return true; // Always succeeds for this demo
        };

        // Event listeners
        eventBus.subscribe(OrderPlacedEvent.class, event ->
                System.out.println("  [Email] Order confirmation sent for order #" + event.order().id()));
        eventBus.subscribe(OrderPlacedEvent.class, event ->
                System.out.println("  [Audit] Order placed: " + event.order()));
        eventBus.subscribe(OrderFailedEvent.class, event ->
                System.out.println("  [Audit] Order failed for " + event.customerId() + ": " + event.reason()));

        // Service
        OrderService orderService = new OrderService(orderRepo, paymentService, eventBus, breaker, config);

        // Test: successful order
        System.out.println("=== Placing valid order ===");
        Result<Order> result1 = orderService.placeOrder("CUST-001", List.of(
                new OrderItem("Widget", 2, new BigDecimal("25.00")),
                new OrderItem("Gadget", 1, new BigDecimal("49.99"))
        ));
        System.out.println("Result: " + result1);

        // Test: order with no items
        System.out.println("\n=== Placing order with no items ===");
        Result<Order> result2 = orderService.placeOrder("CUST-001", List.of());
        System.out.println("Result: " + result2);

        // Test: order exceeding max amount
        System.out.println("\n=== Placing order exceeding max ===");
        Result<Order> result3 = orderService.placeOrder("CUST-002", List.of(
                new OrderItem("Expensive Item", 100, new BigDecimal("100.00"))
        ));
        System.out.println("Result: " + result3);

        conn.close();
    }
}
