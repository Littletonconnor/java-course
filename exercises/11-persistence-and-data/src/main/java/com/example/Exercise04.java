package com.example;

import java.math.BigDecimal;
import java.sql.*;

/**
 * Exercise 4: Transactions
 *
 * Implement a money transfer between accounts that uses transactions.
 * If anything goes wrong, the entire transfer is rolled back.
 *
 * TODO:
 * 1. Implement transfer() that debits one account and credits another in a single transaction
 * 2. Implement getBalance() to check an account's balance
 * 3. Handle the case where the source account has insufficient funds
 * 4. Ensure rollback on any failure (the database should never be in an inconsistent state)
 * 5. Test with a scenario that should succeed and one that should fail
 */
public class Exercise04 {

    /**
     * TODO: Transfer money from one account to another.
     *
     * Steps:
     * 1. Disable auto-commit (starts a transaction)
     * 2. Check that the source account has sufficient balance
     * 3. Debit the source account (subtract amount)
     * 4. Credit the destination account (add amount)
     * 5. Commit the transaction
     * 6. On any failure, rollback and re-throw
     *
     * @return true if transfer succeeded, false if insufficient funds
     */
    public static boolean transfer(Connection conn, long fromAccountId, long toAccountId,
                                   BigDecimal amount) throws SQLException {
        // TODO: Implement transaction-safe money transfer
        return false;
    }

    /**
     * TODO: Get the balance of an account.
     */
    public static BigDecimal getBalance(Connection conn, long accountId) throws SQLException {
        // TODO: SELECT balance FROM accounts WHERE id = ?
        return BigDecimal.ZERO;
    }

    public static void main(String[] args) throws SQLException {
        String url = "jdbc:h2:mem:exercise04";

        try (Connection conn = DriverManager.getConnection(url, "sa", "")) {
            // Setup: create accounts table and insert test data
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("CREATE TABLE accounts (" +
                        "id BIGINT PRIMARY KEY, " +
                        "owner VARCHAR(100), " +
                        "balance DECIMAL(10,2) NOT NULL, " +
                        "CHECK (balance >= 0)" +  // Prevent negative balances
                        ")");
                stmt.execute("INSERT INTO accounts VALUES (1, 'Alice', 1000.00)");
                stmt.execute("INSERT INTO accounts VALUES (2, 'Bob', 500.00)");
                stmt.execute("INSERT INTO accounts VALUES (3, 'Charlie', 250.00)");
            }

            System.out.println("=== Initial balances ===");
            System.out.println("Alice: $" + getBalance(conn, 1));
            System.out.println("Bob: $" + getBalance(conn, 2));
            System.out.println("Charlie: $" + getBalance(conn, 3));

            // Test 1: Successful transfer
            System.out.println("\n=== Transfer $200 from Alice to Bob ===");
            boolean success = transfer(conn, 1, 2, new BigDecimal("200.00"));
            System.out.println("Transfer succeeded: " + success);
            System.out.println("Alice: $" + getBalance(conn, 1));
            System.out.println("Bob: $" + getBalance(conn, 2));

            // Test 2: Transfer that should fail (insufficient funds)
            System.out.println("\n=== Transfer $5000 from Charlie to Alice (should fail) ===");
            success = transfer(conn, 3, 1, new BigDecimal("5000.00"));
            System.out.println("Transfer succeeded: " + success);
            System.out.println("Charlie: $" + getBalance(conn, 3));
            System.out.println("Alice: $" + getBalance(conn, 1));
        }
    }
}
