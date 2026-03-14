import java.util.concurrent.*;

/**
 * Exercise 05 - CompletableFuture (ANSWER)
 *
 * Demonstrates chaining async operations with error handling.
 */
public class Exercise05 {

    static String fetchUser(String userId) {
        sleep(300);
        if ("error".equals(userId)) {
            throw new RuntimeException("User service unavailable");
        }
        return switch (userId) {
            case "1" -> "Alice";
            case "2" -> "Bob";
            case "3" -> "Charlie";
            default -> throw new RuntimeException("User not found: " + userId);
        };
    }

    static int fetchOrderCount(String userName) {
        sleep(200);
        return switch (userName) {
            case "Alice" -> 5;
            case "Bob" -> 3;
            case "Charlie" -> 0;
            default -> throw new RuntimeException("No orders for: " + userName);
        };
    }

    static double calculateTotal(String userName) {
        sleep(250);
        return switch (userName) {
            case "Alice" -> 523.50;
            case "Bob" -> 127.99;
            case "Charlie" -> 0.0;
            default -> throw new RuntimeException("Cannot calculate total for: " + userName);
        };
    }

    static int fetchCreditScore(String userName) {
        sleep(400);
        return switch (userName) {
            case "Alice" -> 750;
            case "Bob" -> 680;
            case "Charlie" -> 720;
            default -> throw new RuntimeException("No credit score for: " + userName);
        };
    }

    static void sleep(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    /**
     * Chain: fetch user -> fetch order count -> format result
     */
    public static CompletableFuture<String> getUserOrderSummary(String userId) {
        return CompletableFuture.supplyAsync(() -> fetchUser(userId))
            .thenApply(name -> {
                int orderCount = fetchOrderCount(name);
                return name + " has " + orderCount + " orders";
            });
    }

    /**
     * Combine: fetch order count AND credit score in parallel.
     */
    public static CompletableFuture<String> getUserProfile(String userId) {
        return CompletableFuture.supplyAsync(() -> fetchUser(userId))
            .thenCompose(name -> {
                CompletableFuture<Integer> ordersFuture =
                    CompletableFuture.supplyAsync(() -> fetchOrderCount(name));
                CompletableFuture<Integer> creditFuture =
                    CompletableFuture.supplyAsync(() -> fetchCreditScore(name));

                return ordersFuture.thenCombine(creditFuture,
                    (orders, credit) -> name + ": " + orders + " orders, credit score " + credit);
            });
    }

    /**
     * Error handling with fallback.
     */
    public static CompletableFuture<String> fetchUserSafe(String userId) {
        return CompletableFuture.supplyAsync(() -> fetchUser(userId))
            .exceptionally(ex -> "Unknown User");
    }

    /**
     * Batch processing with allOf.
     */
    public static CompletableFuture<String[]> batchUserSummaries(String... userIds) {
        @SuppressWarnings("unchecked")
        CompletableFuture<String>[] futures = new CompletableFuture[userIds.length];

        for (int i = 0; i < userIds.length; i++) {
            futures[i] = getUserOrderSummary(userIds[i])
                .exceptionally(ex -> "Error for user " + userIds[i] + ": " + ex.getMessage());
        }

        return CompletableFuture.allOf(futures)
            .thenApply(v -> {
                String[] results = new String[futures.length];
                for (int i = 0; i < futures.length; i++) {
                    results[i] = futures[i].join();
                }
                return results;
            });
    }

    public static void main(String[] args) throws Exception {
        // Test 1: Basic chaining
        System.out.println("=== User Order Summary ===");
        long start = System.currentTimeMillis();
        String summary = getUserOrderSummary("1").get();
        System.out.println(summary + " (took " + (System.currentTimeMillis() - start) + "ms)");

        // Test 2: Combining independent futures
        System.out.println("\n=== User Profile (parallel fetch) ===");
        start = System.currentTimeMillis();
        String profile = getUserProfile("1").get();
        System.out.println(profile + " (took " + (System.currentTimeMillis() - start) + "ms)");

        // Test 3: Error handling
        System.out.println("\n=== Error Handling ===");
        String safe = fetchUserSafe("error").get();
        System.out.println("Fetched with error ID: " + safe);
        String normal = fetchUserSafe("1").get();
        System.out.println("Fetched with valid ID: " + normal);

        // Test 4: Batch processing
        System.out.println("\n=== Batch Summaries ===");
        start = System.currentTimeMillis();
        String[] summaries = batchUserSummaries("1", "2", "3").get();
        long elapsed = System.currentTimeMillis() - start;
        for (String s : summaries) {
            System.out.println("  " + s);
        }
        System.out.println("Total time: " + elapsed + "ms (should be ~500ms, not ~1500ms)");
    }
}
