import java.util.concurrent.*;
import java.util.function.Function;

/**
 * Exercise 06 - Thread-Safe Cache
 *
 * Build a simple cache using ConcurrentHashMap with expiration support.
 *
 * Learning objectives:
 * - ConcurrentHashMap and its atomic operations
 * - computeIfAbsent() for lazy initialization
 * - Implementing cache expiration
 * - Designing thread-safe data structures
 */
public class Exercise06 {

    // ========================================================================
    // TODO: Create a CacheEntry<V> class to hold cached values with timestamps
    //
    // Fields:
    // - V value (the cached value)
    // - long createdAt (System.currentTimeMillis() when created)
    //
    // Methods:
    // - V getValue()
    // - boolean isExpired(long ttlMillis)
    //   Returns true if (currentTime - createdAt) > ttlMillis
    // ========================================================================


    // ========================================================================
    // TODO: Create an ExpiringCache<K, V> class
    //
    // Fields:
    // - ConcurrentHashMap<K, CacheEntry<V>> store
    // - long ttlMillis (time-to-live for entries)
    //
    // Constructor:
    // - ExpiringCache(long ttlMillis)
    //
    // Methods:
    //
    // 1. V get(K key)
    //    - Look up the key in the store
    //    - If not found, return null
    //    - If found but expired, remove it and return null
    //    - If found and not expired, return the value
    //
    // 2. void put(K key, V value)
    //    - Create a new CacheEntry with the value and current time
    //    - Put it in the store
    //
    // 3. V getOrCompute(K key, Function<K, V> computeFunction)
    //    - If the key exists and is not expired, return the cached value
    //    - Otherwise, call computeFunction to compute the value,
    //      store it in the cache, and return it
    //    - This should be thread-safe: if two threads call this simultaneously
    //      with the same key, the compute function should only run once
    //    - Hint: ConcurrentHashMap.compute() can help
    //
    // 4. int size()
    //    - Return the number of entries (including possibly expired ones)
    //
    // 5. void cleanup()
    //    - Remove all expired entries
    //    - Hint: Use entrySet().removeIf()
    //
    // 6. void clear()
    //    - Remove all entries
    // ========================================================================


    /**
     * Simulates an expensive computation.
     */
    public static String expensiveComputation(String key) {
        System.out.println("  Computing value for key: " + key
            + " [Thread: " + Thread.currentThread().getName() + "]");
        try {
            Thread.sleep(500); // Simulate expensive work
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return "Value-for-" + key + "-at-" + System.currentTimeMillis();
    }

    public static void main(String[] args) throws InterruptedException {
        // TODO: Uncomment these tests once you've created the cache classes

        /*
        System.out.println("=== Basic Cache Operations ===");
        ExpiringCache<String, String> cache = new ExpiringCache<>(2000); // 2 second TTL

        // Put and get
        cache.put("name", "Alice");
        cache.put("city", "Springfield");
        System.out.println("name = " + cache.get("name"));
        System.out.println("city = " + cache.get("city"));
        System.out.println("missing = " + cache.get("missing"));
        System.out.println("Size: " + cache.size());

        // Test expiration
        System.out.println("\n=== Expiration Test ===");
        ExpiringCache<String, String> shortCache = new ExpiringCache<>(500); // 0.5 second TTL
        shortCache.put("temp", "I will expire soon");
        System.out.println("Before expiry: " + shortCache.get("temp"));

        Thread.sleep(600); // Wait for expiration
        System.out.println("After expiry:  " + shortCache.get("temp"));

        // Test getOrCompute
        System.out.println("\n=== getOrCompute (single thread) ===");
        ExpiringCache<String, String> computeCache = new ExpiringCache<>(5000);

        String val1 = computeCache.getOrCompute("key1", Exercise06::expensiveComputation);
        System.out.println("First call:  " + val1);

        String val2 = computeCache.getOrCompute("key1", Exercise06::expensiveComputation);
        System.out.println("Second call: " + val2 + " (should be cached, no computation)");

        // Test concurrent access
        System.out.println("\n=== Concurrent getOrCompute ===");
        ExpiringCache<String, String> concurrentCache = new ExpiringCache<>(5000);
        ExecutorService executor = Executors.newFixedThreadPool(5);

        // Five threads all try to compute the same key simultaneously
        CountDownLatch latch = new CountDownLatch(1);
        for (int i = 0; i < 5; i++) {
            executor.submit(() -> {
                try {
                    latch.await(); // All threads start at the same time
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                String value = concurrentCache.getOrCompute("shared-key",
                    Exercise06::expensiveComputation);
                System.out.println("  Got: " + value
                    + " [Thread: " + Thread.currentThread().getName() + "]");
            });
        }
        latch.countDown(); // Release all threads simultaneously

        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.SECONDS);
        System.out.println("Computation should have run only once!");

        // Test cleanup
        System.out.println("\n=== Cleanup Test ===");
        ExpiringCache<String, String> cleanupCache = new ExpiringCache<>(300);
        cleanupCache.put("a", "1");
        cleanupCache.put("b", "2");
        cleanupCache.put("c", "3");
        System.out.println("Before cleanup, size: " + cleanupCache.size());

        Thread.sleep(400);
        cleanupCache.put("d", "4"); // This one is fresh
        cleanupCache.cleanup();
        System.out.println("After cleanup, size: " + cleanupCache.size() + " (should be 1)");
        */
    }
}
