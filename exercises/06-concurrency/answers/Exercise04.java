import java.util.*;
import java.util.concurrent.*;

/**
 * Exercise 04 - ExecutorService (ANSWER)
 *
 * Demonstrates parallel task processing with thread pools.
 */
public class Exercise04 {

    public static int slowSquare(int n) {
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return n * n;
    }

    public static List<Integer> parallelSquare(List<Integer> numbers, int poolSize)
            throws InterruptedException, ExecutionException {
        ExecutorService executor = Executors.newFixedThreadPool(poolSize);

        try {
            // Create callable tasks
            List<Callable<Integer>> tasks = new ArrayList<>();
            for (int number : numbers) {
                tasks.add(() -> slowSquare(number));
            }

            // Submit all tasks and get futures
            List<Future<Integer>> futures = executor.invokeAll(tasks);

            // Collect results in order
            List<Integer> results = new ArrayList<>();
            for (Future<Integer> future : futures) {
                results.add(future.get());
            }

            return results;
        } finally {
            executor.shutdown();
            executor.awaitTermination(10, TimeUnit.SECONDS);
        }
    }

    public static List<Integer> parallelWithTimeout(List<Integer> numbers, int poolSize,
                                                     long timeoutMs, int defaultValue)
            throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(poolSize);

        try {
            // Submit tasks individually
            List<Future<Integer>> futures = new ArrayList<>();
            for (int number : numbers) {
                futures.add(executor.submit(() -> slowSquare(number)));
            }

            // Collect results with timeout
            List<Integer> results = new ArrayList<>();
            for (Future<Integer> future : futures) {
                try {
                    results.add(future.get(timeoutMs, TimeUnit.MILLISECONDS));
                } catch (TimeoutException e) {
                    future.cancel(true);
                    results.add(defaultValue);
                } catch (ExecutionException e) {
                    results.add(defaultValue);
                }
            }

            return results;
        } finally {
            executor.shutdown();
            executor.awaitTermination(10, TimeUnit.SECONDS);
        }
    }

    public static void demonstratePoolTypes() throws InterruptedException, ExecutionException {
        Callable<String> task = () -> {
            String name = Thread.currentThread().getName();
            Thread.sleep(100);
            return name;
        };

        // Fixed thread pool
        System.out.println("--- Fixed Pool (2 threads, 5 tasks) ---");
        ExecutorService fixed = Executors.newFixedThreadPool(2);
        List<Future<String>> fixedFutures = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            fixedFutures.add(fixed.submit(task));
        }
        for (Future<String> f : fixedFutures) {
            System.out.println("  Ran on: " + f.get());
        }
        fixed.shutdown();
        fixed.awaitTermination(5, TimeUnit.SECONDS);

        // Cached thread pool
        System.out.println("\n--- Cached Pool (5 tasks) ---");
        ExecutorService cached = Executors.newCachedThreadPool();
        List<Future<String>> cachedFutures = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            cachedFutures.add(cached.submit(task));
        }
        for (Future<String> f : cachedFutures) {
            System.out.println("  Ran on: " + f.get());
        }
        cached.shutdown();
        cached.awaitTermination(5, TimeUnit.SECONDS);

        // Single thread executor
        System.out.println("\n--- Single Thread (5 tasks) ---");
        ExecutorService single = Executors.newSingleThreadExecutor();
        List<Future<String>> singleFutures = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            singleFutures.add(single.submit(task));
        }
        for (Future<String> f : singleFutures) {
            System.out.println("  Ran on: " + f.get());
        }
        single.shutdown();
        single.awaitTermination(5, TimeUnit.SECONDS);
    }

    public static void main(String[] args) throws Exception {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // Sequential baseline
        System.out.println("=== Sequential Processing ===");
        long start = System.currentTimeMillis();
        List<Integer> sequential = new ArrayList<>();
        for (int n : numbers) {
            sequential.add(slowSquare(n));
        }
        long seqTime = System.currentTimeMillis() - start;
        System.out.println("Results: " + sequential);
        System.out.println("Time: " + seqTime + "ms");

        // Parallel processing
        System.out.println("\n=== Parallel Processing (4 threads) ===");
        start = System.currentTimeMillis();
        List<Integer> parallel = parallelSquare(numbers, 4);
        long parTime = System.currentTimeMillis() - start;
        System.out.println("Results: " + parallel);
        System.out.println("Time: " + parTime + "ms");
        System.out.println("Speedup: " + String.format("%.1fx", (double) seqTime / parTime));

        // Parallel with timeout
        System.out.println("\n=== Parallel with Timeout ===");
        List<Integer> timedResult = parallelWithTimeout(numbers, 4, 150, -1);
        System.out.println("Results (150ms timeout): " + timedResult);

        // Pool types demonstration
        System.out.println("\n=== Thread Pool Types ===");
        demonstratePoolTypes();
    }
}
