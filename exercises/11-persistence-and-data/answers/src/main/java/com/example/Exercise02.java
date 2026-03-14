package com.example;

import java.sql.*;

public class Exercise02 {

    public static void insertUser(Connection conn, int id, String name, String email) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO users (id, name, email) VALUES (?, ?, ?)")) {
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, email);
            ps.executeUpdate();
        }
    }

    public static String findUserByName(Connection conn, String name) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(
                "SELECT email FROM users WHERE name = ?")) {
            ps.setString(1, name);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("email");
                }
                return null;
            }
        }
    }

    public static int updateUserEmail(Connection conn, String name, String newEmail) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(
                "UPDATE users SET email = ? WHERE name = ?")) {
            ps.setString(1, newEmail);
            ps.setString(2, name);
            return ps.executeUpdate();
        }
    }

    public static void main(String[] args) {
        String url = "jdbc:h2:mem:exercise02";

        try (Connection conn = DriverManager.getConnection(url, "sa", "")) {
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("CREATE TABLE users (id INT PRIMARY KEY, name VARCHAR(100), email VARCHAR(200))");
            }

            insertUser(conn, 1, "Alice", "alice@example.com");
            insertUser(conn, 2, "Bob", "bob@example.com");
            insertUser(conn, 3, "Charlie", "charlie@example.com");

            String email = findUserByName(conn, "Bob");
            System.out.println("Bob's email: " + email);

            int updated = updateUserEmail(conn, "Alice", "alice.new@example.com");
            System.out.println("Rows updated: " + updated);

            String newEmail = findUserByName(conn, "Alice");
            System.out.println("Alice's new email: " + newEmail);

            // SQL injection attempt -- safely returns null
            String malicious = "'; DROP TABLE users; --";
            String result = findUserByName(conn, malicious);
            System.out.println("SQL injection result (should be null): " + result);

            // Table still exists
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
