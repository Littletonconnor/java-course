/**
 * Exercise 01 - ANSWER: Variables & Output
 *
 * This solution declares a variable of each primitive type plus String,
 * then prints each one with a descriptive label.
 */
public class Exercise01 {

    public static void main(String[] args) {
        // Declare a variable of each primitive type
        byte myByte = 127;              // Max value for byte
        short myShort = 32000;          // A typical short value
        int myInt = 42;                 // The answer to everything
        long myLong = 9876543210L;      // Note the L suffix for long literals
        float myFloat = 3.14f;          // Note the f suffix for float literals
        double myDouble = 2.718281828;  // More precise than float
        boolean myBoolean = true;       // Only true or false
        char myChar = 'J';              // Single character in single quotes

        // String is not a primitive but is essential
        String myString = "Hello, Java!";

        // Print each variable with a descriptive label
        System.out.println("=== Primitive Types ===");
        System.out.println("byte value: " + myByte);
        System.out.println("short value: " + myShort);
        System.out.println("int value: " + myInt);
        System.out.println("long value: " + myLong);
        System.out.println("float value: " + myFloat);
        System.out.println("double value: " + myDouble);
        System.out.println("boolean value: " + myBoolean);
        System.out.println("char value: " + myChar);

        System.out.println("\n=== String (Reference Type) ===");
        System.out.println("String value: " + myString);

        // Bonus: Show the size ranges of each type
        System.out.println("\n=== Type Ranges ===");
        System.out.println("byte range: " + Byte.MIN_VALUE + " to " + Byte.MAX_VALUE);
        System.out.println("short range: " + Short.MIN_VALUE + " to " + Short.MAX_VALUE);
        System.out.println("int range: " + Integer.MIN_VALUE + " to " + Integer.MAX_VALUE);
        System.out.println("long range: " + Long.MIN_VALUE + " to " + Long.MAX_VALUE);
    }
}
