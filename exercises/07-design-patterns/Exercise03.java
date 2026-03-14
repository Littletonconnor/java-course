/**
 * Exercise 03 - Strategy Pattern: Payment System
 *
 * Implement a payment system where different payment strategies (CreditCard,
 * PayPal, BankTransfer) can be swapped at runtime.
 *
 * Requirements:
 * - Define a PaymentStrategy interface with: pay(double amount), getName()
 * - Implement CreditCardPayment (takes card number, processes card payment)
 * - Implement PayPalPayment (takes email, processes PayPal payment)
 * - Implement BankTransferPayment (takes account number, processes transfer)
 * - Create a ShoppingCart that uses a PaymentStrategy
 * - ShoppingCart should: add items (name + price), calculate total, checkout using strategy
 *
 * Example usage:
 *   ShoppingCart cart = new ShoppingCart();
 *   cart.addItem("Book", 29.99);
 *   cart.addItem("Pen", 4.99);
 *   cart.setPaymentStrategy(new CreditCardPayment("4111-1111-1111-1111"));
 *   cart.checkout(); // Processes payment of $34.98 via credit card
 */

import java.util.List;
import java.util.ArrayList;

public class Exercise03 {

    // TODO: Define the PaymentStrategy interface
    //   - void pay(double amount)
    //   - String getName()

    // TODO: Implement CreditCardPayment
    //   - Constructor takes String cardNumber
    //   - pay() prints: Paid $<amount> using Credit Card ending in <last 4 digits>
    //   - getName() returns "Credit Card"

    // TODO: Implement PayPalPayment
    //   - Constructor takes String email
    //   - pay() prints: Paid $<amount> using PayPal account <email>
    //   - getName() returns "PayPal"

    // TODO: Implement BankTransferPayment
    //   - Constructor takes String accountNumber
    //   - pay() prints: Paid $<amount> via Bank Transfer from account <accountNumber>
    //   - getName() returns "Bank Transfer"

    // TODO: Create ShoppingCart class
    //   - addItem(String name, double price)
    //   - getTotal() returns sum of all item prices
    //   - setPaymentStrategy(PaymentStrategy strategy)
    //   - checkout() uses the current strategy to pay the total
    //   - checkout() should throw IllegalStateException if no strategy is set

    public static void main(String[] args) {
        // TODO: Uncomment and test after implementing

        // ShoppingCart cart = new ShoppingCart();
        // cart.addItem("Design Patterns Book", 49.99);
        // cart.addItem("Clean Code Book", 39.99);
        // cart.addItem("Mechanical Keyboard", 149.99);

        // System.out.println("Cart total: $" + String.format("%.2f", cart.getTotal()));
        // System.out.println();

        // // Pay with credit card
        // cart.setPaymentStrategy(new CreditCardPayment("4111-1111-1111-1111"));
        // cart.checkout();
        // System.out.println();

        // // Switch to PayPal at runtime
        // cart.setPaymentStrategy(new PayPalPayment("user@example.com"));
        // cart.checkout();
        // System.out.println();

        // // Switch to bank transfer at runtime
        // cart.setPaymentStrategy(new BankTransferPayment("US1234567890"));
        // cart.checkout();
        // System.out.println();

        // // Test without strategy
        // ShoppingCart emptyStrategyCart = new ShoppingCart();
        // emptyStrategyCart.addItem("Item", 10.00);
        // try {
        //     emptyStrategyCart.checkout();
        // } catch (IllegalStateException e) {
        //     System.out.println("Caught expected error: " + e.getMessage());
        // }
    }
}
