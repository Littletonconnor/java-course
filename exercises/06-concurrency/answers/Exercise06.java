import java.util.concurrent.*;
import java.util.function.Function;

/**
 * Exercise 06 - Thread-Safe Cache (ANSWER)
 *
 * Demonstrates building a thread-safe cache with ConcurrentHashMap and expiration.
 */
public class Exercise06 {

    // Cache entry that tracks creation time
    static class CacheEntry<V> {
        private final V value;
        private final long createdAt;

        public CacheEntry(V value) {
            this.value = value;
            this.createdAt = System.currentTimeMillis();
        }

        public V getValue() {
            return value;
        }

        public boolean isExpired(long ttlMillis) {
            return (System.currentTimeMillis() - createdAt) > ttlMillis;
        }
    }

    // Thread-safe cache with expiration
    static class ExpiringCache<K, V> {
        private final ConcurrentHashMap<K, CacheEntry<V>> store = new ConcurrentHashMap<>();
        private final long ttlMillis;

        public ExpiringCache(long ttlMillis) {
            this.ttlMillis = ttlMillis;
        }

        public V get(K key) {
            CacheEntry<V> entry = store.get(key);
            if (entry == null) {
                return null;
            }
            if (entry.isExpired(ttlMillis)) {
                store.remove(key, entry); // Only remove if it's still the same entry
                return null;
            }
            return entry.getValue();
        }

        public void put(K key, V value) {
            store.put(key, new CacheEntry<>(value));
        }

        public V getOrCompute(K key, Function<K, V> computeFunction) {
            // First, check if there's a valid cached entry (fast path)
            CacheEntry<V> existing = store.get(key);
            if (existing != null && !existing.isExpired(ttlMillis)) {
                return existing.getValue();
            }

            // Use compute to ensure only one thread computes the value
            CacheEntry<V> entry = store.compute(key, (k, current) -> {
                // Double-check: another thread might have computed it
                if (current != null && !current.isExpired(ttlMillis)) {
                    return current;
                }
                V value = computeFunction.apply(k);
                return new CacheEntry<>(value);
            });

            return entry.getValue();
        }

        public int size() {
            return store.size();
        }

        public void cleanup() {
            store.entrySet().removeIf(entry -> entry.getValue().isExpired(ttlMillis));
        }

        public void clear() {
            store.clear();
        }
    }

    public static String expensiveComputation(String key) {
        System.out.println("  Computing value for key: " + key
            + " [Thread: " + Thread.currentThread().getName() + "]");
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return "Value-for-" + key + "-at-" + System.currentTimeMillis();
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Basic Cache Operations ===");
        ExpiringCache<String, String> cache = new ExpiringCache<>(2000);

        cache.put("name", "Alice");
        cache.put("city", "Springfield");
        System.out.println("name = " + cache.get("name"));
        System.out.println("city = " + cache.get("city"));
        System.out.println("missing = " + cache.get("missing"));
        System.out.println("Size: " + cache.size());

        // Test expiration
        System.out.println("\n=== Expiration Test ===");
        ExpiringCache<String, String> shortCache = new ExpiringCache<>(500);
        shortCache.put("temp", "I will expire soon");
        System.out.println("Before expiry: " + shortCache.get("temp"));

        Thread.sleep(600);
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

        CountDownLatch latch = new CountDownLatch(1);
        for (int i = 0; i < 5; i++) {
            executor.submit(() -> {
                try {
                    latch.await();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                String value = concurrentCache.getOrCompute("shared-key",
                    Exercise06::expensiveComputation);
                System.out.println("  Got: " + value
                    + " [Thread: " + Thread.currentThread().getName() + "]");
            });
        }
        latch.countDown();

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
        cleanupCache.put("d", "4");
        cleanupCache.cleanup();
        System.out.println("After cleanup, size: " + cleanupCache.size() + " (should be 1)");
    }
}
