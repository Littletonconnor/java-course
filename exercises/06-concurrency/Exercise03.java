import java.util.concurrent.*;

/**
 * Exercise 03 - Producer-Consumer Pattern
 *
 * Implement the producer-consumer pattern using BlockingQueue with
 * multiple producers and consumers.
 *
 * Learning objectives:
 * - BlockingQueue and its put()/take() methods
 * - The producer-consumer pattern
 * - Graceful shutdown with poison pills
 * - Coordinating multiple producers and consumers
 */
public class Exercise03 {

    // A special "poison pill" message that signals consumers to stop
    public static final String POISON_PILL = "DONE";

    // ========================================================================
    // TODO: Create a Producer class that implements Runnable
    //
    // Fields:
    // - String name (producer name for logging)
    // - BlockingQueue<String> queue (shared queue)
    // - int messageCount (how many messages to produce)
    //
    // run() method:
    // - Produce messageCount messages, each like "<name>-Message-<i>"
    // - Use queue.put() to add each message (it blocks if queue is full)
    // - Print each message as it's produced
    // - Sleep briefly (e.g., 50ms) between messages to simulate work
    // - Handle InterruptedException
    // ========================================================================


    // ========================================================================
    // TODO: Create a Consumer class that implements Runnable
    //
    // Fields:
    // - String name (consumer name for logging)
    // - BlockingQueue<String> queue (shared queue)
    //
    // run() method:
    // - Loop forever, calling queue.take() to get the next message
    // - If the message equals POISON_PILL, print a shutdown message and return
    // - Otherwise, print the consumed message and sleep briefly to simulate processing
    // - Handle InterruptedException
    // ========================================================================


    /**
     * Run the producer-consumer demonstration.
     *
     * @param producerCount    number of producer threads
     * @param consumerCount    number of consumer threads
     * @param messagesPerProducer messages each producer sends
     * @param queueCapacity    max items the queue can hold
     */
    public static void runDemo(int producerCount, int consumerCount,
                               int messagesPerProducer, int queueCapacity)
            throws InterruptedException {

        // TODO: Implement the demo
        //
        // Steps:
        // 1. Create a LinkedBlockingQueue with the given capacity
        // 2. Create and start producer threads
        // 3. Create and start consumer threads
        // 4. Wait for all producers to finish (join)
        // 5. Send poison pills: one POISON_PILL per consumer
        //    (put them on the queue so each consumer gets one and stops)
        // 6. Wait for all consumers to finish (join)
        // 7. Print a summary (total messages produced and consumed)

        System.out.println("TODO: Implement producer-consumer demo");
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Producer-Consumer Demo ===");
        System.out.println("2 Producers, 3 Consumers, 5 messages each, queue capacity 3\n");

        runDemo(2, 3, 5, 3);

        System.out.println("\n=== Demo Complete ===");
    }
}
