/**
 * Exercise 01 - Safe Division (ANSWER)
 *
 * Demonstrates try/catch with multiple exception types for safe arithmetic.
 */
public class Exercise01 {

    /**
     * Divides two numbers given as strings, handling errors gracefully.
     */
    public static String safeDivide(String numeratorStr, String denominatorStr) {
        try {
            double numerator = Double.parseDouble(numeratorStr);
            double denominator = Double.parseDouble(denominatorStr);

            if (denominator == 0) {
                return "Error: Cannot divide by zero";
            }

            double result = numerator / denominator;
            return "Result: " + numeratorStr + " / " + denominatorStr + " = " + result;

        } catch (NumberFormatException e) {
            return "Error: Invalid number format - " + e.getMessage();
        } catch (NullPointerException e) {
            return "Error: Input cannot be null";
        }
    }

    /**
     * Divides two integers safely, returning Integer.MIN_VALUE on division by zero.
     */
    public static int safeDivideInts(int a, int b) {
        try {
            return a / b;
        } catch (ArithmeticException e) {
            System.err.println("Warning: Division by zero (" + a + " / " + b + ")");
            return Integer.MIN_VALUE;
        }
    }

    /**
     * Performs a chain of divisions, stopping at the first zero divisor.
     */
    public static double chainDivide(double start, double[] divisors) {
        double result = start;

        for (int i = 0; i < divisors.length; i++) {
            if (divisors[i] == 0) {
                System.out.println("Warning: Division by zero at index " + i
                    + ". Returning current result: " + result);
                return result;
            }
            result /= divisors[i];
        }

        return result;
    }

    public static void main(String[] args) {
        // Test safeDivide
        System.out.println("=== Safe Division (Strings) ===");
        System.out.println(safeDivide("10", "3"));
        System.out.println(safeDivide("10", "0"));
        System.out.println(safeDivide("abc", "3"));
        System.out.println(safeDivide("10", "xyz"));
        System.out.println(safeDivide("", "5"));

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
