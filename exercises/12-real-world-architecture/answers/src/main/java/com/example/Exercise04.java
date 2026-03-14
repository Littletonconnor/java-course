package com.example;

import java.util.function.Supplier;

public class Exercise04 {

    enum State {
        CLOSED, OPEN, HALF_OPEN
    }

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

        public <T> T execute(Supplier<T> action, Supplier<T> fallback) {
            switch (state) {
                case OPEN -> {
                    if (System.currentTimeMillis() - lastFailureTime >= resetTimeoutMs) {
                        state = State.HALF_OPEN;
                        // Fall through to try the action
                    } else {
                        return fallback.get();
                    }
                }
                case CLOSED, HALF_OPEN -> {
                    // Proceed to try the action
                }
            }

            try {
                T result = action.get();
                onSuccess();
                return result;
            } catch (Exception e) {
                onFailure();
                return fallback.get();
            }
        }

        private void onSuccess() {
            failureCount = 0;
            state = State.CLOSED;
        }

        private void onFailure() {
            failureCount++;
            lastFailureTime = System.currentTimeMillis();

            if (state == State.HALF_OPEN) {
                // Test request failed, go back to OPEN
                state = State.OPEN;
            } else if (failureCount >= failureThreshold) {
                state = State.OPEN;
            }
        }

        public State getState() { return state; }
        public int getFailureCount() { return failureCount; }
    }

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
        CircuitBreaker breaker = new CircuitBreaker(3, 1000);
        UnreliableService service = new UnreliableService();

        System.out.println("=== Service is DOWN ===");
        for (int i = 0; i < 5; i++) {
            String result = breaker.execute(
                    () -> service.call(),
                    () -> "FALLBACK: Service unavailable"
            );
            System.out.printf("Call %d: state=%s, failures=%d, result=%s%n",
                    i + 1, breaker.getState(), breaker.getFailureCount(), result);
        }

        System.out.println("\nService call count: " + service.getCallCount());
        System.out.println("(Should be 3 -- circuit opened after 3 failures, calls 4 and 5 used fallback)");

        System.out.println("\n=== Waiting for reset timeout... ===");
        Thread.sleep(1500);

        service.setWorking(true);
        System.out.println("\n=== Service is UP ===");
        for (int i = 0; i < 3; i++) {
            String result = breaker.execute(
                    () -> service.call(),
                    () -> "FALLBACK: Service unavailable"
            );
            System.out.printf("Call: state=%s, failures=%d, result=%s%n",
                    breaker.getState(), breaker.getFailureCount(), result);
        }
    }
}
