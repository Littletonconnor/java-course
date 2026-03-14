import java.util.Random;
import java.util.function.Supplier;

/**
 * Exercise 06 - Retry Logic
 *
 * Implement a method that retries an unreliable operation up to N times
 * before giving up. This is a common pattern in distributed systems
 * where transient failures (network blips, temporary outages) are normal.
 *
 * Learning objectives:
 * - Implementing retry patterns with exception handling
 * - Exponential backoff
 * - Distinguishing retryable vs non-retryable exceptions
 * - Using Supplier<T> for deferred execution
 * - Collecting and reporting all attempt failures
 */
public class Exercise06 {

    // ========================================================================
    // TODO: Create a RetryExhaustedException (unchecked) that:
    // - Extends RuntimeException
    // - Has a field: int attempts
    // - Constructor takes (String message, int attempts, Throwable lastCause)
    // - Has a getter for attempts
    // ========================================================================


    // ========================================================================
    // TODO: Create a Retrier class with the following:
    //
    // Static Methods:
    //
    // 1. <T> T retry(Supplier<T> operation, int maxAttempts)
    //    - Tries the operation up to maxAttempts times
    //    - If the operation succeeds, return the result immediately
    //    - If it throws an exception, catch it, print a message like
    //      "Attempt X/Y failed: <exception message>", and try again
    //    - If all attempts fail, throw RetryExhaustedException with the
    //      last exception as the cause
    //    - Validate that maxAttempts >= 1
    //
    // 2. <T> T retryWithBackoff(Supplier<T> operation, int maxAttempts, long initialDelayMs)
    //    - Same as retry, but waits between attempts
    //    - Use exponential backoff: wait initialDelayMs after first failure,
    //      initialDelayMs * 2 after second, initialDelayMs * 4 after third, etc.
    //    - Print the delay before waiting: "Waiting Xms before retry..."
    //    - Use Thread.sleep() for the delay (catch InterruptedException)
    //
    // 3. <T> T retrySelective(Supplier<T> operation, int maxAttempts,
    //                          Class<? extends Exception>... retryableExceptions)
    //    - Only retry if the thrown exception is an instance of one of the
    //      retryableExceptions types
    //    - If a non-retryable exception is thrown, immediately rethrow it
    //      wrapped in a RuntimeException (if it's checked)
    //    - Print whether each failure is retryable or not
    // ========================================================================


    /**
     * Simulates an unreliable service that fails randomly.
     */
    static class UnreliableService {
        private final Random random = new Random();
        private final double failureRate;

        public UnreliableService(double failureRate) {
            this.failureRate = failureRate;
        }

        public String fetchData() {
            if (random.nextDouble() < failureRate) {
                throw new RuntimeException("Connection timed out");
            }
            return "Successfully fetched data at " + System.currentTimeMillis();
        }
    }

    /**
     * Simulates a service that throws different types of exceptions.
     */
    static class MixedFailureService {
        private int callCount = 0;

        public String process() throws Exception {
            callCount++;
            switch (callCount % 4) {
                case 1: throw new java.io.IOException("Network error");
                case 2: throw new java.net.SocketTimeoutException("Connection timed out");
                case 3: throw new IllegalArgumentException("Bad request - don't retry this!");
                default: return "Success on attempt " + callCount;
            }
        }
    }

    public static void main(String[] args) {
        // TODO: Uncomment these tests once you've created the classes above

        /*
        System.out.println("=== Basic Retry ===");
        UnreliableService service = new UnreliableService(0.7); // 70% failure rate
        try {
            String result = Retrier.retry(() -> service.fetchData(), 5);
            System.out.println("Result: " + result);
        } catch (RetryExhaustedException e) {
            System.out.println("All attempts failed after " + e.getAttempts() + " tries");
            System.out.println("Last error: " + e.getCause().getMessage());
        }

        System.out.println("\n=== Retry with Backoff ===");
        UnreliableService flaky = new UnreliableService(0.8); // 80% failure rate
        try {
            String result = Retrier.retryWithBackoff(() -> flaky.fetchData(), 4, 100);
            System.out.println("Result: " + result);
        } catch (RetryExhaustedException e) {
            System.out.println("All attempts failed after " + e.getAttempts() + " tries");
        }

        System.out.println("\n=== Selective Retry ===");
        MixedFailureService mixed = new MixedFailureService();
        try {
            String result = Retrier.retrySelective(
                () -> {
                    try { return mixed.process(); }
                    catch (Exception e) { throw new RuntimeException(e); }
                },
                5,
                java.io.IOException.class // Only retry IOExceptions
            );
            System.out.println("Result: " + result);
        } catch (RetryExhaustedException e) {
            System.out.println("Exhausted retries: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Non-retryable error: " + e.getMessage());
        }
        */
    }
}
