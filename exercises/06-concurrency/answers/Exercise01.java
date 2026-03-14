/**
 * Exercise 01 - Thread Basics (ANSWER)
 *
 * Demonstrates creating threads and non-deterministic interleaving.
 */
public class Exercise01 {

    public static void interleavedMessages() throws InterruptedException {
        Runnable taskA = () -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("A-" + i);
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        };

        Runnable taskB = () -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("B-" + i);
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        };

        Thread threadA = new Thread(taskA, "Thread-A");
        Thread threadB = new Thread(taskB, "Thread-B");

        threadA.start();
        threadB.start();

        threadA.join();
        threadB.join();
    }

    public static void manyThreads(int threadCount, int iterations) throws InterruptedException {
        Thread[] threads = new Thread[threadCount];

        for (int t = 0; t < threadCount; t++) {
            final int threadNum = t + 1;
            threads[t] = new Thread(() -> {
                for (int i = 1; i <= iterations; i++) {
                    System.out.println("Thread-" + threadNum + ": " + i);
                    try {
                        Thread.sleep(30);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
            });
        }

        // Start all threads
        for (Thread thread : threads) {
            thread.start();
        }

        // Wait for all threads to complete
        for (Thread thread : threads) {
            thread.join();
        }
    }

    public static void startVsRun() {
        Runnable task = () -> System.out.println("Running on: " + Thread.currentThread().getName());

        System.out.println("Calling run() directly (runs on current thread):");
        Thread t1 = new Thread(task, "MyThread");
        t1.run(); // Runs on main thread

        System.out.println("\nCalling start() (runs on new thread):");
        Thread t2 = new Thread(task, "MyThread");
        t2.start(); // Runs on MyThread

        try {
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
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
