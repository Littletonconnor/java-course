package com.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Exercise06 {

    // Generic CrudRepository interface
    interface CrudRepository<T, ID> {
        Optional<T> findById(ID id);
        List<T> findAll();
        void save(T entity);
        void deleteById(ID id);
        long count();
    }

    // Functional interface for mapping ResultSet rows to entities
    @FunctionalInterface
    interface RowMapper<T> {
        T mapRow(ResultSet rs) throws SQLException;
    }

    // Simple Product record
    record Product(long id, String name, double price) {}

    // Abstract base class with common JDBC logic
    abstract static class AbstractJdbcRepository<T, ID> implements CrudRepository<T, ID> {
        protected final Connection connection;
        protected final String tableName;
        protected final RowMapper<T> rowMapper;

        protected AbstractJdbcRepository(Connection connection, String tableName, RowMapper<T> rowMapper) {
            this.connection = connection;
            this.tableName = tableName;
            this.rowMapper = rowMapper;
        }

        @Override
        public List<T> findAll() {
            String sql = "SELECT * FROM " + tableName;
            try (PreparedStatement ps = connection.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                List<T> results = new ArrayList<>();
                while (rs.next()) {
                    results.add(rowMapper.mapRow(rs));
                }
                return results;
            } catch (SQLException e) {
                throw new RuntimeException("Failed to find all in " + tableName, e);
            }
        }

        @Override
        public long count() {
            String sql = "SELECT COUNT(*) FROM " + tableName;
            try (PreparedStatement ps = connection.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getLong(1);
            } catch (SQLException e) {
                throw new RuntimeException("Failed to count " + tableName, e);
            }
        }
    }

    // Concrete ProductRepository
    static class ProductRepository extends AbstractJdbcRepository<Product, Long> {

        ProductRepository(Connection connection) {
            super(connection, "products", rs -> new Product(
                    rs.getLong("id"),
                    rs.getString("name"),
                    rs.getDouble("price")
            ));
        }

        @Override
        public Optional<Product> findById(Long id) {
            try (PreparedStatement ps = connection.prepareStatement(
                    "SELECT * FROM products WHERE id = ?")) {
                ps.setLong(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return Optional.of(rowMapper.mapRow(rs));
                    }
                    return Optional.empty();
                }
            } catch (SQLException e) {
                throw new RuntimeException("Failed to find product by id: " + id, e);
            }
        }

        @Override
        public void save(Product product) {
            try (PreparedStatement ps = connection.prepareStatement(
                    "MERGE INTO products (id, name, price) VALUES (?, ?, ?)")) {
                ps.setLong(1, product.id());
                ps.setString(2, product.name());
                ps.setDouble(3, product.price());
                ps.executeUpdate();
            } catch (SQLException e) {
                throw new RuntimeException("Failed to save product: " + product, e);
            }
        }

        @Override
        public void deleteById(Long id) {
            try (PreparedStatement ps = connection.prepareStatement(
                    "DELETE FROM products WHERE id = ?")) {
                ps.setLong(1, id);
                ps.executeUpdate();
            } catch (SQLException e) {
                throw new RuntimeException("Failed to delete product by id: " + id, e);
            }
        }
    }

    public static void main(String[] args) throws SQLException {
        String url = "jdbc:h2:mem:exercise06";

        try (Connection conn = DriverManager.getConnection(url, "sa", "")) {
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("CREATE TABLE products (" +
                        "id BIGINT PRIMARY KEY, " +
                        "name VARCHAR(100) NOT NULL, " +
                        "price DECIMAL(10,2) NOT NULL)");
            }

            ProductRepository repo = new ProductRepository(conn);

            repo.save(new Product(1, "Widget", 9.99));
            repo.save(new Product(2, "Gadget", 24.99));
            repo.save(new Product(3, "Doohickey", 49.99));

            System.out.println("Count: " + repo.count());
            System.out.println("All products:");
            repo.findAll().forEach(p -> System.out.println("  " + p));

            System.out.println("Find by ID 2: " + repo.findById(2L).orElse(null));

            repo.deleteById(1L);
            System.out.println("After delete, count: " + repo.count());
            System.out.println("Remaining products:");
            repo.findAll().forEach(p -> System.out.println("  " + p));
        }
    }
}
