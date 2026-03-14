import java.util.concurrent.*;

/**
 * Exercise 03 - Producer-Consumer Pattern (ANSWER)
 *
 * Implements producer-consumer with BlockingQueue and graceful shutdown.
 */
public class Exercise03 {

    public static final String POISON_PILL = "DONE";

    static class Producer implements Runnable {
        private final String name;
        private final BlockingQueue<String> queue;
        private final int messageCount;

        public Producer(String name, BlockingQueue<String> queue, int messageCount) {
            this.name = name;
            this.queue = queue;
            this.messageCount = messageCount;
        }

        @Override
        public void run() {
            try {
                for (int i = 1; i <= messageCount; i++) {
                    String message = name + "-Message-" + i;
                    queue.put(message);
                    System.out.println("[PRODUCED] " + message
                        + " (queue size: " + queue.size() + ")");
                    Thread.sleep(50);
                }
                System.out.println("[" + name + "] Finished producing");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("[" + name + "] Interrupted");
            }
        }
    }

    static class Consumer implements Runnable {
        private final String name;
        private final BlockingQueue<String> queue;

        public Consumer(String name, BlockingQueue<String> queue) {
            this.name = name;
            this.queue = queue;
        }

        @Override
        public void run() {
            try {
                while (true) {
                    String message = queue.take();
                    if (POISON_PILL.equals(message)) {
                        System.out.println("[" + name + "] Received shutdown signal");
                        return;
                    }
                    System.out.println("[CONSUMED] " + name + " <- " + message);
                    Thread.sleep(100); // Simulate processing time
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("[" + name + "] Interrupted");
            }
        }
    }

    public static void runDemo(int producerCount, int consumerCount,
                               int messagesPerProducer, int queueCapacity)
            throws InterruptedException {

        BlockingQueue<String> queue = new LinkedBlockingQueue<>(queueCapacity);

        // Create and start producers
        Thread[] producers = new Thread[producerCount];
        for (int i = 0; i < producerCount; i++) {
            producers[i] = new Thread(
                new Producer("Producer-" + (i + 1), queue, messagesPerProducer));
            producers[i].start();
        }

        // Create and start consumers
        Thread[] consumers = new Thread[consumerCount];
        for (int i = 0; i < consumerCount; i++) {
            consumers[i] = new Thread(
                new Consumer("Consumer-" + (i + 1), queue));
            consumers[i].start();
        }

        // Wait for all producers to finish
        for (Thread producer : producers) {
            producer.join();
        }
        System.out.println("\nAll producers finished. Sending poison pills...\n");

        // Send one poison pill per consumer
        for (int i = 0; i < consumerCount; i++) {
            queue.put(POISON_PILL);
        }

        // Wait for all consumers to finish
        for (Thread consumer : consumers) {
            consumer.join();
        }

        int totalMessages = producerCount * messagesPerProducer;
        System.out.println("\nSummary: " + producerCount + " producers sent "
            + totalMessages + " messages through " + consumerCount + " consumers");
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Producer-Consumer Demo ===");
        System.out.println("2 Producers, 3 Consumers, 5 messages each, queue capacity 3\n");

        runDemo(2, 3, 5, 3);

        System.out.println("\n=== Demo Complete ===");
    }
}
