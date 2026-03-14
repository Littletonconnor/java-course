import java.util.HashMap;
import java.util.Map;

/**
 * Exercise 05 - Exception Chaining (ANSWER)
 *
 * Demonstrates wrapping low-level exceptions in domain-specific ones
 * to hide implementation details while preserving debugging information.
 */
public class Exercise05 {

    // Domain-level data access exception (unchecked)
    static class DataAccessException extends RuntimeException {
        public DataAccessException(String message) {
            super(message);
        }

        public DataAccessException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    // Specific exception for missing users (checked)
    static class UserNotFoundException extends Exception {
        private final String userId;

        public UserNotFoundException(String userId) {
            super("User not found: " + userId);
            this.userId = userId;
        }

        public UserNotFoundException(String userId, Throwable cause) {
            super("User not found: " + userId, cause);
            this.userId = userId;
        }

        public String getUserId() {
            return userId;
        }
    }

    // Exception for corrupt data (unchecked, extends DataAccessException)
    static class DataCorruptionException extends DataAccessException {
        public DataCorruptionException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    // Simulated database that demonstrates exception chaining
    static class FakeDatabase {
        private final Map<String, String> data;
        private boolean connected;

        public FakeDatabase() {
            data = new HashMap<>();
            data.put("1", "Alice (alice@example.com)");
            data.put("2", "Bob (bob@example.com)");
            data.put("3", "Charlie (charlie@example.com)");
            connected = true;
        }

        public String findUserById(String id) throws UserNotFoundException {
            // Check connection state -- wrap low-level exception
            if (!connected) {
                IllegalStateException lowLevel = new IllegalStateException(
                    "Database connection lost");
                throw new DataAccessException(
                    "Cannot query database: connection unavailable", lowLevel);
            }

            // Null check
            if (id == null) {
                throw new DataAccessException("Cannot query with null ID");
            }

            // Simulate corrupt data -- wrap the low-level checksum error
            if ("corrupt".equals(id)) {
                RuntimeException lowLevel = new RuntimeException(
                    "Checksum mismatch in data block 0x4F2A");
                throw new DataCorruptionException(
                    "Data integrity check failed for user record", lowLevel);
            }

            // Normal lookup
            String userData = data.get(id);
            if (userData == null) {
                throw new UserNotFoundException(id);
            }

            return userData;
        }

        public void disconnect() {
            connected = false;
        }

        public void connect() {
            connected = true;
        }
    }

    /**
     * Helper to print the full exception chain.
     */
    public static void printExceptionChain(Throwable t) {
        System.out.println("Exception chain:");
        Throwable current = t;
        int depth = 0;
        while (current != null) {
            String indent = "  ".repeat(depth);
            System.out.println(indent + current.getClass().getSimpleName()
                + ": " + current.getMessage());
            current = current.getCause();
            depth++;
        }
    }

    public static void main(String[] args) {
        FakeDatabase db = new FakeDatabase();

        // Test 1: Successful lookup
        System.out.println("=== Successful Lookup ===");
        try {
            String user = db.findUserById("1");
            System.out.println("Found: " + user);
        } catch (UserNotFoundException e) {
            System.err.println("Unexpected: " + e.getMessage());
        }

        // Test 2: User not found
        System.out.println("\n=== User Not Found ===");
        try {
            db.findUserById("999");
        } catch (UserNotFoundException e) {
            System.out.println("Caught: " + e.getMessage());
            System.out.println("  User ID: " + e.getUserId());
        }

        // Test 3: Null ID (DataAccessException, no chaining)
        System.out.println("\n=== Null ID ===");
        try {
            db.findUserById(null);
        } catch (DataAccessException e) {
            System.out.println("Caught: " + e.getMessage());
            printExceptionChain(e);
        } catch (UserNotFoundException e) {
            System.err.println("Unexpected: " + e.getMessage());
        }

        // Test 4: Disconnected (DataAccessException wrapping IllegalStateException)
        System.out.println("\n=== Disconnected Database ===");
        db.disconnect();
        try {
            db.findUserById("1");
        } catch (DataAccessException e) {
            System.out.println("Caught: " + e.getMessage());
            printExceptionChain(e);
        } catch (UserNotFoundException e) {
            System.err.println("Unexpected: " + e.getMessage());
        }
        db.connect();

        // Test 5: Corrupt data (DataCorruptionException wrapping RuntimeException)
        System.out.println("\n=== Corrupt Data ===");
        try {
            db.findUserById("corrupt");
        } catch (DataCorruptionException e) {
            System.out.println("Caught corruption: " + e.getMessage());
            printExceptionChain(e);
        } catch (DataAccessException e) {
            System.out.println("Caught access error: " + e.getMessage());
        } catch (UserNotFoundException e) {
            System.err.println("Unexpected: " + e.getMessage());
        }
    }
}
