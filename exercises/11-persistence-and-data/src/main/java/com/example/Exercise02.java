package com.example;

import java.sql.*;

/**
 * Exercise 2: PreparedStatement
 *
 * Rewrite raw SQL queries to use PreparedStatement with parameters.
 * This prevents SQL injection attacks.
 *
 * TODO:
 * 1. Create the users table
 * 2. Implement insertUser() using PreparedStatement with ? parameters
 * 3. Implement findUserByName() using PreparedStatement
 * 4. Implement updateUserEmail() using PreparedStatement
 * 5. Demonstrate that SQL injection is prevented
 */
public class Exercise02 {

    /**
     * TODO: Insert a user using PreparedStatement.
     * Use ? placeholders and ps.setXxx() methods.
     */
    public static void insertUser(Connection conn, int id, String name, String email) throws SQLException {
        // WRONG way (vulnerable to SQL injection):
        // stmt.execute("INSERT INTO users VALUES (" + id + ", '" + name + "', '" + email + "')");

        // TODO: Rewrite using PreparedStatement
        // conn.prepareStatement("INSERT INTO users (id, name, email) VALUES (?, ?, ?)")
    }

    /**
     * TODO: Find a user by name using PreparedStatement.
     * Return the user's email, or null if not found.
     */
    public static String findUserByName(Connection conn, String name) throws SQLException {
        // TODO: Use PreparedStatement with a WHERE clause
        return null;
    }

    /**
     * TODO: Update a user's email using PreparedStatement.
     * Return the number of rows affected.
     */
    public static int updateUserEmail(Connection conn, String name, String newEmail) throws SQLException {
        // TODO: Use PreparedStatement with UPDATE ... SET ... WHERE
        return 0;
    }

    public static void main(String[] args) {
        String url = "jdbc:h2:mem:exercise02";

        try (Connection conn = DriverManager.getConnection(url, "sa", "")) {
            // Create table
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("CREATE TABLE users (id INT PRIMARY KEY, name VARCHAR(100), email VARCHAR(200))");
            }

            // Insert users
            insertUser(conn, 1, "Alice", "alice@example.com");
            insertUser(conn, 2, "Bob", "bob@example.com");
            insertUser(conn, 3, "Charlie", "charlie@example.com");

            // Find by name
            String email = findUserByName(conn, "Bob");
            System.out.println("Bob's email: " + email);

            // Update email
            int updated = updateUserEmail(conn, "Alice", "alice.new@example.com");
            System.out.println("Rows updated: " + updated);

            // Verify update
            String newEmail = findUserByName(conn, "Alice");
            System.out.println("Alice's new email: " + newEmail);

            // Try SQL injection -- should safely find nothing, not drop tables
            String malicious = "'; DROP TABLE users; --";
            String result = findUserByName(conn, malicious);
            System.out.println("SQL injection result (should be null): " + result);

            // Verify table still exists
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM users")) {
                rs.next();
                System.out.println("Users still in table: " + rs.getInt(1));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
