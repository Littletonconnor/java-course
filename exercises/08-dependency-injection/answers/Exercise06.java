/**
 * Exercise 06 - ANSWER: Testing with DI - Swap Real for Fake
 */

import java.util.*;

public class Exercise06 {

    // ========== Email Record ==========

    record SentEmail(String to, String subject, String body) {
        @Override
        public String toString() {
            return String.format("To: %s | Subject: %s | Body: %s", to, subject, body);
        }
    }

    // ========== Interface ==========

    interface EmailService {
        void send(String to, String subject, String body);
        boolean isAvailable();
    }

    // ========== Real Implementation (never used in tests) ==========

    static class RealEmailService implements EmailService {
        @Override
        public void send(String to, String subject, String body) {
            System.out.println("[SMTP] Sending to " + to + ": " + subject);
            // In reality, this would connect to an SMTP server
        }

        @Override
        public boolean isAvailable() {
            return true;
        }
    }

    // ========== Fake Implementation (test double) ==========

    static class FakeEmailService implements EmailService {
        private final List<SentEmail> sentEmails = new ArrayList<>();
        private boolean available;

        public FakeEmailService(boolean available) {
            this.available = available;
        }

        public FakeEmailService() {
            this(true);
        }

        @Override
        public void send(String to, String subject, String body) {
            sentEmails.add(new SentEmail(to, subject, body));
            // Does NOT actually send - just records for verification
        }

        @Override
        public boolean isAvailable() {
            return available;
        }

        public void setAvailable(boolean available) {
            this.available = available;
        }

        public List<SentEmail> getSentEmails() {
            return Collections.unmodifiableList(sentEmails);
        }

        public SentEmail getLastEmail() {
            return sentEmails.isEmpty() ? null : sentEmails.get(sentEmails.size() - 1);
        }

        public void clear() {
            sentEmails.clear();
        }
    }

    // ========== Service Under Test ==========

    static class OrderService {
        private final EmailService emailService;

        // Dependency injected via constructor
        public OrderService(EmailService emailService) {
            this.emailService = emailService;
        }

        public void placeOrder(String customerEmail, String product, double price) {
            // Business logic here...
            System.out.printf("Processing order: %s ($%.2f)%n", product, price);

            if (emailService.isAvailable()) {
                emailService.send(
                    customerEmail,
                    "Order Confirmation",
                    String.format("Thank you! Your order for %s ($%.2f) has been placed.", product, price)
                );
            }
        }

        public void cancelOrder(String customerEmail, String orderId) {
            // Business logic here...
            System.out.println("Cancelling order: " + orderId);

            if (emailService.isAvailable()) {
                emailService.send(
                    customerEmail,
                    "Order Cancelled",
                    String.format("Your order %s has been cancelled.", orderId)
                );
            }
        }
    }

    // ========== Test Utilities ==========

    static int passed = 0;
    static int failed = 0;

    static void assertEqual(Object expected, Object actual, String testName) {
        if (Objects.equals(expected, actual)) {
            System.out.println("  PASS: " + testName);
            passed++;
        } else {
            System.out.println("  FAIL: " + testName);
            System.out.println("    Expected: " + expected);
            System.out.println("    Actual:   " + actual);
            failed++;
        }
    }

    static void assertTrue(boolean condition, String testName) {
        if (condition) {
            System.out.println("  PASS: " + testName);
            passed++;
        } else {
            System.out.println("  FAIL: " + testName);
            failed++;
        }
    }

    // ========== Tests ==========

    static void testPlaceOrderSendsConfirmation() {
        // Arrange
        FakeEmailService fakeEmail = new FakeEmailService(true);
        OrderService service = new OrderService(fakeEmail);

        // Act
        service.placeOrder("alice@example.com", "Mechanical Keyboard", 149.99);

        // Assert
        assertEqual(1, fakeEmail.getSentEmails().size(), "Exactly 1 email sent");
        assertEqual("Order Confirmation", fakeEmail.getLastEmail().subject(), "Subject is 'Order Confirmation'");
        assertEqual("alice@example.com", fakeEmail.getLastEmail().to(), "Sent to correct recipient");
        assertTrue(fakeEmail.getLastEmail().body().contains("Mechanical Keyboard"), "Body contains product name");
        assertTrue(fakeEmail.getLastEmail().body().contains("149.99"), "Body contains price");
    }

    static void testCancelOrderSendsNotification() {
        // Arrange
        FakeEmailService fakeEmail = new FakeEmailService(true);
        OrderService service = new OrderService(fakeEmail);

        // Act
        service.cancelOrder("bob@example.com", "ORD-12345");

        // Assert
        assertEqual(1, fakeEmail.getSentEmails().size(), "Exactly 1 email sent");
        assertEqual("Order Cancelled", fakeEmail.getLastEmail().subject(), "Subject is 'Order Cancelled'");
        assertTrue(fakeEmail.getLastEmail().body().contains("ORD-12345"), "Body contains order ID");
    }

    static void testNoEmailSentWhenServiceUnavailable() {
        // Arrange
        FakeEmailService fakeEmail = new FakeEmailService(false); // Service unavailable!
        OrderService service = new OrderService(fakeEmail);

        // Act
        service.placeOrder("alice@example.com", "Widget", 29.99);

        // Assert
        assertEqual(0, fakeEmail.getSentEmails().size(), "No emails sent when service unavailable");
    }

    static void testMultipleOrders() {
        // Arrange
        FakeEmailService fakeEmail = new FakeEmailService(true);
        OrderService service = new OrderService(fakeEmail);

        // Act
        service.placeOrder("alice@example.com", "Widget A", 10.00);
        service.placeOrder("bob@example.com", "Widget B", 20.00);
        service.cancelOrder("alice@example.com", "ORD-001");

        // Assert
        assertEqual(3, fakeEmail.getSentEmails().size(), "3 total emails sent");
        assertEqual("Order Confirmation", fakeEmail.getSentEmails().get(0).subject(), "First is confirmation");
        assertEqual("Order Confirmation", fakeEmail.getSentEmails().get(1).subject(), "Second is confirmation");
        assertEqual("Order Cancelled", fakeEmail.getSentEmails().get(2).subject(), "Third is cancellation");
    }

    public static void main(String[] args) {
        System.out.println("Test: placeOrder sends confirmation");
        testPlaceOrderSendsConfirmation();
        System.out.println();

        System.out.println("Test: cancelOrder sends notification");
        testCancelOrderSendsNotification();
        System.out.println();

        System.out.println("Test: no email when service unavailable");
        testNoEmailSentWhenServiceUnavailable();
        System.out.println();

        System.out.println("Test: multiple orders tracked correctly");
        testMultipleOrders();
        System.out.println();

        System.out.println("=== Results: " + passed + " passed, " + failed + " failed ===");
    }
}
