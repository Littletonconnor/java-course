package com.example;

import com.example.model.User;
import com.example.repository.UserRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Exercise 3: Repository Pattern
 *
 * Implement the UserRepository interface using JDBC.
 * This separates data access logic from business logic.
 *
 * TODO:
 * 1. Implement JdbcUserRepository (the inner class below) that implements UserRepository
 * 2. Implement each method using PreparedStatement
 * 3. Handle SQL exceptions by wrapping them in RuntimeException
 * 4. Use the mapRow() helper to convert ResultSet rows to User objects
 */
public class Exercise03 {

    /**
     * TODO: Implement this class.
     * Each method should use PreparedStatement for safe SQL execution.
     */
    static class JdbcUserRepository implements UserRepository {
        private final Connection connection;

        JdbcUserRepository(Connection connection) {
            this.connection = connection;
        }

        @Override
        public Optional<User> findById(long id) {
            // TODO: SELECT * FROM users WHERE id = ?
            return Optional.empty();
        }

        @Override
        public List<User> findAll() {
            // TODO: SELECT * FROM users
            return List.of();
        }

        @Override
        public List<User> findByNameLike(String namePattern) {
            // TODO: SELECT * FROM users WHERE name LIKE ?
            return List.of();
        }

        @Override
        public void save(User user) {
            // TODO: INSERT INTO users (id, name, email) VALUES (?, ?, ?)
        }

        @Override
        public void update(User user) {
            // TODO: UPDATE users SET name = ?, email = ? WHERE id = ?
        }

        @Override
        public void deleteById(long id) {
            // TODO: DELETE FROM users WHERE id = ?
        }

        private User mapRow(ResultSet rs) throws SQLException {
            return new User(
                rs.getLong("id"),
                rs.getString("name"),
                rs.getString("email")
            );
        }
    }

    public static void main(String[] args) throws SQLException {
        String url = "jdbc:h2:mem:exercise03";

        try (Connection conn = DriverManager.getConnection(url, "sa", "")) {
            // Create table
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("CREATE TABLE users (id BIGINT PRIMARY KEY, name VARCHAR(100), email VARCHAR(200))");
            }

            UserRepository repo = new JdbcUserRepository(conn);

            // Test save
            repo.save(new User(1, "Alice", "alice@example.com"));
            repo.save(new User(2, "Bob", "bob@example.com"));
            repo.save(new User(3, "Anna", "anna@example.com"));

            // Test findById
            Optional<User> alice = repo.findById(1);
            System.out.println("Find by ID 1: " + alice.orElse(null));

            Optional<User> missing = repo.findById(999);
            System.out.println("Find by ID 999: " + missing.orElse(null));

            // Test findAll
            List<User> all = repo.findAll();
            System.out.println("All users (" + all.size() + "):");
            all.forEach(u -> System.out.println("  " + u));

            // Test findByNameLike
            List<User> aNames = repo.findByNameLike("A%");
            System.out.println("Names starting with A (" + aNames.size() + "):");
            aNames.forEach(u -> System.out.println("  " + u));

            // Test update
            repo.update(new User(1, "Alice Smith", "alice.smith@example.com"));
            System.out.println("After update: " + repo.findById(1).orElse(null));

            // Test delete
            repo.deleteById(2);
            System.out.println("After deleting Bob, all users (" + repo.findAll().size() + "):");
            repo.findAll().forEach(u -> System.out.println("  " + u));
        }
    }
}
