/**
 * Exercise 08 - Integration Test: In-Memory Repository
 *
 * Test a repository that reads/writes to an in-memory data store.
 * This is an integration test because it tests the repository working
 * with a real (though in-memory) data store.
 *
 * Create:
 * - Product class: id, name, price, category
 * - InMemoryDataStore: a simple key-value store backed by a Map
 * - ProductRepository: uses InMemoryDataStore for CRUD operations
 *     - save(Product product): stores product
 *     - findById(String id): returns Optional<Product>
 *     - findAll(): returns List<Product>
 *     - findByCategory(String category): returns products in that category
 *     - update(Product product): updates existing product
 *     - delete(String id): removes product
 *     - count(): returns number of products
 *
 * Write integration tests that verify:
 * - Save and retrieve a product
 * - Save multiple products and find all
 * - Find by category filters correctly
 * - Update modifies existing product
 * - Delete removes product
 * - Finding non-existent product returns empty Optional
 * - Count reflects actual number of products
 * - Data persists within a test (store is shared between calls)
 * - Each test starts with a clean store (@BeforeEach)
 */

// TODO: Create Product class/record

// TODO: Create InMemoryDataStore<T> class
//   - void put(String id, T value)
//   - Optional<T> get(String id)
//   - List<T> getAll()
//   - void remove(String id)
//   - int size()
//   - void clear()

// TODO: Create ProductRepository
//   - Constructor takes InMemoryDataStore<Product>
//   - Implement CRUD methods listed above

// TODO: Write ProductRepositoryTest (integration test):
//
// class ProductRepositoryTest {
//     private InMemoryDataStore<Product> store;
//     private ProductRepository repository;
//
//     @BeforeEach
//     void setUp() {
//         store = new InMemoryDataStore<>();
//         repository = new ProductRepository(store);
//     }
//
//     @Test void shouldSaveAndRetrieveProduct() { ... }
//     @Test void shouldFindAllProducts() { ... }
//     @Test void shouldFindByCategory() { ... }
//     @Test void shouldUpdateProduct() { ... }
//     @Test void shouldDeleteProduct() { ... }
//     @Test void shouldReturnEmptyForNonExistent() { ... }
//     @Test void shouldTrackCount() { ... }
// }

public class Exercise08 {
    public static void main(String[] args) {
        System.out.println("This exercise requires JUnit 5 on the classpath.");
        System.out.println("Implement ProductRepository and integration tests.");
    }
}
