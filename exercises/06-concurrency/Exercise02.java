import java.util.concurrent.atomic.AtomicInteger;

/**
 * Exercise 02 - Race Condition
 *
 * Demonstrate a race condition with a shared counter, then fix it
 * using three different approaches: synchronized, AtomicInteger, and Lock.
 *
 * Learning objectives:
 * - Understanding race conditions
 * - The synchronized keyword
 * - AtomicInteger for lock-free thread safety
 * - ReentrantLock for explicit locking
 */
public class Exercise02 {

    // ========================================================================
    // Part 1: UNSAFE counter (demonstrates the race condition)
    // ========================================================================

    static class UnsafeCounter {
        private int count = 0;

        public void increment() {
            count++; // NOT atomic: read, add, write
        }

        public int getCount() {
            return count;
        }
    }

    // ========================================================================
    // TODO Part 2: Create a SynchronizedCounter class
    //
    // Same as UnsafeCounter but with synchronized increment() and getCount().
    // ========================================================================


    // ========================================================================
    // TODO Part 3: Create an AtomicCounter class
    //
    // Use AtomicInteger instead of int for the count.
    // Use incrementAndGet() or getAndIncrement() for the increment.
    // ========================================================================


    // ========================================================================
    // TODO Part 4: Create a LockedCounter class
    //
    // Use a ReentrantLock to protect the increment operation.
    // Remember: always unlock in a finally block!
    //
    // import java.util.concurrent.locks.ReentrantLock;
    // ========================================================================


    /**
     * Runs a counter test: creates N threads that each increment the counter
     * M times, then checks if the final count equals N * M.
     *
     * @param counterName a label for the counter type
     * @param incrementAction the increment operation
     * @param getCount the get count operation
     * @param threadCount number of threads
     * @param incrementsPerThread number of increments per thread
     */
    public static void testCounter(String counterName,
                                   Runnable incrementAction,
                                   java.util.function.Supplier<Integer> getCount,
                                   int threadCount,
                                   int incrementsPerThread) throws InterruptedException {
        // TODO: Implement this test method
        // 1. Create threadCount threads, each running incrementAction incrementsPerThread times
        // 2. Start all threads
        // 3. Join all threads (wait for completion)
        // 4. Get the final count and compare to expected (threadCount * incrementsPerThread)
        // 5. Print whether the result is correct or shows a race condition
        //
        // Expected output for unsafe: count might be less than expected (race condition!)
        // Expected output for safe versions: count should always equal expected
    }

    public static void main(String[] args) throws InterruptedException {
        int threads = 10;
        int increments = 100_000;
        int expected = threads * increments;

        System.out.println("Testing with " + threads + " threads, "
            + increments + " increments each");
        System.out.println("Expected final count: " + expected);
        System.out.println();

        // Test unsafe counter
        System.out.println("=== Unsafe Counter ===");
        UnsafeCounter unsafe = new UnsafeCounter();
        testCounter("Unsafe", unsafe::increment, unsafe::getCount, threads, increments);

        // TODO: Uncomment these once you've created the safe counter classes

        /*
        System.out.println("\n=== Synchronized Counter ===");
        SynchronizedCounter synced = new SynchronizedCounter();
        testCounter("Synchronized", synced::increment, synced::getCount, threads, increments);

        System.out.println("\n=== Atomic Counter ===");
        AtomicCounter atomic = new AtomicCounter();
        testCounter("Atomic", atomic::increment, atomic::getCount, threads, increments);

        System.out.println("\n=== Locked Counter ===");
        LockedCounter locked = new LockedCounter();
        testCounter("Locked", locked::increment, locked::getCount, threads, increments);
        */
    }
}
