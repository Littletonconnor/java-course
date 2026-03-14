import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/**
 * Exercise 04 - Input Validation: User Registration
 *
 * Build a user registration validator that checks name, email, and age
 * with descriptive error messages. Practice defensive programming and
 * collecting multiple validation errors.
 *
 * Learning objectives:
 * - Defensive programming with input validation
 * - Collecting multiple errors vs failing on the first one
 * - Creating a ValidationException with a list of errors
 * - Using guard clauses for fail-fast validation
 */
public class Exercise04 {

    // ========================================================================
    // TODO: Create a ValidationException class (unchecked)
    //
    // This should:
    // - Extend RuntimeException
    // - Have a field: List<String> errors
    // - Constructor takes List<String> errors
    //   * Message should join all errors, e.g., "Validation failed: [error1, error2]"
    // - Have a getter: List<String> getErrors()
    // ========================================================================


    // ========================================================================
    // TODO: Create a UserRegistration record or class with fields:
    //   String name, String email, int age
    //
    // Include a toString() method for display.
    // ========================================================================


    // ========================================================================
    // TODO: Create a UserValidator class with the following static methods:
    //
    // 1. validate(String name, String email, int age) -> UserRegistration
    //    * Collects ALL validation errors (don't stop at the first one)
    //    * If there are errors, throw ValidationException with the full list
    //    * If valid, return a new UserRegistration
    //
    // 2. validateName(String name) -> List<String>
    //    * Name must not be null or blank -> "Name is required"
    //    * Name must be at least 2 characters -> "Name must be at least 2 characters"
    //    * Name must be at most 50 characters -> "Name must be at most 50 characters"
    //    * Name must contain only letters and spaces -> "Name must contain only letters and spaces"
    //
    // 3. validateEmail(String email) -> List<String>
    //    * Email must not be null or blank -> "Email is required"
    //    * Email must contain exactly one @ -> "Email must contain a valid @ symbol"
    //    * Email must have a domain with a dot -> "Email must have a valid domain"
    //    * Email local part (before @) must not be empty -> "Email must have a local part before @"
    //
    // 4. validateAge(int age) -> List<String>
    //    * Age must be at least 13 -> "Must be at least 13 years old"
    //    * Age must be at most 120 -> "Age must be 120 or less"
    //
    // Each validate method returns a list of error messages (empty if valid).
    // ========================================================================


    public static void main(String[] args) {
        // TODO: Uncomment these tests once you've created the classes above

        /*
        System.out.println("=== User Registration Validation ===");

        // Test 1: Valid registration
        System.out.println("\n--- Valid User ---");
        try {
            UserRegistration user = UserValidator.validate("John Doe", "john@example.com", 25);
            System.out.println("Registered: " + user);
        } catch (ValidationException e) {
            System.err.println("Unexpected: " + e.getMessage());
        }

        // Test 2: Multiple errors
        System.out.println("\n--- Multiple Errors ---");
        try {
            UserValidator.validate("", "invalid-email", 10);
            System.out.println("This should not print!");
        } catch (ValidationException e) {
            System.out.println("Caught validation errors:");
            for (String error : e.getErrors()) {
                System.out.println("  - " + error);
            }
        }

        // Test 3: Null inputs
        System.out.println("\n--- Null Inputs ---");
        try {
            UserValidator.validate(null, null, 25);
            System.out.println("This should not print!");
        } catch (ValidationException e) {
            System.out.println("Caught validation errors:");
            for (String error : e.getErrors()) {
                System.out.println("  - " + error);
            }
        }

        // Test 4: Edge cases
        System.out.println("\n--- Edge Cases ---");
        try {
            UserValidator.validate("Jo", "a@b.c", 13);
            System.out.println("Minimum valid inputs accepted.");
        } catch (ValidationException e) {
            System.out.println("Errors: " + e.getErrors());
        }

        // Test 5: Name with numbers
        System.out.println("\n--- Invalid Name Characters ---");
        try {
            UserValidator.validate("John123", "john@example.com", 25);
            System.out.println("This should not print!");
        } catch (ValidationException e) {
            System.out.println("Caught validation errors:");
            for (String error : e.getErrors()) {
                System.out.println("  - " + error);
            }
        }

        // Test 6: Age boundaries
        System.out.println("\n--- Age Boundaries ---");
        try {
            UserValidator.validate("Elder", "elder@example.com", 121);
            System.out.println("This should not print!");
        } catch (ValidationException e) {
            System.out.println("Caught: " + e.getErrors());
        }
        */
    }
}
