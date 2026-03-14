/**
 * Exercise 02 - Factory Method Pattern: Notification Factory
 *
 * Create a NotificationFactory that produces Email, SMS, and Push notification
 * objects based on an input type string.
 *
 * Requirements:
 * - Define a Notification interface with: send(String message), getType()
 * - Implement EmailNotification, SmsNotification, PushNotification
 * - Create a NotificationFactory with a static create(String type) method
 * - Factory should throw IllegalArgumentException for unknown types
 * - Each notification type should format its output differently
 *
 * Example usage:
 *   Notification n = NotificationFactory.create("email");
 *   n.send("Hello!"); // prints: [EMAIL] Sending email: Hello!
 */

public class Exercise02 {

    // TODO: Define the Notification interface
    //   - String getType()
    //   - void send(String message)

    // TODO: Implement EmailNotification
    //   - getType() returns "EMAIL"
    //   - send() prints: [EMAIL] Sending email: <message>

    // TODO: Implement SmsNotification
    //   - getType() returns "SMS"
    //   - send() prints: [SMS] Sending text message: <message>

    // TODO: Implement PushNotification
    //   - getType() returns "PUSH"
    //   - send() prints: [PUSH] Sending push notification: <message>

    // TODO: Create NotificationFactory
    //   - static Notification create(String type)
    //   - Accepts "email", "sms", "push" (case-insensitive)
    //   - Throws IllegalArgumentException for unknown types

    public static void main(String[] args) {
        // TODO: Uncomment and test after implementing

        // String[] types = {"email", "sms", "push"};
        // for (String type : types) {
        //     Notification notification = NotificationFactory.create(type);
        //     System.out.println("Created: " + notification.getType());
        //     notification.send("Your order has shipped!");
        //     System.out.println();
        // }

        // // Test case-insensitive
        // Notification upper = NotificationFactory.create("EMAIL");
        // upper.send("This works too!");

        // // Test unknown type
        // try {
        //     NotificationFactory.create("pigeon");
        // } catch (IllegalArgumentException e) {
        //     System.out.println("Caught expected error: " + e.getMessage());
        // }
    }
}
