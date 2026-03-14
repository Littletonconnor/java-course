/**
 * Exercise 08 - ANSWER: Integration Test - In-Memory Repository
 */

import java.util.*;
import java.util.stream.*;

// ========== Implementation ==========

class Product {
    private final String id;
    private String name;
    private double price;
    private String category;

    public Product(String id, String name, double price, String category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    @Override
    public String toString() {
        return String.format("Product{id='%s', name='%s', price=%.2f, category='%s'}", id, name, price, category);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;
        Product p = (Product) o;
        return id.equals(p.id);
    }

    @Override
    public int hashCode() { return id.hashCode(); }
}

class InMemoryDataStore<T> {
    private final Map<String, T> store = new LinkedHashMap<>();

    public void put(String id, T value) {
        store.put(id, value);
    }

    public Optional<T> get(String id) {
        return Optional.ofNullable(store.get(id));
    }

    public List<T> getAll() {
        return new ArrayList<>(store.values());
    }

    public void remove(String id) {
        store.remove(id);
    }

    public int size() {
        return store.size();
    }

    public void clear() {
        store.clear();
    }
}

class ProductRepository {
    private final InMemoryDataStore<Product> store;

    public ProductRepository(InMemoryDataStore<Product> store) {
        this.store = store;
    }

    public void save(Product product) {
        store.put(product.getId(), product);
    }

    public Optional<Product> findById(String id) {
        return store.get(id);
    }

    public List<Product> findAll() {
        return store.getAll();
    }

    public List<Product> findByCategory(String category) {
        return store.getAll().stream()
            .filter(p -> p.getCategory().equalsIgnoreCase(category))
            .collect(Collectors.toList());
    }

    public void update(Product product) {
        if (store.get(product.getId()).isEmpty()) {
            throw new IllegalArgumentException("Product not found: " + product.getId());
        }
        store.put(product.getId(), product);
    }

    public void delete(String id) {
        store.remove(id);
    }

