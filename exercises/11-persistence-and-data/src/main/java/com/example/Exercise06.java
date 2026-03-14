package com.example;

import java.sql.*;
import java.util.List;
import java.util.Optional;

/**
 * Exercise 6: Generic Repository
 *
 * Build a generic CrudRepository<T, ID> interface and a JDBC implementation
 * that can work with any entity type.
 *
 * TODO:
 * 1. Define the CrudRepository<T, ID> interface with standard CRUD methods
 * 2. Create a RowMapper<T> functional interface that maps a ResultSet row to an entity
 * 3. Implement AbstractJdbcRepository<T, ID> that provides generic JDBC operations
 * 4. Create a concrete ProductRepository extending the abstract class
 * 5. Test it with Product entities
 */
public class Exercise06 {

    // TODO: Define the generic CrudRepository interface
    // interface CrudRepository<T, ID> {
    //     Optional<T> findById(ID id);
    //     List<T> findAll();
    //     void save(T entity);
    //     void deleteById(ID id);
    //     long count();
    // }

    // TODO: Define a functional interface for mapping rows
    // @FunctionalInterface
    // interface RowMapper<T> {
    //     T mapRow(ResultSet rs) throws SQLException;
    // }

    // TODO: Create a Product class
    // record Product(long id, String name, double price) {}

    // TODO: Implement AbstractJdbcRepository that handles common JDBC boilerplate
    // abstract static class AbstractJdbcRepository<T, ID> implements CrudRepository<T, ID> {
    //     protected final Connection connection;
    //     protected final String tableName;
    //     protected final RowMapper<T> rowMapper;
    //
    //     protected AbstractJdbcRepository(Connection connection, String tableName, RowMapper<T> rowMapper) {
    //         this.connection = connection;
    //         this.tableName = tableName;
    //         this.rowMapper = rowMapper;
    //     }
    //
    //     @Override
    //     public List<T> findAll() {
    //         // Generic implementation: SELECT * FROM {tableName}
    //     }
    //
    //     @Override
    //     public long count() {
    //         // Generic implementation: SELECT COUNT(*) FROM {tableName}
    //     }
    //
    //     // findById, save, deleteById are entity-specific (different column names)
    //     // so they remain abstract or partially abstract
    // }

    // TODO: Implement ProductRepository extending AbstractJdbcRepository
    // static class ProductRepository extends AbstractJdbcRepository<Product, Long> {
    //     ProductRepository(Connection connection) {
    //         super(connection, "products", rs -> new Product(
    //             rs.getLong("id"),
    //             rs.getString("name"),
    //             rs.getDouble("price")
    //         ));
    //     }
    //     // Implement remaining abstract methods
    // }

    public static void main(String[] args) throws SQLException {
        String url = "jdbc:h2:mem:exercise06";

        try (Connection conn = DriverManager.getConnection(url, "sa", "")) {
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("CREATE TABLE products (" +
                        "id BIGINT PRIMARY KEY, " +
                        "name VARCHAR(100) NOT NULL, " +
                        "price DECIMAL(10,2) NOT NULL)");
            }

            // TODO: Uncomment after implementing the generic repository
            // ProductRepository repo = new ProductRepository(conn);
            //
            // repo.save(new Product(1, "Widget", 9.99));
            // repo.save(new Product(2, "Gadget", 24.99));
            // repo.save(new Product(3, "Doohickey", 49.99));
            //
            // System.out.println("Count: " + repo.count());
            // System.out.println("All products:");
            // repo.findAll().forEach(p -> System.out.println("  " + p));
            //
            // System.out.println("Find by ID 2: " + repo.findById(2L).orElse(null));
            //
            // repo.deleteById(1L);
            // System.out.println("After delete, count: " + repo.count());

            System.out.println("Exercise 6 - implement the generic repository above!");
        }
    }
}
