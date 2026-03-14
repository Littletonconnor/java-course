import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Exercise 02 - Race Condition (ANSWER)
 *
 * Demonstrates a race condition and three ways to fix it.
 */
public class Exercise02 {

    // UNSAFE counter -- has race condition
    static class UnsafeCounter {
        private int count = 0;

        public void increment() {
            count++;
        }

        public int getCount() {
            return count;
        }
    }

    // Fix 1: synchronized keyword
    static class SynchronizedCounter {
        private int count = 0;

        public synchronized void increment() {
            count++;
        }

        public synchronized int getCount() {
            return count;
        }
    }

    // Fix 2: AtomicInteger (lock-free)
    static class AtomicCounter {
        private final AtomicInteger count = new AtomicInteger(0);

        public void increment() {
            count.incrementAndGet();
        }

        public int getCount() {
            return count.get();
        }
    }

    // Fix 3: ReentrantLock
    static class LockedCounter {
        private int count = 0;
        private final ReentrantLock lock = new ReentrantLock();

        public void increment() {
            lock.lock();
            try {
                count++;
            } finally {
                lock.unlock();
            }
        }

        public int getCount() {
            lock.lock();
            try {
                return count;
            } finally {
                lock.unlock();
            }
        }
    }

    public static void testCounter(String counterName,
                                   Runnable incrementAction,
                                   java.util.function.Supplier<Integer> getCount,
                                   int threadCount,
                                   int incrementsPerThread) throws InterruptedException {
        Thread[] threads = new Thread[threadCount];

        for (int i = 0; i < threadCount; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < incrementsPerThread; j++) {
                    incrementAction.run();
                }
            });
        }

        long start = System.currentTimeMillis();

        for (Thread t : threads) {
            t.start();
        }
        for (Thread t : threads) {
            t.join();
        }

        long elapsed = System.currentTimeMillis() - start;
        int expected = threadCount * incrementsPerThread;
        int actual = getCount.get();
        boolean correct = actual == expected;

        System.out.println(counterName + " counter:");
        System.out.println("  Expected: " + expected);
        System.out.println("  Actual:   " + actual);
        System.out.println("  Correct:  " + correct + (correct ? "" : " (RACE CONDITION!)"));
        System.out.println("  Time:     " + elapsed + "ms");
    }

    public static void main(String[] args) throws InterruptedException {
        int threads = 10;
        int increments = 100_000;
        int expected = threads * increments;

        System.out.println("Testing with " + threads + " threads, "
            + increments + " increments each");
        System.out.println("Expected final count: " + expected);
        System.out.println();

        System.out.println("=== Unsafe Counter ===");
        UnsafeCounter unsafe = new UnsafeCounter();
        testCounter("Unsafe", unsafe::increment, unsafe::getCount, threads, increments);

        System.out.println("\n=== Synchronized Counter ===");
        SynchronizedCounter synced = new SynchronizedCounter();
        testCounter("Synchronized", synced::increment, synced::getCount, threads, increments);

        System.out.println("\n=== Atomic Counter ===");
        AtomicCounter atomic = new AtomicCounter();
        testCounter("Atomic", atomic::increment, atomic::getCount, threads, increments);

        System.out.println("\n=== Locked Counter ===");
        LockedCounter locked = new LockedCounter();
        testCounter("Locked", locked::increment, locked::getCount, threads, increments);
    }
}
