/**
 * Exercise 02 - ANSWER: Testing Exceptions - BankAccount
 */

// ========== Implementation ==========

class InsufficientFundsException extends RuntimeException {
    private final double requested;
    private final double available;

    public InsufficientFundsException(double requested, double available) {
        super(String.format("Insufficient funds: requested $%.2f, available $%.2f", requested, available));
        this.requested = requested;
        this.available = available;
    }

    public double getRequested() { return requested; }
    public double getAvailable() { return available; }
}

class BankAccount {
    private final String accountId;
    private double balance;

    public BankAccount(String accountId, double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
        this.accountId = accountId;
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive, got: " + amount);
        }
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive, got: " + amount);
        }
        if (amount > balance) {
            throw new InsufficientFundsException(amount, balance);
        }
        balance -= amount;
    }

    public void transfer(BankAccount target, double amount) {
        if (target == null) {
            throw new IllegalArgumentException("Target account cannot be null");
        }
        withdraw(amount);
        target.deposit(amount);
    }

    public double getBalance() { return balance; }
    public String getAccountId() { return accountId; }
}

// ========== Tests (JUnit 5) ==========

/*
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("BankAccount")
class BankAccountTest {

    private BankAccount account;

    @BeforeEach
    void setUp() {
        account = new BankAccount("ACC-001", 100.00);
    }

    // ===== Deposit Tests =====

    @Test
    @DisplayName("deposit with negative amount should throw IllegalArgumentException")
    void deposit_withNegativeAmount_throwsException() {
        IllegalArgumentException ex = assertThrows(
            IllegalArgumentException.class,
            () -> account.deposit(-50.00)
        );
        assertTrue(ex.getMessage().contains("-50"));
    }

    @Test
    @DisplayName("deposit with zero should throw IllegalArgumentException")
    void deposit_withZero_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> account.deposit(0));
    }

    @Test
    @DisplayName("successful deposit should increase balance")
    void deposit_withPositiveAmount_increasesBalance() {
        assertDoesNotThrow(() -> account.deposit(50.00));
        assertEquals(150.00, account.getBalance(), 0.01);
    }

    // ===== Withdraw Tests =====

    @Test
    @DisplayName("withdraw more than balance should throw InsufficientFundsException")
    void withdraw_moreThanBalance_throwsInsufficientFunds() {
        InsufficientFundsException ex = assertThrows(
            InsufficientFundsException.class,
            () -> account.withdraw(200.00)
        );
        assertEquals(200.00, ex.getRequested(), 0.01);
        assertEquals(100.00, ex.getAvailable(), 0.01);
    }

    @Test
    @DisplayName("withdraw with negative amount should throw IllegalArgumentException")
    void withdraw_negativeAmount_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(-10.00));
    }

    @Test
    @DisplayName("successful withdraw should decrease balance")
    void withdraw_validAmount_decreasesBalance() {
        assertDoesNotThrow(() -> account.withdraw(30.00));
        assertEquals(70.00, account.getBalance(), 0.01);
    }

    @Test
    @DisplayName("withdraw exact balance should leave zero")
    void withdraw_exactBalance_leavesZero() {
        account.withdraw(100.00);
        assertEquals(0.0, account.getBalance(), 0.01);
    }

    // ===== Transfer Tests =====

    @Test
    @DisplayName("transfer to null account should throw IllegalArgumentException")
    void transfer_toNullAccount_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> account.transfer(null, 50.00));
    }

    @Test
    @DisplayName("successful transfer should update both accounts")
    void transfer_validAmount_updatesBothAccounts() {
        BankAccount target = new BankAccount("ACC-002", 50.00);
        account.transfer(target, 30.00);
        assertEquals(70.00, account.getBalance(), 0.01);
        assertEquals(80.00, target.getBalance(), 0.01);
    }

    @Test
    @DisplayName("transfer more than balance should throw InsufficientFundsException")
    void transfer_moreThanBalance_throwsInsufficientFunds() {
        BankAccount target = new BankAccount("ACC-002", 0.00);
        assertThrows(InsufficientFundsException.class, () -> account.transfer(target, 200.00));
        // Target should be unchanged on failure
        assertEquals(0.00, target.getBalance(), 0.01);
    }

    // ===== Exception Message Tests =====

    @Test
    @DisplayName("InsufficientFundsException message should contain amounts")
    void exceptionMessage_containsAmountAndBalance() {
        InsufficientFundsException ex = assertThrows(
            InsufficientFundsException.class,
            () -> account.withdraw(500.00)
        );
        String message = ex.getMessage();
        assertTrue(message.contains("500.00"), "Should contain requested amount");
        assertTrue(message.contains("100.00"), "Should contain available balance");
    }
}
*/

// Runnable demo without JUnit
public class Exercise02 {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("ACC-001", 100.00);

        // Test deposit
        account.deposit(50.00);
        System.out.println("After deposit $50: $" + account.getBalance());

        // Test withdraw
        account.withdraw(30.00);
        System.out.println("After withdraw $30: $" + account.getBalance());

        // Test negative deposit
        try {
            account.deposit(-10.00);
        } catch (IllegalArgumentException e) {
            System.out.println("Negative deposit caught: " + e.getMessage());
        }

        // Test insufficient funds
        try {
            account.withdraw(500.00);
        } catch (InsufficientFundsException e) {
            System.out.println("Insufficient funds caught: " + e.getMessage());
        }

        // Test transfer
        BankAccount target = new BankAccount("ACC-002", 0.00);
        account.transfer(target, 20.00);
        System.out.println("After transfer $20: source=$" + account.getBalance() +
            ", target=$" + target.getBalance());

        // Test null transfer
        try {
            account.transfer(null, 10.00);
        } catch (IllegalArgumentException e) {
            System.out.println("Null transfer caught: " + e.getMessage());
        }

        System.out.println("\nAll manual checks passed!");
    }
}
