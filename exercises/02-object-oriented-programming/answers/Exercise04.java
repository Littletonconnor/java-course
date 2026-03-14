/**
 * Exercise 04 - ANSWER: Encapsulation - ImmutablePerson
 *
 * Demonstrates immutability: once an ImmutablePerson is created, its fields
 * cannot change. The 'final' keyword on fields prevents reassignment even
 * from within the class, and the lack of setters prevents external modification.
 *
 * Immutable objects are inherently thread-safe and easier to reason about
 * because you know they will never change after construction.
 */
public class Exercise04 {

    static class ImmutablePerson {
        // 'final' means these fields can only be assigned once (in the constructor)
        private final String name;
        private final int age;
        private final String email;

        /**
         * Creates an ImmutablePerson with validated fields.
         * Once created, the person's data cannot be changed.
         */
        public ImmutablePerson(String name, int age, String email) {
            // Validate inputs before setting fields
            if (name == null || name.isEmpty()) {
                throw new IllegalArgumentException("Name cannot be null or empty");
            }
            if (age < 0) {
                throw new IllegalArgumentException("Age cannot be negative, got: " + age);
            }
            if (email == null || email.isEmpty()) {
                throw new IllegalArgumentException("Email cannot be null or empty");
            }

            this.name = name;
            this.age = age;
            this.email = email;
        }

        // Only getters -- no setters!
        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }

        public String getEmail() {
            return email;
        }

        @Override
        public String toString() {
            return "ImmutablePerson{name='" + name + "', age=" + age + ", email='" + email + "'}";
        }
    }

    public static void main(String[] args) {
        // Create an immutable person
        ImmutablePerson person = new ImmutablePerson("Alice", 30, "alice@example.com");

        // Print it
        System.out.println("Created: " + person);

        // Read fields via getters
        System.out.println("Name: " + person.getName());
        System.out.println("Age: " + person.getAge());
        System.out.println("Email: " + person.getEmail());

        // There are no setters, so you CANNOT do:
        // person.setName("Bob");     // Compile error: method does not exist
        // person.name = "Bob";       // Compile error: field is private

        // Even within the class, the fields are final, so they cannot be reassigned
        // after construction.

        System.out.println("\n=== Testing Validation ===");

        // Try creating with invalid data
        try {
            ImmutablePerson invalid = new ImmutablePerson("", 25, "test@test.com");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        try {
            ImmutablePerson invalid = new ImmutablePerson("Bob", -5, "bob@test.com");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        try {
            ImmutablePerson invalid = new ImmutablePerson("Charlie", 20, null);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        // The original person is unchanged and will always remain unchanged
        System.out.println("\nOriginal person is still: " + person);
    }
}