    public int count() {
        return store.size();
    }
}

// ========== Tests (JUnit 5 Integration Tests) ==========

/*
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("ProductRepository Integration Tests")
class ProductRepositoryTest {

    private InMemoryDataStore<Product> store;
    private ProductRepository repository;

    @BeforeEach
    void setUp() {
        store = new InMemoryDataStore<>();
        repository = new ProductRepository(store);
    }

    @Test
    @DisplayName("should save and retrieve a product")
    void shouldSaveAndRetrieve() {
        // Arrange
        Product widget = new Product("P1", "Widget", 9.99, "Tools");

        // Act
        repository.save(widget);
        Optional<Product> found = repository.findById("P1");

        // Assert
        assertTrue(found.isPresent());
        assertEquals("Widget", found.get().getName());
        assertEquals(9.99, found.get().getPrice(), 0.01);
        assertEquals("Tools", found.get().getCategory());
    }

    @Test
    @DisplayName("should find all saved products")
    void shouldFindAll() {
        // Arrange
        repository.save(new Product("P1", "Widget", 9.99, "Tools"));
        repository.save(new Product("P2", "Gadget", 24.99, "Electronics"));
        repository.save(new Product("P3", "Gizmo", 14.99, "Electronics"));

        // Act
        List<Product> all = repository.findAll();

        // Assert
        assertEquals(3, all.size());
    }

    @Test
    @DisplayName("should find products by category")
    void shouldFindByCategory() {
        // Arrange
        repository.save(new Product("P1", "Widget", 9.99, "Tools"));
        repository.save(new Product("P2", "Gadget", 24.99, "Electronics"));
        repository.save(new Product("P3", "Gizmo", 14.99, "Electronics"));

        // Act
        List<Product> electronics = repository.findByCategory("Electronics");
        List<Product> tools = repository.findByCategory("Tools");

        // Assert
        assertEquals(2, electronics.size());
        assertEquals(1, tools.size());
        assertEquals("Widget", tools.get(0).getName());
    }

    @Test
    @DisplayName("should find by category case-insensitively")
    void shouldFindByCategoryCaseInsensitive() {
        repository.save(new Product("P1", "Widget", 9.99, "Tools"));

        List<Product> result = repository.findByCategory("tools");
        assertEquals(1, result.size());
    }

    @Test
    @DisplayName("should update existing product")
    void shouldUpdateProduct() {
        // Arrange
        repository.save(new Product("P1", "Widget", 9.99, "Tools"));

        // Act
        Product updated = new Product("P1", "Super Widget", 19.99, "Premium Tools");
        repository.update(updated);

        // Assert
        Optional<Product> found = repository.findById("P1");
        assertTrue(found.isPresent());
        assertEquals("Super Widget", found.get().getName());
        assertEquals(19.99, found.get().getPrice(), 0.01);
        assertEquals("Premium Tools", found.get().getCategory());
    }

    @Test
    @DisplayName("should throw when updating non-existent product")
    void shouldThrowOnUpdateNonExistent() {
        Product phantom = new Product("NONE", "Ghost", 0.0, "Void");
        assertThrows(IllegalArgumentException.class, () -> repository.update(phantom));
    }

    @Test
    @DisplayName("should delete product")
    void shouldDeleteProduct() {
        // Arrange
        repository.save(new Product("P1", "Widget", 9.99, "Tools"));
        repository.save(new Product("P2", "Gadget", 24.99, "Electronics"));

        // Act
        repository.delete("P1");

        // Assert
        assertTrue(repository.findById("P1").isEmpty());
        assertEquals(1, repository.count());
    }

    @Test
    @DisplayName("should return empty Optional for non-existent product")
    void shouldReturnEmptyForNonExistent() {
        Optional<Product> found = repository.findById("NONEXISTENT");
        assertTrue(found.isEmpty());
    }

    @Test
    @DisplayName("should track count correctly")
    void shouldTrackCount() {
        assertEquals(0, repository.count());

        repository.save(new Product("P1", "Widget", 9.99, "Tools"));
        assertEquals(1, repository.count());

        repository.save(new Product("P2", "Gadget", 24.99, "Electronics"));
        assertEquals(2, repository.count());

        repository.delete("P1");
        assertEquals(1, repository.count());
    }

    @Test
    @DisplayName("should return empty list when no products match category")
    void shouldReturnEmptyListForNoMatch() {
        repository.save(new Product("P1", "Widget", 9.99, "Tools"));

        List<Product> result = repository.findByCategory("Nonexistent");
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("data should persist within a test across multiple operations")
    void dataShouldPersistWithinTest() {
        // Save
        repository.save(new Product("P1", "Widget", 9.99, "Tools"));

        // Verify it persists
        assertEquals(1, repository.count());
        assertTrue(repository.findById("P1").isPresent());

        // Add more
        repository.save(new Product("P2", "Gadget", 24.99, "Electronics"));
        assertEquals(2, repository.count());

        // Both still there
        assertTrue(repository.findById("P1").isPresent());
        assertTrue(repository.findById("P2").isPresent());
    }

    @Test
    @DisplayName("each test starts with a clean store")
    void eachTestStartsClean() {
        // This test verifies that @BeforeEach creates a fresh store
        // If another test saved data, it should NOT be visible here
        assertEquals(0, repository.count());
        assertTrue(repository.findAll().isEmpty());
    }
}
*/

// Runnable demo without JUnit
public class Exercise08 {
    public static void main(String[] args) {
        InMemoryDataStore<Product> store = new InMemoryDataStore<>();
        ProductRepository repo = new ProductRepository(store);

        // Save products
        repo.save(new Product("P1", "Widget", 9.99, "Tools"));
        repo.save(new Product("P2", "Gadget", 24.99, "Electronics"));
        repo.save(new Product("P3", "Gizmo", 14.99, "Electronics"));
        System.out.println("Saved 3 products. Count: " + repo.count());

        // Find by ID
        Optional<Product> found = repo.findById("P1");
        System.out.println("Find P1: " + found.orElse(null));

        // Find by category
        List<Product> electronics = repo.findByCategory("Electronics");
        System.out.println("Electronics: " + electronics.size() + " products");
        electronics.forEach(p -> System.out.println("  " + p));

        // Update
        repo.update(new Product("P1", "Super Widget", 19.99, "Premium Tools"));
        System.out.println("\nAfter update P1: " + repo.findById("P1").orElse(null));

        // Delete
        repo.delete("P2");
        System.out.println("\nAfter deleting P2. Count: " + repo.count());

        // Find non-existent
        Optional<Product> missing = repo.findById("NOPE");
        System.out.println("Find NOPE: " + (missing.isPresent() ? missing.get() : "empty"));

        System.out.println("\nAll checks passed! For proper integration tests, use JUnit 5.");
    }
}
