package com.example;

import java.time.Instant;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;

/**
 * Exercise 5: Event System
 *
 * Create a simple event bus where services publish events and listeners react to them.
 * This decouples producers from consumers -- the registration service doesn't need to
 * know about email, analytics, or audit logging.
 *
 * TODO:
 * 1. Implement the EventBus class with subscribe() and publish() methods
 * 2. Define event types (UserRegisteredEvent, OrderPlacedEvent)
 * 3. Create listener services that react to events
 * 4. Wire everything together and demonstrate the flow
 * 5. Bonus: Add support for async event handling
 */
public class Exercise05 {

    // Event types
    record UserRegisteredEvent(String userName, String email, Instant timestamp) {}
    record OrderPlacedEvent(String orderId, String userName, double amount, Instant timestamp) {}

    // TODO: Implement EventBus
    static class EventBus {
        // Hint: Use a Map<Class<?>, List<Consumer<?>>> to store listeners per event type
        // Use ConcurrentHashMap and CopyOnWriteArrayList for thread safety

        /**
         * Subscribe a listener to a specific event type.
         */
        public <T> void subscribe(Class<T> eventType, Consumer<T> listener) {
            // TODO: Add the listener to the list for this event type
        }

        /**
         * Publish an event to all subscribed listeners.
         */
        public <T> void publish(T event) {
            // TODO: Find all listeners for this event type and invoke them
        }

        /**
         * Return the number of listeners registered for an event type.
         */
        public int listenerCount(Class<?> eventType) {
            // TODO
            return 0;
        }
    }

    // Listener services
    static class EmailNotificationService {
        private final List<String> sentEmails = new ArrayList<>();

        /**
         * Subscribe to events on the bus.
         */
        void register(EventBus bus) {
            // TODO: Subscribe to UserRegisteredEvent and send a welcome email
            // TODO: Subscribe to OrderPlacedEvent and send an order confirmation
        }

        List<String> getSentEmails() { return sentEmails; }
    }

    static class AuditLogService {
        private final List<String> auditLog = new ArrayList<>();

        /**
         * Subscribe to ALL events for audit logging.
         */
        void register(EventBus bus) {
            // TODO: Subscribe to UserRegisteredEvent and log it
            // TODO: Subscribe to OrderPlacedEvent and log it
        }

        List<String> getAuditLog() { return auditLog; }
    }

    static class AnalyticsService {
        private int registrationCount = 0;
        private double totalOrderAmount = 0;

        void register(EventBus bus) {
            // TODO: Subscribe to events and track metrics
        }

        int getRegistrationCount() { return registrationCount; }
        double getTotalOrderAmount() { return totalOrderAmount; }
    }

    public static void main(String[] args) {
        // Wire everything together
        EventBus bus = new EventBus();

        EmailNotificationService emailService = new EmailNotificationService();
        AuditLogService auditService = new AuditLogService();
        AnalyticsService analyticsService = new AnalyticsService();

        emailService.register(bus);
        auditService.register(bus);
        analyticsService.register(bus);

        // Publish events
        System.out.println("=== Publishing events ===\n");

        bus.publish(new UserRegisteredEvent("Alice", "alice@example.com", Instant.now()));
        bus.publish(new UserRegisteredEvent("Bob", "bob@example.com", Instant.now()));
        bus.publish(new OrderPlacedEvent("ORD-001", "Alice", 99.99, Instant.now()));
        bus.publish(new OrderPlacedEvent("ORD-002", "Bob", 149.50, Instant.now()));

        // Check results
        System.out.println("\n=== Results ===");
        System.out.println("Emails sent: " + emailService.getSentEmails());
        System.out.println("Audit log: " + auditService.getAuditLog());
        System.out.println("Registrations tracked: " + analyticsService.getRegistrationCount());
        System.out.println("Total order amount: $" + analyticsService.getTotalOrderAmount());
    }
}
