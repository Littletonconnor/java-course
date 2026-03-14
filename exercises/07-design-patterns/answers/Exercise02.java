/**
 * Exercise 02 - ANSWER: Factory Method Pattern - Notification Factory
 */

public class Exercise02 {

    interface Notification {
        String getType();
        void send(String message);
    }

    static class EmailNotification implements Notification {
        @Override
        public String getType() { return "EMAIL"; }

        @Override
        public void send(String message) {
            System.out.println("[EMAIL] Sending email: " + message);
        }
    }

    static class SmsNotification implements Notification {
        @Override
        public String getType() { return "SMS"; }

        @Override
        public void send(String message) {
            System.out.println("[SMS] Sending text message: " + message);
        }
    }

    static class PushNotification implements Notification {
        @Override
        public String getType() { return "PUSH"; }

        @Override
        public void send(String message) {
            System.out.println("[PUSH] Sending push notification: " + message);
        }
    }

    static class NotificationFactory {
        public static Notification create(String type) {
            if (type == null) {
                throw new IllegalArgumentException("Notification type cannot be null");
            }
            return switch (type.toLowerCase()) {
                case "email" -> new EmailNotification();
                case "sms" -> new SmsNotification();
                case "push" -> new PushNotification();
                default -> throw new IllegalArgumentException("Unknown notification type: " + type);
            };
        }
    }

    public static void main(String[] args) {
        String[] types = {"email", "sms", "push"};
        for (String type : types) {
            Notification notification = NotificationFactory.create(type);
            System.out.println("Created: " + notification.getType());
            notification.send("Your order has shipped!");
            System.out.println();
        }

        // Test case-insensitive
        Notification upper = NotificationFactory.create("EMAIL");
        upper.send("This works too!");
        System.out.println();

        // Test unknown type
        try {
            NotificationFactory.create("pigeon");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }
    }
}
