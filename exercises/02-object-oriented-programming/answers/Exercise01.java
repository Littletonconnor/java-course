/**
 * Exercise 01 - ANSWER: BankAccount Class
 *
 * Demonstrates encapsulation: private fields protect the balance from being
 * set to invalid values. All modifications go through controlled methods
 * that enforce business rules (no negative balance, no non-positive deposits).
 */
public class Exercise01 {

    static class BankAccount {
        private String accountHolder;
        private double balance;

        /**
         * Creates a new bank account.
         * @throws IllegalArgumentException if initialBalance is negative
         */
        public BankAccount(String accountHolder, double initialBalance) {
            if (initialBalance < 0) {
                throw new IllegalArgumentException("Initial balance cannot be negative");
            }
            this.accountHolder = accountHolder;
            this.balance = initialBalance;
        }

        /**
         * Deposits money into the account.
         * Rejects non-positive amounts with an error message.
         */
        public void deposit(double amount) {
            if (amount <= 0) {
                System.out.println("Error: Deposit amount must be positive. Got: " + amount);
                return;
            }
            balance += amount;
        }

        /**
         * Withdraws money from the account.
         * Returns true if successful, false if the withdrawal is denied
         * (amount is non-positive or exceeds balance).
         */
        public boolean withdraw(double amount) {
            if (amount <= 0 || amount > balance) {
                return false; // Withdrawal denied
            }
            balance -= amount;
            return true;
        }

        public double getBalance() {
            return balance;
        }

        public String getAccountHolder() {
            return accountHolder;
        }
    }

    public static void main(String[] args) {
        // Create an account for Alice with $1000
        BankAccount account = new BankAccount("Alice", 1000.0);
        System.out.println(account.getAccountHolder() + "'s balance: $" + account.getBalance());

        // Deposit $500
        account.deposit(500.0);
        System.out.println("After deposit of $500.0: $" + account.getBalance());

        // Withdraw $200 (should succeed)
        boolean success = account.withdraw(200.0);
        System.out.println("Withdrawal of $200.0 successful: " + success);
        System.out.println("After withdrawal: $" + account.getBalance());

        // Try to withdraw $2000 (should fail -- insufficient funds)
        success = account.withdraw(2000.0);
        System.out.println("Withdrawal of $2000.0 successful: " + success);

        // Try to deposit a negative amount (should be rejected)
        account.deposit(-50.0);

        // Print final balance (should still be $1300)
        System.out.println("Final balance: $" + account.getBalance());
    }
}
