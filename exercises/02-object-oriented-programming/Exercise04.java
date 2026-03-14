/**
 * Exercise 04: Encapsulation - ImmutablePerson
 *
 * Build an ImmutablePerson class whose fields can ONLY be set at construction
 * time and never changed afterward.
 *
 * Requirements:
 * 1. Fields: name (String), age (int), email (String)
 * 2. All fields are private and final
 * 3. Constructor sets all fields (validate: name not null/empty, age >= 0,
 *    email not null/empty)
 * 4. Only getter methods -- NO setters
 * 5. Override toString() to return a readable representation
 *
 * Why immutability?
 * - Thread-safe without synchronization
 * - Can be freely shared without defensive copying
 * - Easier to reason about (the object never changes after creation)
 *
 * Test in main() by creating ImmutablePerson objects and demonstrating
 * that they cannot be modified.
 */
public class Exercise04 {

    static class ImmutablePerson {
        // TODO: Declare private final fields: name, age, email

        // TODO: Constructor that takes all three fields
        //       Validate inputs:
        //       - name must not be null or empty
        //       - age must be >= 0
        //       - email must not be null or empty
        //       Throw IllegalArgumentException for invalid inputs

        // TODO: Getter for name

        // TODO: Getter for age

        // TODO: Getter for email

        // TODO: Override toString()
    }

    public static void main(String[] args) {
        // TODO: Create an ImmutablePerson
        // TODO: Print it using toString()
        // TODO: Show that you can read fields with getters
        // TODO: Show that there are no setters (you cannot change the fields)
        // TODO: Try creating an ImmutablePerson with invalid data (catch the exception)
    }
}
