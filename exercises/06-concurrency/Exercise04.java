import java.util.*;
import java.util.concurrent.*;

/**
 * Exercise 04 - ExecutorService
 *
 * Process a list of tasks in parallel using a thread pool and collect results.
 *
 * Learning objectives:
 * - Creating and configuring ExecutorService
 * - Submitting Callable tasks and getting Future results
 * - Using invokeAll() for batch submission
 * - Proper shutdown of ExecutorService
 */
public class Exercise04 {

    /**
     * Simulates a time-consuming computation.
     * Returns the square of the input after a brief delay.
     */
    public static int slowSquare(int n) {
        try {
            Thread.sleep(200); // Simulate computation time
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return n * n;
    }

    /**
     * Process a list of numbers by squaring each one using a thread pool.
     * Return the results in order.
     *
     * @param numbers  the numbers to square
     * @param poolSize the thread pool size
     * @return a list of squared numbers, in the same order as the input
     */
    public static List<Integer> parallelSquare(List<Integer> numbers, int poolSize)
            throws InterruptedException, ExecutionException {
        // TODO: Implement parallel processing
        //
        // Steps:
        // 1. Create a fixed thread pool with poolSize threads
        // 2. Create a list of Callable<Integer> tasks (one per number)
        //    Each callable should call slowSquare(number)
        // 3. Submit all tasks using executor.invokeAll()
        // 4. Collect results from the returned List<Future<Integer>>
        // 5. Shut down the executor
        // 6. Return the results
        //
        // Time the operation to show the speedup from parallelism

        return null; // Replace this
    }

    /**
     * Process tasks with a timeout. If any task takes longer than the timeout,
     * cancel it and use a default value.
     *
     * @param numbers     the numbers to process
     * @param poolSize    thread pool size
     * @param timeoutMs   timeout per task in milliseconds
     * @param defaultValue value to use for timed-out tasks
     * @return results with default values for timed-out tasks
     */
    public static List<Integer> parallelWithTimeout(List<Integer> numbers, int poolSize,
                                                     long timeoutMs, int defaultValue)
            throws InterruptedException {
        // TODO: Implement parallel processing with per-task timeout
        //
        // Steps:
        // 1. Create executor
        // 2. Submit each task individually with executor.submit()
        // 3. For each Future, use future.get(timeout, TimeUnit.MILLISECONDS)
        // 4. Catch TimeoutException and use the default value
        // 5. Shut down the executor
        // 6. Return results

        return null; // Replace this
    }

    /**
     * Demonstrate using different types of thread pools.
     */
    public static void demonstratePoolTypes() throws InterruptedException, ExecutionException {
        // TODO: Create and use three types of pools:
        //
        // 1. Fixed pool: Executors.newFixedThreadPool(2)
        //    Submit 5 tasks, show that only 2 run concurrently
        //
        // 2. Cached pool: Executors.newCachedThreadPool()
        //    Submit 5 tasks, show that all might run concurrently
        //
        // 3. Single thread: Executors.newSingleThreadExecutor()
        //    Submit 5 tasks, show they run sequentially
        //
        // For each, print the thread name inside the task to show which thread runs it.
        // Remember to shut down each executor!

        System.out.println("TODO: Implement pool type demonstration");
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
        if (parallel != null) {
            System.out.println("Results: " + parallel);
            System.out.println("Time: " + parTime + "ms");
            System.out.println("Speedup: " + String.format("%.1fx", (double) seqTime / parTime));
        } else {
            System.out.println("Not yet implemented");
        }

        // Parallel with timeout
        System.out.println("\n=== Parallel with Timeout ===");
        List<Integer> timedResult = parallelWithTimeout(numbers, 4, 150, -1);
        if (timedResult != null) {
            System.out.println("Results (150ms timeout): " + timedResult);
        } else {
            System.out.println("Not yet implemented");
        }

        // Pool types demonstration
        System.out.println("\n=== Thread Pool Types ===");
        demonstratePoolTypes();
    }
}
