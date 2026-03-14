package com.example;

import java.util.function.Supplier;

/**
 * Exercise 4: Circuit Breaker
 *
 * Implement a circuit breaker that wraps unreliable service calls.
 * The circuit breaker has three states:
 *   CLOSED  - normal operation, requests pass through
 *   OPEN    - service is failing, requests immediately fail (use fallback)
 *   HALF_OPEN - testing if service recovered, allows one request through
 *
 * TODO:
 * 1. Implement the CircuitBreaker class with CLOSED, OPEN, and HALF_OPEN states
 * 2. In CLOSED state: execute the action. If it fails, increment failure count.
 *    When failure count reaches the threshold, transition to OPEN.
 * 3. In OPEN state: immediately return the fallback result.
 *    After the reset timeout, transition to HALF_OPEN.
 * 4. In HALF_OPEN state: try the action once.
 *    If it succeeds, transition to CLOSED and reset failure count.
 *    If it fails, transition back to OPEN.
 * 5. Test with a simulated unreliable service.
 */
public class Exercise04 {

    enum State {
        CLOSED, OPEN, HALF_OPEN
    }

    // TODO: Implement CircuitBreaker
    static class CircuitBreaker {
        private State state = State.CLOSED;
        private int failureCount = 0;
        private final int failureThreshold;
        private long lastFailureTime = 0;
        private final long resetTimeoutMs;

        CircuitBreaker(int failureThreshold, long resetTimeoutMs) {
            this.failureThreshold = failureThreshold;
            this.resetTimeoutMs = resetTimeoutMs;
        }

        /**
         * Execute an action through the circuit breaker.
         *
         * @param action   the operation to perform
         * @param fallback what to return if the circuit is open or the action fails
         * @return the result of action or fallback
         */
        public <T> T execute(Supplier<T> action, Supplier<T> fallback) {
            // TODO: Implement the state machine
            //
            // if OPEN:
            //   check if resetTimeout has elapsed -> transition to HALF_OPEN
            //   otherwise -> return fallback
            //
            // if HALF_OPEN or CLOSED:
            //   try the action
            //   on success -> reset to CLOSED, clear failure count
            //   on failure:
            //     if HALF_OPEN -> transition to OPEN
            //     if CLOSED -> increment failure count, if >= threshold -> transition to OPEN
            //     return fallback

            return fallback.get(); // Placeholder
        }

        public State getState() { return state; }
        public int getFailureCount() { return failureCount; }
    }

    // Simulated unreliable service
    static class UnreliableService {
        private int callCount = 0;
        private boolean working = false;

        void setWorking(boolean working) { this.working = working; }

        String call() {
            callCount++;
            if (!working) {
                throw new RuntimeException("Service is down! (call #" + callCount + ")");
            }
            return "Success (call #" + callCount + ")";
        }

        int getCallCount() { return callCount; }
    }

    public static void main(String[] args) throws InterruptedException {
        // Circuit breaker: opens after 3 failures, resets after 1 second
        CircuitBreaker breaker = new CircuitBreaker(3, 1000);
        UnreliableService service = new UnreliableService();

        System.out.println("=== Service is DOWN ===");
        for (int i = 0; i < 5; i++) {
            String result = breaker.execute(
                    () -> service.call(),
                    () -> "FALLBACK: Service unavailable"
            );
            System.out.printf("Call %d: state=%s, result=%s%n", i + 1, breaker.getState(), result);
        }

        System.out.println("\nService call count: " + service.getCallCount());
        System.out.println("(Should be 3 -- circuit opened after 3 failures, calls 4 and 5 used fallback)");

        // Wait for reset timeout
        System.out.println("\n=== Waiting for reset timeout... ===");
        Thread.sleep(1500);

        // Service recovers
        service.setWorking(true);
        System.out.println("\n=== Service is UP ===");
        for (int i = 0; i < 3; i++) {
            String result = breaker.execute(
                    () -> service.call(),
                    () -> "FALLBACK: Service unavailable"
            );
            System.out.printf("Call: state=%s, result=%s%n", breaker.getState(), result);
        }
    }
}
