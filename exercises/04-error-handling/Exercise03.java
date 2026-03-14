/**
 * Exercise 03 - Custom Exceptions: Bank Account
 *
 * Create custom exception classes for a bank account system:
 * InsufficientFundsException and InvalidAmountException.
 * Then use them in a BankAccount class.
 *
 * Learning objectives:
 * - Creating checked custom exceptions
 * - Creating unchecked custom exceptions
 * - Including context in exceptions (extra fields)
 * - Using custom exceptions to express domain rules
 * - throws declarations
 */
public class Exercise03 {

    // ========================================================================
    // TODO: Create InsufficientFundsException (checked exception)
    //
    // This should:
    // - Extend Exception (making it checked)
    // - Have fields: double attemptedAmount, double currentBalance
    // - Have a constructor that takes (double attemptedAmount, double currentBalance)
    //   and creates a descriptive message using super(...)
    // - Have getter methods for both fields
    // ========================================================================


    // ========================================================================
    // TODO: Create InvalidAmountException (unchecked exception)
    //
    // This should:
    // - Extend IllegalArgumentException (making it unchecked)
    // - Have a field: double amount
    // - Have a constructor that takes (String operation, double amount)
    //   and creates a message like "Invalid amount for <operation>: <amount>"
    // - Have a getter for the amount field
    // ========================================================================


    // ========================================================================
    // TODO: Create a BankAccount class with the following:
    //
    // Fields:
    // - String accountHolder (final)
    // - double balance (starts at 0)
    //
    // Constructor:
    // - BankAccount(String accountHolder) -- validates name is not null/empty
    //
    // Methods:
    // - void deposit(double amount) throws InvalidAmountException
    //   * Throws InvalidAmountException if amount <= 0
    //   * Otherwise, adds to balance
    //
    // - void withdraw(double amount) throws InsufficientFundsException
    //   * Throws InvalidAmountException if amount <= 0
    //   * Throws InsufficientFundsException if amount > balance
    //   * Otherwise, subtracts from balance
    //
    // - void transfer(BankAccount destination, double amount)
    //       throws InsufficientFundsException
    //   * Validates destination is not null
    //   * Withdraws from this account and deposits to destination
    //
    // - double getBalance()
    // - String getAccountHolder()
    // - String toString() -- returns "BankAccount{holder='...', balance=...}"
    // ========================================================================


    public static void main(String[] args) {
        // TODO: Uncomment and run these tests once you've created the classes above

        /*
        System.out.println("=== Bank Account Tests ===");

        // Create accounts
        BankAccount alice = new BankAccount("Alice");
        BankAccount bob = new BankAccount("Bob");
        System.out.println("Created: " + alice);
        System.out.println("Created: " + bob);

        // Test deposits
        System.out.println("\n--- Deposits ---");
        try {
            alice.deposit(1000);
            System.out.println("Deposited 1000 to Alice: " + alice);

            bob.deposit(500);
            System.out.println("Deposited 500 to Bob: " + bob);
        } catch (InvalidAmountException e) {
            System.err.println("Unexpected error: " + e.getMessage());
        }

        // Test invalid deposit
        System.out.println("\n--- Invalid Deposit ---");
        try {
            alice.deposit(-50);
            System.out.println("This should not print!");
        } catch (InvalidAmountException e) {
            System.out.println("Caught expected error: " + e.getMessage());
            System.out.println("  Invalid amount was: " + e.getAmount());
        }

        // Test withdrawal
        System.out.println("\n--- Withdrawals ---");
        try {
            alice.withdraw(200);
            System.out.println("Withdrew 200 from Alice: " + alice);
        } catch (InsufficientFundsException e) {
            System.err.println("Unexpected error: " + e.getMessage());
        }

        // Test insufficient funds
        System.out.println("\n--- Insufficient Funds ---");
        try {
            bob.withdraw(999);
            System.out.println("This should not print!");
        } catch (InsufficientFundsException e) {
            System.out.println("Caught expected error: " + e.getMessage());
            System.out.println("  Attempted: " + e.getAttemptedAmount());
            System.out.println("  Available: " + e.getCurrentBalance());
        }

        // Test transfer
        System.out.println("\n--- Transfer ---");
        try {
            alice.transfer(bob, 300);
            System.out.println("Transferred 300 from Alice to Bob");
            System.out.println("  Alice: " + alice);
            System.out.println("  Bob: " + bob);
        } catch (InsufficientFundsException e) {
            System.err.println("Unexpected error: " + e.getMessage());
        }

        // Test transfer with insufficient funds
        System.out.println("\n--- Transfer Insufficient ---");
        try {
            bob.transfer(alice, 50000);
            System.out.println("This should not print!");
        } catch (InsufficientFundsException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }
        */
    }
}
