import java.util.HashMap;
import java.util.Map;

/**
 * Exercise 05 - Exception Chaining
 *
 * Demonstrate wrapping low-level exceptions in domain-specific ones.
 * In real applications, you don't want callers to know about your
 * implementation details (like SQL or file system specifics). Instead,
 * you wrap low-level exceptions in meaningful domain exceptions.
 *
 * Learning objectives:
 * - Exception chaining with cause
 * - Creating domain-specific exception hierarchies
 * - Hiding implementation details behind domain exceptions
 * - Preserving the full exception chain for debugging
 */
public class Exercise05 {

    // ========================================================================
    // TODO: Create a DataAccessException (unchecked) that:
    // - Extends RuntimeException
    // - Has constructors for (String message) and (String message, Throwable cause)
    // ========================================================================


    // ========================================================================
    // TODO: Create a UserNotFoundException (checked) that:
    // - Extends Exception
    // - Has a field: String userId
    // - Has constructors for (String userId) and (String userId, Throwable cause)
    // - Message should be "User not found: <userId>"
    // - Has a getter for userId
    // ========================================================================


    // ========================================================================
    // TODO: Create a DataCorruptionException (unchecked) that:
    // - Extends DataAccessException
    // - Has a constructor (String message, Throwable cause)
    // ========================================================================


    // ========================================================================
    // TODO: Create a FakeDatabase class that simulates database operations.
    //
    // This class demonstrates how low-level exceptions get wrapped in
    // domain-specific exceptions.
    //
    // Fields:
    // - Map<String, String> data (simulated database storage)
    // - boolean connected (simulates connection state)
    //
    // Constructor:
    // - Initialize data with some sample entries
    // - Set connected to true
    //
    // Methods:
    //
    // 1. String findUserById(String id) throws UserNotFoundException
    //    - If not connected, throw DataAccessException wrapping an
    //      IllegalStateException("Database connection lost")
    //    - If id is null, throw DataAccessException("Cannot query with null ID")
    //    - If id equals "corrupt", simulate a low-level error:
    //      throw DataCorruptionException wrapping a
    //      RuntimeException("Checksum mismatch in data block 0x4F2A")
    //    - If the user is not found in the map, throw UserNotFoundException(id)
    //    - Otherwise, return the user data
    //
    // 2. void disconnect()
    //    - Sets connected to false
    //
    // 3. void connect()
    //    - Sets connected to true
    // ========================================================================


    /**
     * Helper method to print the full exception chain.
     */
    public static void printExceptionChain(Throwable t) {
        System.out.println("Exception chain:");
        Throwable current = t;
        int depth = 0;
        while (current != null) {
            String indent = "  ".repeat(depth);
            System.out.println(indent + current.getClass().getSimpleName() + ": " + current.getMessage());
            current = current.getCause();
            depth++;
        }
    }

    public static void main(String[] args) {
        // TODO: Uncomment these tests once you've created the classes above

        /*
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
        */
    }
}
