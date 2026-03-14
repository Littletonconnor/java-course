package com.example;

import java.math.BigDecimal;
import java.sql.*;

public class Exercise04 {

    public static boolean transfer(Connection conn, long fromAccountId, long toAccountId,
                                   BigDecimal amount) throws SQLException {
        boolean originalAutoCommit = conn.getAutoCommit();
        conn.setAutoCommit(false);

        try {
            // Check source account has sufficient funds
            BigDecimal sourceBalance = getBalance(conn, fromAccountId);
            if (sourceBalance.compareTo(amount) < 0) {
                conn.rollback();
                return false;
            }

            // Debit source account
            try (PreparedStatement debit = conn.prepareStatement(
                    "UPDATE accounts SET balance = balance - ? WHERE id = ?")) {
                debit.setBigDecimal(1, amount);
                debit.setLong(2, fromAccountId);
                int rows = debit.executeUpdate();
                if (rows != 1) {
                    conn.rollback();
                    throw new SQLException("Debit affected " + rows + " rows, expected 1");
                }
            }

            // Credit destination account
            try (PreparedStatement credit = conn.prepareStatement(
                    "UPDATE accounts SET balance = balance + ? WHERE id = ?")) {
                credit.setBigDecimal(1, amount);
                credit.setLong(2, toAccountId);
                int rows = credit.executeUpdate();
                if (rows != 1) {
                    conn.rollback();
                    throw new SQLException("Credit affected " + rows + " rows, expected 1");
                }
            }

            conn.commit();
            return true;

        } catch (SQLException e) {
            conn.rollback();
            throw e;
        } finally {
            conn.setAutoCommit(originalAutoCommit);
        }
    }

    public static BigDecimal getBalance(Connection conn, long accountId) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(
                "SELECT balance FROM accounts WHERE id = ?")) {
            ps.setLong(1, accountId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getBigDecimal("balance");
                }
                throw new SQLException("Account not found: " + accountId);
            }
        }
    }

    public static void main(String[] args) throws SQLException {
        String url = "jdbc:h2:mem:exercise04";

        try (Connection conn = DriverManager.getConnection(url, "sa", "")) {
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("CREATE TABLE accounts (" +
                        "id BIGINT PRIMARY KEY, " +
                        "owner VARCHAR(100), " +
                        "balance DECIMAL(10,2) NOT NULL, " +
                        "CHECK (balance >= 0))");
                stmt.execute("INSERT INTO accounts VALUES (1, 'Alice', 1000.00)");
                stmt.execute("INSERT INTO accounts VALUES (2, 'Bob', 500.00)");
                stmt.execute("INSERT INTO accounts VALUES (3, 'Charlie', 250.00)");
            }

            System.out.println("=== Initial balances ===");
            System.out.println("Alice: $" + getBalance(conn, 1));
            System.out.println("Bob: $" + getBalance(conn, 2));
            System.out.println("Charlie: $" + getBalance(conn, 3));

            System.out.println("\n=== Transfer $200 from Alice to Bob ===");
            boolean success = transfer(conn, 1, 2, new BigDecimal("200.00"));
            System.out.println("Transfer succeeded: " + success);
            System.out.println("Alice: $" + getBalance(conn, 1));
            System.out.println("Bob: $" + getBalance(conn, 2));

            System.out.println("\n=== Transfer $5000 from Charlie to Alice (should fail) ===");
            success = transfer(conn, 3, 1, new BigDecimal("5000.00"));
            System.out.println("Transfer succeeded: " + success);
            System.out.println("Charlie: $" + getBalance(conn, 3));
            System.out.println("Alice: $" + getBalance(conn, 1));
        }
    }
}
