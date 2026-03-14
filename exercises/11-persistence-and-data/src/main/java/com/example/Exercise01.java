package com.example;

import java.sql.*;

/**
 * Exercise 1: JDBC Basics
 *
 * Connect to an H2 in-memory database, create a table, insert data, and query it.
 *
 * TODO:
 * 1. Get a connection to an H2 in-memory database (URL: "jdbc:h2:mem:exercise01")
 * 2. Create a "products" table with columns: id (INT PRIMARY KEY), name (VARCHAR(100)), price (DECIMAL(10,2))
 * 3. Insert three products
 * 4. Query all products and print them
 * 5. Query products where price > 20.00 and print them
 * 6. Close all resources properly using try-with-resources
 */
public class Exercise01 {

    public static void main(String[] args) {
        String url = "jdbc:h2:mem:exercise01";
        String user = "sa";
        String password = "";

        // TODO: Connect to the database and create the products table
        // Hint: Use DriverManager.getConnection(url, user, password)
        // Hint: Use try-with-resources for Connection and Statement

        // TODO: Insert products
        // ("Widget", 9.99), ("Gadget", 24.99), ("Doohickey", 49.99)

        // TODO: Query and print all products
        // Hint: Use stmt.executeQuery("SELECT * FROM products")
        // Hint: Use rs.next() to iterate, rs.getInt("id"), rs.getString("name"), rs.getBigDecimal("price")

        // TODO: Query products where price > 20.00 and print them

        System.out.println("Exercise 1 complete!");
    }
}
