/**
 * Exercise 03 - ANSWER: Strategy Pattern - Payment System
 */

import java.util.List;
import java.util.ArrayList;

public class Exercise03 {

    interface PaymentStrategy {
        void pay(double amount);
        String getName();
    }

    static class CreditCardPayment implements PaymentStrategy {
        private final String cardNumber;

        public CreditCardPayment(String cardNumber) {
            this.cardNumber = cardNumber;
        }

        @Override
        public void pay(double amount) {
            String lastFour = cardNumber.substring(cardNumber.length() - 4);
            System.out.printf("Paid $%.2f using Credit Card ending in %s%n", amount, lastFour);
        }

        @Override
        public String getName() { return "Credit Card"; }
    }

    static class PayPalPayment implements PaymentStrategy {
        private final String email;

        public PayPalPayment(String email) {
            this.email = email;
        }

        @Override
        public void pay(double amount) {
            System.out.printf("Paid $%.2f using PayPal account %s%n", amount, email);
        }

        @Override
        public String getName() { return "PayPal"; }
    }

    static class BankTransferPayment implements PaymentStrategy {
        private final String accountNumber;

        public BankTransferPayment(String accountNumber) {
            this.accountNumber = accountNumber;
        }

        @Override
        public void pay(double amount) {
            System.out.printf("Paid $%.2f via Bank Transfer from account %s%n", amount, accountNumber);
        }

        @Override
        public String getName() { return "Bank Transfer"; }
    }

    static class ShoppingCart {
        private final List<Item> items = new ArrayList<>();
        private PaymentStrategy paymentStrategy;

        void addItem(String name, double price) {
            items.add(new Item(name, price));
        }

        double getTotal() {
            return items.stream().mapToDouble(item -> item.price).sum();
        }

        void setPaymentStrategy(PaymentStrategy strategy) {
            this.paymentStrategy = strategy;
        }

        void checkout() {
            if (paymentStrategy == null) {
                throw new IllegalStateException("No payment strategy set. Call setPaymentStrategy() first.");
            }
            double total = getTotal();
            System.out.println("Checking out with " + paymentStrategy.getName() + ":");
            items.forEach(item -> System.out.printf("  - %s: $%.2f%n", item.name, item.price));
            paymentStrategy.pay(total);
        }

        private record Item(String name, double price) {}
    }

    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();
        cart.addItem("Design Patterns Book", 49.99);
        cart.addItem("Clean Code Book", 39.99);
        cart.addItem("Mechanical Keyboard", 149.99);

        System.out.println("Cart total: $" + String.format("%.2f", cart.getTotal()));
        System.out.println();

        // Pay with credit card
        cart.setPaymentStrategy(new CreditCardPayment("4111-1111-1111-1111"));
        cart.checkout();
        System.out.println();

        // Switch to PayPal at runtime
        cart.setPaymentStrategy(new PayPalPayment("user@example.com"));
        cart.checkout();
        System.out.println();

        // Switch to bank transfer at runtime
        cart.setPaymentStrategy(new BankTransferPayment("US1234567890"));
        cart.checkout();
        System.out.println();

        // Test without strategy
        ShoppingCart emptyStrategyCart = new ShoppingCart();
        emptyStrategyCart.addItem("Item", 10.00);
        try {
            emptyStrategyCart.checkout();
        } catch (IllegalStateException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }
    }
}
