/**
 * Exercise 01: BankAccount Class
 *
 * Create a BankAccount class with proper encapsulation.
 *
 * Requirements:
 * 1. Private fields: accountHolder (String), balance (double)
 * 2. Constructor that takes accountHolder and initialBalance
 * 3. deposit(double amount) - adds to balance, reject non-positive amounts
 * 4. withdraw(double amount) - subtracts from balance, reject if insufficient funds
 *    or non-positive amount. Return true if successful, false if denied.
 * 5. getBalance() - returns current balance
 * 6. getAccountHolder() - returns account holder name
 * 7. No negative balance should ever be possible
 *
 * Test your class in main() by creating accounts and performing transactions.
 */
public class Exercise01 {

    // TODO: Define the BankAccount class here (as a static inner class or
    //       write it below the main class)

    static class BankAccount {
        // TODO: Declare private fields: accountHolder, balance

        // TODO: Constructor that takes accountHolder and initialBalance
        //       Throw IllegalArgumentException if initialBalance is negative

        // TODO: deposit(double amount) method
        //       - If amount <= 0, print an error message and return
        //       - Otherwise, add amount to balance

        // TODO: withdraw(double amount) method
        //       - If amount <= 0 or amount > balance, return false
        //       - Otherwise, subtract amount from balance and return true

        // TODO: getBalance() method

        // TODO: getAccountHolder() method
    }

    public static void main(String[] args) {
        // TODO: Create a BankAccount for "Alice" with initial balance 1000.0
        // TODO: Print the initial balance
        // TODO: Deposit 500.0 and print the balance
        // TODO: Withdraw 200.0 and print the balance
        // TODO: Try to withdraw 2000.0 (should fail) and print the result
        // TODO: Try to deposit -50.0 (should be rejected)
        // TODO: Print final balance

        // Expected output:
        // Alice's balance: $1000.0
        // After deposit of $500.0: $1500.0
        // Withdrawal of $200.0 successful: true
        // After withdrawal: $1300.0
        // Withdrawal of $2000.0 successful: false
        // Final balance: $1300.0
    }
}
