package com.example;

import com.example.model.User;
import com.example.repository.UserRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Exercise03 {

    static class JdbcUserRepository implements UserRepository {
        private final Connection connection;

        JdbcUserRepository(Connection connection) {
            this.connection = connection;
        }

        @Override
        public Optional<User> findById(long id) {
            try (PreparedStatement ps = connection.prepareStatement(
                    "SELECT id, name, email FROM users WHERE id = ?")) {
                ps.setLong(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return Optional.of(mapRow(rs));
                    }
                    return Optional.empty();
                }
            } catch (SQLException e) {
                throw new RuntimeException("Failed to find user by id: " + id, e);
            }
        }

        @Override
        public List<User> findAll() {
            try (PreparedStatement ps = connection.prepareStatement(
                    "SELECT id, name, email FROM users");
                 ResultSet rs = ps.executeQuery()) {
                List<User> users = new ArrayList<>();
                while (rs.next()) {
                    users.add(mapRow(rs));
                }
                return users;
            } catch (SQLException e) {
                throw new RuntimeException("Failed to find all users", e);
            }
        }

        @Override
        public List<User> findByNameLike(String namePattern) {
            try (PreparedStatement ps = connection.prepareStatement(
                    "SELECT id, name, email FROM users WHERE name LIKE ?")) {
                ps.setString(1, namePattern);
                try (ResultSet rs = ps.executeQuery()) {
                    List<User> users = new ArrayList<>();
                    while (rs.next()) {
                        users.add(mapRow(rs));
                    }
                    return users;
                }
            } catch (SQLException e) {
                throw new RuntimeException("Failed to find users by name pattern: " + namePattern, e);
            }
        }

        @Override
        public void save(User user) {
            try (PreparedStatement ps = connection.prepareStatement(
                    "INSERT INTO users (id, name, email) VALUES (?, ?, ?)")) {
                ps.setLong(1, user.getId());
                ps.setString(2, user.getName());
                ps.setString(3, user.getEmail());
                ps.executeUpdate();
            } catch (SQLException e) {
                throw new RuntimeException("Failed to save user: " + user, e);
            }
        }

        @Override
        public void update(User user) {
            try (PreparedStatement ps = connection.prepareStatement(
                    "UPDATE users SET name = ?, email = ? WHERE id = ?")) {
                ps.setString(1, user.getName());
                ps.setString(2, user.getEmail());
                ps.setLong(3, user.getId());
                ps.executeUpdate();
            } catch (SQLException e) {
                throw new RuntimeException("Failed to update user: " + user, e);
            }
        }

        @Override
        public void deleteById(long id) {
            try (PreparedStatement ps = connection.prepareStatement(
                    "DELETE FROM users WHERE id = ?")) {
                ps.setLong(1, id);
                ps.executeUpdate();
            } catch (SQLException e) {
                throw new RuntimeException("Failed to delete user by id: " + id, e);
            }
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
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("CREATE TABLE users (id BIGINT PRIMARY KEY, name VARCHAR(100), email VARCHAR(200))");
            }

            UserRepository repo = new JdbcUserRepository(conn);

            repo.save(new User(1, "Alice", "alice@example.com"));
            repo.save(new User(2, "Bob", "bob@example.com"));
            repo.save(new User(3, "Anna", "anna@example.com"));

            Optional<User> alice = repo.findById(1);
            System.out.println("Find by ID 1: " + alice.orElse(null));

            Optional<User> missing = repo.findById(999);
            System.out.println("Find by ID 999: " + missing.orElse(null));

            List<User> all = repo.findAll();
            System.out.println("All users (" + all.size() + "):");
            all.forEach(u -> System.out.println("  " + u));

            List<User> aNames = repo.findByNameLike("A%");
            System.out.println("Names starting with A (" + aNames.size() + "):");
            aNames.forEach(u -> System.out.println("  " + u));

            repo.update(new User(1, "Alice Smith", "alice.smith@example.com"));
            System.out.println("After update: " + repo.findById(1).orElse(null));

            repo.deleteById(2);
            System.out.println("After deleting Bob, all users (" + repo.findAll().size() + "):");
            repo.findAll().forEach(u -> System.out.println("  " + u));
        }
    }
}
