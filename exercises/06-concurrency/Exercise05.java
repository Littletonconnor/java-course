import java.util.concurrent.*;

/**
 * Exercise 05 - CompletableFuture
 *
 * Chain async operations (fetch user -> fetch orders -> calculate total)
 * with error handling.
 *
 * Learning objectives:
 * - CompletableFuture.supplyAsync() for async computation
 * - thenApply() and thenCompose() for chaining
 * - thenCombine() for combining independent futures
 * - exceptionally() and handle() for error handling
 * - allOf() for waiting on multiple futures
 */
public class Exercise05 {

    // Simulated service methods with artificial delays

    /**
     * Simulates fetching a user by ID. Returns the user name.
     * Throws an exception if userId is "error".
     */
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

    /**
     * Simulates fetching the order count for a user name.
     */
    static int fetchOrderCount(String userName) {
        sleep(200);
        return switch (userName) {
            case "Alice" -> 5;
            case "Bob" -> 3;
            case "Charlie" -> 0;
            default -> throw new RuntimeException("No orders for: " + userName);
        };
    }

    /**
     * Simulates calculating total amount for a user's orders.
     */
    static double calculateTotal(String userName) {
        sleep(250);
        return switch (userName) {
            case "Alice" -> 523.50;
            case "Bob" -> 127.99;
            case "Charlie" -> 0.0;
            default -> throw new RuntimeException("Cannot calculate total for: " + userName);
        };
    }

    /**
     * Simulates fetching a user's credit score.
     */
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
     *
     * Given a userId, asynchronously:
     * 1. Fetch the user name
     * 2. Fetch their order count
     * 3. Return a formatted string: "<name> has <count> orders"
     */
    public static CompletableFuture<String> getUserOrderSummary(String userId) {
        // TODO: Implement using CompletableFuture chaining
        // Hints:
        // - Start with CompletableFuture.supplyAsync(() -> fetchUser(userId))
        // - Use thenCompose() when the next step returns a CompletableFuture
        //   (or thenApply if you call the method directly)
        // - Use thenApply() to format the final string

        return CompletableFuture.completedFuture("Not yet implemented");
    }

    /**
     * Combine: fetch order count AND credit score for a user in parallel,
     * then combine the results.
     *
     * Return: "<name>: <orderCount> orders, credit score <score>"
     */
    public static CompletableFuture<String> getUserProfile(String userId) {
        // TODO: Implement using thenCombine
        // Steps:
        // 1. Fetch user name async
        // 2. Once you have the name, start TWO independent futures:
        //    one for order count, one for credit score
        // 3. Combine the results of both using thenCombine()

        return CompletableFuture.completedFuture("Not yet implemented");
    }

    /**
     * Error handling: fetch user with fallback on failure.
     *
     * If fetching fails, return "Unknown User" instead of propagating the error.
     */
    public static CompletableFuture<String> fetchUserSafe(String userId) {
        // TODO: Use supplyAsync with exceptionally() to provide a fallback
        return CompletableFuture.completedFuture("Not yet implemented");
    }

    /**
     * Fetch summaries for multiple users in parallel and collect all results.
     *
     * @param userIds the user IDs to look up
     * @return a future that completes when all lookups are done
     */
    public static CompletableFuture<String[]> batchUserSummaries(String... userIds) {
        // TODO: Implement using CompletableFuture.allOf()
        //
        // Steps:
        // 1. Create a CompletableFuture<String> for each userId using getUserOrderSummary
        // 2. Use CompletableFuture.allOf() to wait for all of them
        // 3. Use thenApply() on the allOf result to collect all individual results
        //    into a String array
        //
        // Hint: allOf returns CompletableFuture<Void>, so you need to keep
        // references to the individual futures to get their results

        return CompletableFuture.completedFuture(new String[]{"Not yet implemented"});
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
