package com.example;

import java.time.Instant;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;

public class Exercise05 {

    record UserRegisteredEvent(String userName, String email, Instant timestamp) {}
    record OrderPlacedEvent(String orderId, String userName, double amount, Instant timestamp) {}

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

        public int listenerCount(Class<?> eventType) {
            List<Consumer<?>> eventListeners = listeners.get(eventType);
            return eventListeners != null ? eventListeners.size() : 0;
        }
    }

    static class EmailNotificationService {
        private final List<String> sentEmails = new ArrayList<>();

        void register(EventBus bus) {
            bus.subscribe(UserRegisteredEvent.class, event -> {
                String msg = "Welcome email to " + event.userName() + " at " + event.email();
                System.out.println("  [Email] " + msg);
                sentEmails.add(msg);
            });

            bus.subscribe(OrderPlacedEvent.class, event -> {
                String msg = "Order confirmation for " + event.orderId() + " to " + event.userName();
                System.out.println("  [Email] " + msg);
                sentEmails.add(msg);
            });
        }

        List<String> getSentEmails() { return sentEmails; }
    }

    static class AuditLogService {
        private final List<String> auditLog = new ArrayList<>();

        void register(EventBus bus) {
            bus.subscribe(UserRegisteredEvent.class, event -> {
                String entry = "USER_REGISTERED: " + event.userName() + " at " + event.timestamp();
                System.out.println("  [Audit] " + entry);
                auditLog.add(entry);
            });

            bus.subscribe(OrderPlacedEvent.class, event -> {
                String entry = "ORDER_PLACED: " + event.orderId() + " by " + event.userName()
                        + " for $" + event.amount() + " at " + event.timestamp();
                System.out.println("  [Audit] " + entry);
                auditLog.add(entry);
            });
        }

        List<String> getAuditLog() { return auditLog; }
    }

    static class AnalyticsService {
        private int registrationCount = 0;
        private double totalOrderAmount = 0;

        void register(EventBus bus) {
            bus.subscribe(UserRegisteredEvent.class, event -> {
                registrationCount++;
                System.out.println("  [Analytics] Registration count: " + registrationCount);
            });

            bus.subscribe(OrderPlacedEvent.class, event -> {
                totalOrderAmount += event.amount();
                System.out.println("  [Analytics] Total order amount: $" + totalOrderAmount);
            });
        }

        int getRegistrationCount() { return registrationCount; }
        double getTotalOrderAmount() { return totalOrderAmount; }
    }

    public static void main(String[] args) {
        EventBus bus = new EventBus();

        EmailNotificationService emailService = new EmailNotificationService();
        AuditLogService auditService = new AuditLogService();
        AnalyticsService analyticsService = new AnalyticsService();

        emailService.register(bus);
        auditService.register(bus);
        analyticsService.register(bus);

        System.out.println("Listeners for UserRegisteredEvent: " + bus.listenerCount(UserRegisteredEvent.class));
        System.out.println("Listeners for OrderPlacedEvent: " + bus.listenerCount(OrderPlacedEvent.class));

        System.out.println("\n=== Publishing events ===\n");

        bus.publish(new UserRegisteredEvent("Alice", "alice@example.com", Instant.now()));
        System.out.println();
        bus.publish(new UserRegisteredEvent("Bob", "bob@example.com", Instant.now()));
        System.out.println();
        bus.publish(new OrderPlacedEvent("ORD-001", "Alice", 99.99, Instant.now()));
        System.out.println();
        bus.publish(new OrderPlacedEvent("ORD-002", "Bob", 149.50, Instant.now()));

        System.out.println("\n=== Summary ===");
        System.out.println("Emails sent: " + emailService.getSentEmails().size());
        emailService.getSentEmails().forEach(e -> System.out.println("  - " + e));
        System.out.println("Audit entries: " + auditService.getAuditLog().size());
        System.out.println("Registrations: " + analyticsService.getRegistrationCount());
        System.out.println("Total orders: $" + analyticsService.getTotalOrderAmount());
    }
}
