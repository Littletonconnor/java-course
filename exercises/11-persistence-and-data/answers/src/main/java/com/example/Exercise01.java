package com.example;

import java.sql.*;

public class Exercise01 {

    public static void main(String[] args) {
        String url = "jdbc:h2:mem:exercise01";
        String user = "sa";
        String password = "";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement()) {

            // Create the products table
            stmt.execute("CREATE TABLE products (" +
                    "id INT PRIMARY KEY, " +
                    "name VARCHAR(100), " +
                    "price DECIMAL(10,2))");

            // Insert products
            stmt.execute("INSERT INTO products VALUES (1, 'Widget', 9.99)");
            stmt.execute("INSERT INTO products VALUES (2, 'Gadget', 24.99)");
            stmt.execute("INSERT INTO products VALUES (3, 'Doohickey', 49.99)");

            // Query and print all products
            System.out.println("=== All Products ===");
            try (ResultSet rs = stmt.executeQuery("SELECT * FROM products")) {
                while (rs.next()) {
                    System.out.printf("ID: %d, Name: %s, Price: $%.2f%n",
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getBigDecimal("price"));
                }
            }

            // Query products where price > 20.00
            System.out.println("\n=== Products over $20 ===");
            try (ResultSet rs = stmt.executeQuery("SELECT * FROM products WHERE price > 20.00")) {
                while (rs.next()) {
                    System.out.printf("ID: %d, Name: %s, Price: $%.2f%n",
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getBigDecimal("price"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        System.out.println("\nExercise 1 complete!");
    }
}
