import java.util.ArrayList;
import java.util.List;

/**
 * Exercise 04 - Input Validation: User Registration (ANSWER)
 *
 * Demonstrates comprehensive input validation with collected error messages.
 */
public class Exercise04 {

    // Validation exception that collects multiple errors
    static class ValidationException extends RuntimeException {
        private final List<String> errors;

        public ValidationException(List<String> errors) {
            super("Validation failed: " + errors);
            this.errors = new ArrayList<>(errors);
        }

        public List<String> getErrors() {
            return errors;
        }
    }

    // Simple class representing a user registration
    static class UserRegistration {
        private final String name;
        private final String email;
        private final int age;

        public UserRegistration(String name, String email, int age) {
            this.name = name;
            this.email = email;
            this.age = age;
        }

        @Override
        public String toString() {
            return String.format("UserRegistration{name='%s', email='%s', age=%d}",
                name, email, age);
        }
    }

    // Validator with comprehensive validation rules
    static class UserValidator {

        public static UserRegistration validate(String name, String email, int age) {
            List<String> errors = new ArrayList<>();
            errors.addAll(validateName(name));
            errors.addAll(validateEmail(email));
            errors.addAll(validateAge(age));

            if (!errors.isEmpty()) {
                throw new ValidationException(errors);
            }

            return new UserRegistration(name, email, age);
        }

        public static List<String> validateName(String name) {
            List<String> errors = new ArrayList<>();

            if (name == null || name.isBlank()) {
                errors.add("Name is required");
                return errors; // Can't validate further if null/blank
            }

            if (name.length() < 2) {
                errors.add("Name must be at least 2 characters");
            }

            if (name.length() > 50) {
                errors.add("Name must be at most 50 characters");
            }

            if (!name.matches("[a-zA-Z ]+")) {
                errors.add("Name must contain only letters and spaces");
            }

            return errors;
        }

        public static List<String> validateEmail(String email) {
            List<String> errors = new ArrayList<>();

            if (email == null || email.isBlank()) {
                errors.add("Email is required");
                return errors;
            }

            // Count @ symbols
            long atCount = email.chars().filter(ch -> ch == '@').count();
            if (atCount != 1) {
                errors.add("Email must contain a valid @ symbol");
                return errors; // Can't validate further without @
            }

            int atIndex = email.indexOf('@');
            String localPart = email.substring(0, atIndex);
            String domainPart = email.substring(atIndex + 1);

            if (localPart.isEmpty()) {
                errors.add("Email must have a local part before @");
            }

            if (!domainPart.contains(".")) {
                errors.add("Email must have a valid domain");
            }

            return errors;
        }

        public static List<String> validateAge(int age) {
            List<String> errors = new ArrayList<>();

            if (age < 13) {
                errors.add("Must be at least 13 years old");
            }

            if (age > 120) {
                errors.add("Age must be 120 or less");
            }

            return errors;
        }
    }

    public static void main(String[] args) {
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
    }
}
