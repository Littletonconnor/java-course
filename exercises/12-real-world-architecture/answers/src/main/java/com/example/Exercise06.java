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

public class Exercise06 {

    // ========== Result Type ==========
    sealed interface Result<T> {
        record Success<T>(T value) implements Result<T> {}
        record Failure<T>(String error) implements Result<T> {}

        static <T> Result<T> success(T value) { return new Success<>(value); }
        static <T> Result<T> failure(String error) { return new Failure<>(error); }
        default boolean isSuccess() { return this instanceof Success; }
    }

    // ========== Event System ==========
    static class EventBus {
        private final Map<Class<?>, List<Consumer<?>>> listeners = new ConcurrentHashMap<>();

        public <T> void subscribe(Class<T> eventType, Consumer<T> listener) {
            listeners.computeIfAbsent(eventType, k -> new CopyOnWriteArrayList<>()).add(listener);
        }

        @SuppressWarnings("unchecked")
        public <T> void publish(T event) {
            List<Consumer<?>> eventListeners = listeners.get(event.getClass());
            if (eventListeners != null) {
                for (Consumer<?> listener : eventListeners) {
                    ((Consumer<T>) listener).accept(event);
                }
            }
        }
    }

    // ========== Circuit Breaker ==========
    static class CircuitBreaker {
        private enum State { CLOSED, OPEN, HALF_OPEN }
        private State state = State.CLOSED;
        private int failureCount = 0;
        private final int failureThreshold;
        private long lastFailureTime = 0;
        private final long resetTimeoutMs;

        CircuitBreaker(int failureThreshold, long resetTimeoutMs) {
            this.failureThreshold = failureThreshold;
            this.resetTimeoutMs = resetTimeoutMs;
        }

        public <T> T execute(Supplier<T> action, Supplier<T> fallback) {
            if (state == State.OPEN) {
                if (System.currentTimeMillis() - lastFailureTime >= resetTimeoutMs) {
                    state = State.HALF_OPEN;
                } else {
                    return fallback.get();
                }
            }
            try {
                T result = action.get();
                failureCount = 0;
                state = State.CLOSED;
                return result;
            } catch (Exception e) {
                failureCount++;
                lastFailureTime = System.currentTimeMillis();
                if (state == State.HALF_OPEN || failureCount >= failureThreshold) {
                    state = State.OPEN;
                }
                return fallback.get();
            }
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
    interface OrderRepository {
        void save(Order order);
        Optional<Order> findById(long id);
        List<Order> findByCustomerId(String customerId);
    }

    static class JdbcOrderRepository implements OrderRepository {
        private final Connection connection;

        JdbcOrderRepository(Connection connection) {
            this.connection = connection;
        }

        @Override
        public void save(Order order) {
            try (PreparedStatement ps = connection.prepareStatement(
                    "INSERT INTO orders (id, customer_id, total, status, created_at) VALUES (?, ?, ?, ?, ?)")) {
                ps.setLong(1, order.id());
                ps.setString(2, order.customerId());
                ps.setBigDecimal(3, order.total());
                ps.setString(4, order.status());
                ps.setTimestamp(5, Timestamp.from(order.createdAt()));
                ps.executeUpdate();
            } catch (SQLException e) {
                throw new RuntimeException("Failed to save order: " + order.id(), e);
            }
        }

        @Override
        public Optional<Order> findById(long id) {
            try (PreparedStatement ps = connection.prepareStatement(
                    "SELECT * FROM orders WHERE id = ?")) {
                ps.setLong(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return Optional.of(new Order(
                                rs.getLong("id"),
                                rs.getString("customer_id"),
                                List.of(), // Items not stored in this simple schema
                                rs.getBigDecimal("total"),
                                rs.getString("status"),
                                rs.getTimestamp("created_at").toInstant()
                        ));
                    }
                    return Optional.empty();
                }
            } catch (SQLException e) {
                throw new RuntimeException("Failed to find order: " + id, e);
            }
        }

        @Override
        public List<Order> findByCustomerId(String customerId) {
            try (PreparedStatement ps = connection.prepareStatement(
                    "SELECT * FROM orders WHERE customer_id = ?")) {
                ps.setString(1, customerId);
                try (ResultSet rs = ps.executeQuery()) {
                    List<Order> orders = new ArrayList<>();
                    while (rs.next()) {
                        orders.add(new Order(
                                rs.getLong("id"),
                                rs.getString("customer_id"),
                                List.of(),
                                rs.getBigDecimal("total"),
                                rs.getString("status"),
                                rs.getTimestamp("created_at").toInstant()
                        ));
                    }
                    return orders;
                }
            } catch (SQLException e) {
                throw new RuntimeException("Failed to find orders for customer: " + customerId, e);
            }
        }
    }

