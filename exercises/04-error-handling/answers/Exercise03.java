/**
 * Exercise 03 - Custom Exceptions: Bank Account (ANSWER)
 *
 * Demonstrates creating and using custom exception classes.
 */
public class Exercise03 {

    // Custom checked exception for insufficient funds
    static class InsufficientFundsException extends Exception {
        private final double attemptedAmount;
        private final double currentBalance;

        public InsufficientFundsException(double attemptedAmount, double currentBalance) {
            super(String.format(
                "Cannot withdraw $%.2f: only $%.2f available",
                attemptedAmount, currentBalance
            ));
            this.attemptedAmount = attemptedAmount;
            this.currentBalance = currentBalance;
        }

        public double getAttemptedAmount() {
            return attemptedAmount;
        }

        public double getCurrentBalance() {
            return currentBalance;
        }
    }

    // Custom unchecked exception for invalid amounts
    static class InvalidAmountException extends IllegalArgumentException {
        private final double amount;

        public InvalidAmountException(String operation, double amount) {
            super(String.format("Invalid amount for %s: $%.2f", operation, amount));
            this.amount = amount;
        }

        public double getAmount() {
            return amount;
        }
    }

    // Bank account class using the custom exceptions
    static class BankAccount {
        private final String accountHolder;
        private double balance;

        public BankAccount(String accountHolder) {
            if (accountHolder == null || accountHolder.isBlank()) {
                throw new IllegalArgumentException("Account holder name must not be null or empty");
            }
            this.accountHolder = accountHolder;
            this.balance = 0;
        }

        public void deposit(double amount) {
            if (amount <= 0) {
                throw new InvalidAmountException("deposit", amount);
            }
            balance += amount;
        }

        public void withdraw(double amount) throws InsufficientFundsException {
            if (amount <= 0) {
                throw new InvalidAmountException("withdrawal", amount);
            }
            if (amount > balance) {
                throw new InsufficientFundsException(amount, balance);
            }
            balance -= amount;
        }

        public void transfer(BankAccount destination, double amount)
                throws InsufficientFundsException {
            if (destination == null) {
                throw new IllegalArgumentException("Destination account must not be null");
            }
            withdraw(amount);       // May throw InsufficientFundsException
            destination.deposit(amount);
        }

        public double getBalance() {
            return balance;
        }

        public String getAccountHolder() {
            return accountHolder;
        }

        @Override
        public String toString() {
            return String.format("BankAccount{holder='%s', balance=$%.2f}",
                accountHolder, balance);
        }
    }

    public static void main(String[] args) {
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
    }
}
