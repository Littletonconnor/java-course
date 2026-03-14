import java.util.Random;
import java.util.function.Supplier;

/**
 * Exercise 06 - Retry Logic (ANSWER)
 *
 * Demonstrates implementing retry patterns with exception handling,
 * including exponential backoff and selective retry.
 */
public class Exercise06 {

    // Exception thrown when all retry attempts are exhausted
    static class RetryExhaustedException extends RuntimeException {
        private final int attempts;

        public RetryExhaustedException(String message, int attempts, Throwable lastCause) {
            super(message, lastCause);
            this.attempts = attempts;
        }

        public int getAttempts() {
            return attempts;
        }
    }

    // Retry utility class
    static class Retrier {

        /**
         * Retries an operation up to maxAttempts times.
         */
        public static <T> T retry(Supplier<T> operation, int maxAttempts) {
            if (maxAttempts < 1) {
                throw new IllegalArgumentException("maxAttempts must be at least 1");
            }

            Exception lastException = null;

            for (int attempt = 1; attempt <= maxAttempts; attempt++) {
                try {
                    return operation.get();
                } catch (Exception e) {
                    lastException = e;
                    System.out.println("Attempt " + attempt + "/" + maxAttempts
                        + " failed: " + e.getMessage());
                }
            }

            throw new RetryExhaustedException(
                "Operation failed after " + maxAttempts + " attempts",
                maxAttempts,
                lastException
            );
        }

        /**
         * Retries with exponential backoff between attempts.
         */
        public static <T> T retryWithBackoff(Supplier<T> operation, int maxAttempts,
                                              long initialDelayMs) {
            if (maxAttempts < 1) {
                throw new IllegalArgumentException("maxAttempts must be at least 1");
            }

            Exception lastException = null;
            long currentDelay = initialDelayMs;

            for (int attempt = 1; attempt <= maxAttempts; attempt++) {
                try {
                    return operation.get();
                } catch (Exception e) {
                    lastException = e;
                    System.out.println("Attempt " + attempt + "/" + maxAttempts
                        + " failed: " + e.getMessage());

                    if (attempt < maxAttempts) {
                        System.out.println("Waiting " + currentDelay + "ms before retry...");
                        try {
                            Thread.sleep(currentDelay);
                        } catch (InterruptedException ie) {
                            Thread.currentThread().interrupt();
                            throw new RuntimeException("Retry interrupted", ie);
                        }
                        currentDelay *= 2; // Exponential backoff
                    }
                }
            }

            throw new RetryExhaustedException(
                "Operation failed after " + maxAttempts + " attempts",
                maxAttempts,
                lastException
            );
        }

        /**
         * Retries only for specific exception types.
         */
        @SafeVarargs
        public static <T> T retrySelective(Supplier<T> operation, int maxAttempts,
                                            Class<? extends Exception>... retryableExceptions) {
            if (maxAttempts < 1) {
                throw new IllegalArgumentException("maxAttempts must be at least 1");
            }

            Exception lastException = null;

            for (int attempt = 1; attempt <= maxAttempts; attempt++) {
                try {
                    return operation.get();
                } catch (Exception e) {
                    // Check if the exception (or its cause) is retryable
                    boolean retryable = false;
                    Throwable toCheck = e.getCause() != null ? e.getCause() : e;

                    for (Class<? extends Exception> retryableType : retryableExceptions) {
                        if (retryableType.isInstance(toCheck) || retryableType.isInstance(e)) {
                            retryable = true;
                            break;
                        }
                    }

                    if (retryable) {
                        lastException = e;
                        System.out.println("Attempt " + attempt + "/" + maxAttempts
                            + " failed (retryable): " + e.getMessage());
                    } else {
                        System.out.println("Attempt " + attempt + "/" + maxAttempts
                            + " failed (non-retryable): " + e.getMessage());
                        throw (e instanceof RuntimeException)
                            ? (RuntimeException) e
                            : new RuntimeException("Non-retryable exception", e);
                    }
                }
            }

            throw new RetryExhaustedException(
                "Operation failed after " + maxAttempts + " attempts",
                maxAttempts,
                lastException
            );
        }
    }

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
        System.out.println("=== Basic Retry ===");
        UnreliableService service = new UnreliableService(0.7);
        try {
            String result = Retrier.retry(() -> service.fetchData(), 5);
            System.out.println("Result: " + result);
        } catch (RetryExhaustedException e) {
            System.out.println("All attempts failed after " + e.getAttempts() + " tries");
            System.out.println("Last error: " + e.getCause().getMessage());
        }

        System.out.println("\n=== Retry with Backoff ===");
        UnreliableService flaky = new UnreliableService(0.8);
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
                    try {
                        return mixed.process();
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                },
                5,
                java.io.IOException.class
            );
            System.out.println("Result: " + result);
        } catch (RetryExhaustedException e) {
            System.out.println("Exhausted retries: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Non-retryable error: " + e.getMessage());
        }
    }
}
