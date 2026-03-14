/**
 * Exercise 01 - Thread Basics
 *
 * Create two threads that print interleaved messages, demonstrating
 * that thread execution order is non-deterministic.
 *
 * Learning objectives:
 * - Creating threads with Runnable
 * - Starting threads with start() (not run())
 * - Understanding non-deterministic interleaving
 * - Using Thread.sleep() and join()
 */
public class Exercise01 {

    /**
     * Create and start two threads. Thread A prints "A-1" through "A-5",
     * Thread B prints "B-1" through "B-5". Each thread should sleep
     * briefly between prints to make interleaving visible.
     *
     * Run this multiple times to see different orderings.
     */
    public static void interleavedMessages() throws InterruptedException {
        // TODO: Create two threads
        // Thread A should print "A-1", "A-2", ..., "A-5" with a small sleep between each
        // Thread B should print "B-1", "B-2", ..., "B-5" with a small sleep between each
        //
        // Steps:
        // 1. Create a Runnable for each thread (use a lambda)
        // 2. Create Thread objects from the Runnables
        // 3. Start both threads
        // 4. Join both threads (wait for them to finish before returning)
        //
        // Use Thread.sleep(50) between prints to make interleaving visible.
        // Remember to handle InterruptedException.
    }

    /**
     * Create N threads, each printing its thread number and a count from 1 to iterations.
     * Wait for all threads to complete before returning.
     *
     * @param threadCount the number of threads to create
     * @param iterations  how many messages each thread prints
     */
    public static void manyThreads(int threadCount, int iterations) throws InterruptedException {
        // TODO: Create threadCount threads
        // Each thread should print: "Thread-X: Y" where X is the thread number
        // and Y counts from 1 to iterations
        //
        // Hint: Store threads in an array or list so you can join() them all
    }

    /**
     * Demonstrate the difference between start() and run().
     * Calling run() directly does NOT create a new thread.
     */
    public static void startVsRun() {
        // TODO: Create a Runnable that prints the current thread name
        // Call it with run() -- notice it prints the main thread name
        // Call it with start() -- notice it prints a different thread name
        //
        // Runnable task = () -> System.out.println("Running on: " + Thread.currentThread().getName());
        // Thread t = new Thread(task, "MyThread");
        // t.run();   // Runs on main thread!
        // t.start(); // Runs on MyThread
        //
        // Note: You can't call start() twice on the same Thread object.
        //       Create a new Thread if you need to run the task again.
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Interleaved Messages ===");
        System.out.println("(Run multiple times to see different orderings)\n");
        interleavedMessages();

        System.out.println("\n=== Many Threads ===");
        manyThreads(3, 3);

        System.out.println("\n=== start() vs run() ===");
        startVsRun();
    }
}
