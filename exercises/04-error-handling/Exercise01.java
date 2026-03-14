/**
 * Exercise 01 - Safe Division
 *
 * Write a method that divides two numbers, handling division by zero and
 * non-numeric input gracefully. Practice using try/catch with multiple
 * exception types.
 *
 * Learning objectives:
 * - Basic try/catch blocks
 * - Catching multiple exception types
 * - Providing meaningful error messages
 * - Returning results safely
 */
public class Exercise01 {

    /**
     * Divides two numbers given as strings.
     *
     * This method should:
     * 1. Parse both strings into doubles
     * 2. Check if the divisor is zero
     * 3. Return the result of the division
     *
     * If the input strings are not valid numbers, return a descriptive error message.
     * If the divisor is zero, return a descriptive error message.
     * On success, return the result as a string.
     *
     * @param numeratorStr   the numerator as a string
     * @param denominatorStr the denominator as a string
     * @return a string describing the result or the error
     */
    public static String safeDivide(String numeratorStr, String denominatorStr) {
        // TODO: Implement this method
        // Hints:
        // - Use Double.parseDouble() to convert strings to doubles
        // - Double.parseDouble() throws NumberFormatException for invalid input
        // - Check for division by zero before dividing
        // - Use try/catch to handle exceptions gracefully
        // - Return descriptive messages like "Error: ..." for failures
        //   and "Result: X / Y = Z" for success

        return null; // Replace this
    }

    /**
     * Divides two integers and returns the result.
     *
     * This method should handle:
     * - Division by zero (ArithmeticException)
     * - Return Integer.MIN_VALUE as a sentinel if division by zero occurs
     *
     * @param a the dividend
     * @param b the divisor
     * @return the result of a / b, or Integer.MIN_VALUE if b is zero
     */
    public static int safeDivideInts(int a, int b) {
        // TODO: Implement this method using try/catch
        // Note: Integer division by zero throws ArithmeticException
        // (unlike floating-point division, which returns Infinity)

        return 0; // Replace this
    }

    /**
     * Performs a chain of divisions: start / divisors[0] / divisors[1] / ...
     *
     * If any division fails (division by zero), stop and return the result
     * up to that point, printing a warning message.
     *
     * @param start    the starting value
     * @param divisors an array of divisors to apply in sequence
     * @return the final result after all successful divisions
     */
    public static double chainDivide(double start, double[] divisors) {
        // TODO: Implement this method
        // - Loop through the divisors array
        // - For each divisor, check if it's zero before dividing
        // - If a divisor is zero, print a warning and return the current result
        // - Otherwise, divide and continue

        return 0.0; // Replace this
    }

    public static void main(String[] args) {
        // Test safeDivide
        System.out.println("=== Safe Division (Strings) ===");
        System.out.println(safeDivide("10", "3"));      // Should show result
        System.out.println(safeDivide("10", "0"));       // Should show division by zero error
        System.out.println(safeDivide("abc", "3"));      // Should show number format error
        System.out.println(safeDivide("10", "xyz"));     // Should show number format error
        System.out.println(safeDivide("", "5"));         // Should show number format error

        System.out.println();

        // Test safeDivideInts
        System.out.println("=== Safe Division (Integers) ===");
        System.out.println("10 / 3 = " + safeDivideInts(10, 3));
        System.out.println("10 / 0 = " + safeDivideInts(10, 0));
        System.out.println("0 / 5 = " + safeDivideInts(0, 5));

        System.out.println();

        // Test chainDivide
        System.out.println("=== Chain Division ===");
        System.out.println("1000 / 2 / 5 / 10 = " +
            chainDivide(1000, new double[]{2, 5, 10}));
        System.out.println("1000 / 2 / 0 / 10 = " +
            chainDivide(1000, new double[]{2, 0, 10}));
    }
}