    // ========== Payment Service ==========
    interface PaymentService {
        boolean charge(String customerId, BigDecimal amount);
    }

    // ========== Order Service ==========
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

        public Result<Order> placeOrder(String customerId, List<OrderItem> items) {
            // Validate input
            if (customerId == null || customerId.isBlank()) {
                return Result.failure("Customer ID is required");
            }
            if (items == null || items.isEmpty()) {
                return Result.failure("Order must have at least one item");
            }

            // Calculate total
            BigDecimal total = items.stream()
                    .map(OrderItem::total)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            // Validate amount
            if (total.compareTo(config.getMinOrderAmount()) < 0) {
                return Result.failure("Order total $" + total + " is below minimum $" + config.getMinOrderAmount());
            }
            if (total.compareTo(config.getMaxOrderAmount()) > 0) {
                String reason = "Order total $" + total + " exceeds maximum $" + config.getMaxOrderAmount();
                eventBus.publish(new OrderFailedEvent(customerId, reason, Instant.now()));
                return Result.failure(reason);
            }

            // Process payment through circuit breaker
            Boolean paid = paymentCircuitBreaker.execute(
                    () -> paymentService.charge(customerId, total),
                    () -> false  // Fallback: payment failed
            );

            if (!paid) {
                String reason = "Payment failed for customer " + customerId;
                eventBus.publish(new OrderFailedEvent(customerId, reason, Instant.now()));
                return Result.failure(reason);
            }

            // Create and save order
            Order order = new Order(nextId++, customerId, items, total, "CONFIRMED", Instant.now());
            orderRepository.save(order);

            // Publish success event
            eventBus.publish(new OrderPlacedEvent(order, Instant.now()));

            return Result.success(order);
        }
    }

    public static void main(String[] args) throws SQLException {
        // Configuration
        Properties props = new Properties();
        props.setProperty("order.maxAmount", "5000.00");
        props.setProperty("order.minAmount", "1.00");
        AppConfig config = new AppConfig(props);

        // Database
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
        CircuitBreaker breaker = new CircuitBreaker(3, 5000);

        PaymentService paymentService = (customerId, amount) -> {
            System.out.println("  [Payment] Charging " + customerId + " $" + amount);
            return true;
        };

        // Event listeners
        eventBus.subscribe(OrderPlacedEvent.class, event ->
                System.out.println("  [Email] Order confirmation sent for order #" + event.order().id()));
        eventBus.subscribe(OrderPlacedEvent.class, event ->
                System.out.println("  [Audit] Order placed: #" + event.order().id()
                        + " by " + event.order().customerId()
                        + " for $" + event.order().total()));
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

        // Test: empty items
        System.out.println("\n=== Placing order with no items ===");
        Result<Order> result2 = orderService.placeOrder("CUST-001", List.of());
        System.out.println("Result: " + result2);

        // Test: exceeds max
        System.out.println("\n=== Placing order exceeding max ===");
        Result<Order> result3 = orderService.placeOrder("CUST-002", List.of(
                new OrderItem("Expensive Item", 100, new BigDecimal("100.00"))
        ));
        System.out.println("Result: " + result3);

        // Test: blank customer
        System.out.println("\n=== Placing order with blank customer ===");
        Result<Order> result4 = orderService.placeOrder("", List.of(
                new OrderItem("Widget", 1, new BigDecimal("10.00"))
        ));
        System.out.println("Result: " + result4);

        // Verify persistence
        System.out.println("\n=== Querying saved orders ===");
        List<Order> custOrders = orderRepo.findByCustomerId("CUST-001");
        System.out.println("Orders for CUST-001: " + custOrders.size());
        custOrders.forEach(o -> System.out.println("  " + o));

        conn.close();
    }
}
