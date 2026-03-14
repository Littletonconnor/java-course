/**
 * Exercise 06 - Testing with DI: Swap Real for Fake
 *
 * Demonstrate how DI makes testing easy by swapping a real EmailService
 * for a FakeEmailService in tests.
 *
 * Requirements:
 * - Define EmailService interface: send(String to, String subject, String body), boolean isAvailable()
 * - Implement RealEmailService (simulates sending via SMTP)
 * - Implement FakeEmailService (captures sent emails for verification)
 *     - getSentEmails() returns List of sent emails
 *     - getLastEmail() returns the most recent email
 *     - clear() resets the captured emails
 * - Create an OrderService that uses EmailService:
 *     - placeOrder(String customerEmail, String product, double price)
 *     - cancelOrder(String customerEmail, String orderId)
 * - Write "test methods" that use FakeEmailService to verify behavior:
 *     - testPlaceOrderSendsConfirmation()
 *     - testCancelOrderSendsNotification()
 *     - testNoEmailSentWhenServiceUnavailable()
 *
 * This exercise demonstrates the testing concept without requiring JUnit.
 * You'll implement assert-like checks manually.
 */

import java.util.*;

public class Exercise06 {

    // Simple record to represent a sent email
    // TODO: Create SentEmail class/record with: to, subject, body

    // TODO: Define EmailService interface
    //   - void send(String to, String subject, String body)
    //   - boolean isAvailable()

    // TODO: Implement RealEmailService
    //   - send() prints "[SMTP] Sending to <to>: <subject>"
    //   - isAvailable() returns true
    //   - NOTE: You would never use this in tests!

    // TODO: Implement FakeEmailService (test double)
    //   - Stores sent emails in a List<SentEmail>
    //   - send() adds to the list (does NOT actually send)
    //   - isAvailable() returns a configurable boolean (set via constructor or setter)
    //   - getSentEmails() returns the list
    //   - getLastEmail() returns the last sent email (or null)
    //   - clear() empties the list

    // TODO: Create OrderService
    //   - Constructor takes EmailService (injected!)
    //   - placeOrder(String customerEmail, String product, double price):
    //       If email service is available, sends confirmation email
    //       Subject: "Order Confirmation"
    //       Body: "Thank you! Your order for <product> ($<price>) has been placed."
    //   - cancelOrder(String customerEmail, String orderId):
    //       If email service is available, sends cancellation email
    //       Subject: "Order Cancelled"
    //       Body: "Your order <orderId> has been cancelled."

    // TODO: Write test methods (no JUnit needed - just manual assertions)

    static void assertEqual(Object expected, Object actual, String testName) {
        if (Objects.equals(expected, actual)) {
            System.out.println("  PASS: " + testName);
        } else {
            System.out.println("  FAIL: " + testName);
            System.out.println("    Expected: " + expected);
            System.out.println("    Actual:   " + actual);
        }
    }

    static void assertTrue(boolean condition, String testName) {
        if (condition) {
            System.out.println("  PASS: " + testName);
        } else {
            System.out.println("  FAIL: " + testName);
        }
    }

    // TODO: Implement testPlaceOrderSendsConfirmation()
    //   1. Create FakeEmailService (available = true)
    //   2. Create OrderService with fake
    //   3. Call placeOrder()
    //   4. Assert: exactly 1 email sent
    //   5. Assert: email subject is "Order Confirmation"
    //   6. Assert: email body contains product name

    // TODO: Implement testCancelOrderSendsNotification()
    //   1. Create FakeEmailService
    //   2. Create OrderService with fake
    //   3. Call cancelOrder()
    //   4. Assert: 1 email sent with subject "Order Cancelled"
    //   5. Assert: email body contains order ID

    // TODO: Implement testNoEmailSentWhenServiceUnavailable()
    //   1. Create FakeEmailService (available = false)
    //   2. Create OrderService with fake
    //   3. Call placeOrder()
    //   4. Assert: 0 emails sent

    public static void main(String[] args) {
        // TODO: Uncomment after implementing

        // System.out.println("Test: placeOrder sends confirmation");
        // testPlaceOrderSendsConfirmation();
        // System.out.println();

        // System.out.println("Test: cancelOrder sends notification");
        // testCancelOrderSendsNotification();
        // System.out.println();

        // System.out.println("Test: no email when service unavailable");
        // testNoEmailSentWhenServiceUnavailable();
    }
}
