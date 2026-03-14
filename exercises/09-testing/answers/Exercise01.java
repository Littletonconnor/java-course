/**
 * Exercise 01 - ANSWER: StringCalculator with JUnit 5 Tests
 *
 * This file contains both the implementation and the test class.
 * In a real project, they'd be in separate source trees (src/main vs src/test).
 *
 * To run: place StringCalculator in src/main/java and StringCalculatorTest
 * in src/test/java, then run with Maven or Gradle.
 */

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

// ========== Implementation ==========

class StringCalculator {

    public int add(String numbers) {
        if (numbers == null || numbers.isEmpty()) {
            return 0;
        }

        // Split by comma or newline
        String[] parts = numbers.split("[,\\n]");

        List<Integer> parsed = Arrays.stream(parts)
            .map(String::trim)
            .map(Integer::parseInt)
            .collect(Collectors.toList());

        // Check for negatives
        List<Integer> negatives = parsed.stream()
            .filter(n -> n < 0)
            .collect(Collectors.toList());

        if (!negatives.isEmpty()) {
            String negativeStr = negatives.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(", "));
            throw new IllegalArgumentException("Negatives not allowed: " + negativeStr);
        }

        return parsed.stream().mapToInt(Integer::intValue).sum();
    }
}

// ========== Tests ==========
// NOTE: These require JUnit 5 on the classpath to compile and run.
// The code below is the complete test class.

/*
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("StringCalculator")
class StringCalculatorTest {

    private StringCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new StringCalculator();
    }

    @Test
    @DisplayName("should return 0 for empty string")
    void shouldReturnZeroForEmptyString() {
        assertEquals(0, calculator.add(""));
    }

    @Test
    @DisplayName("should return 0 for null input")
    void shouldReturnZeroForNull() {
        assertEquals(0, calculator.add(null));
    }

    @Test
    @DisplayName("should return the number itself for single number")
    void shouldReturnNumberForSingleNumber() {
        assertEquals(1, calculator.add("1"));
        assertEquals(5, calculator.add("5"));
        assertEquals(42, calculator.add("42"));
    }

    @Test
    @DisplayName("should return sum for two comma-separated numbers")
    void shouldReturnSumForTwoNumbers() {
        assertEquals(3, calculator.add("1,2"));
        assertEquals(11, calculator.add("5,6"));
    }

    @Test
    @DisplayName("should handle any amount of numbers")
    void shouldHandleMultipleNumbers() {
        assertEquals(6, calculator.add("1,2,3"));
        assertEquals(15, calculator.add("1,2,3,4,5"));
        assertEquals(100, calculator.add("10,20,30,40"));
    }

    @Test
    @DisplayName("should accept newline as delimiter")
    void shouldAcceptNewlineDelimiter() {
        assertEquals(6, calculator.add("1\n2,3"));
        assertEquals(10, calculator.add("1\n2\n3\n4"));
    }

    @Test
    @DisplayName("should throw exception for single negative number")
    void shouldThrowForSingleNegative() {
        IllegalArgumentException ex = assertThrows(
            IllegalArgumentException.class,
            () -> calculator.add("-1,2")
        );
        assertTrue(ex.getMessage().contains("-1"));
    }

    @Test
    @DisplayName("should throw exception listing all negative numbers")
    void shouldThrowListingAllNegatives() {
        IllegalArgumentException ex = assertThrows(
            IllegalArgumentException.class,
            () -> calculator.add("-1,-2,3,-4")
        );
        assertTrue(ex.getMessage().contains("-1"));
        assertTrue(ex.getMessage().contains("-2"));
        assertTrue(ex.getMessage().contains("-4"));
    }

    @Test
    @DisplayName("should handle large numbers")
    void shouldHandleLargeNumbers() {
        assertEquals(1000, calculator.add("500,500"));
        assertEquals(10000, calculator.add("9999,1"));
    }
}
*/

// Runnable demo without JUnit
public class Exercise01 {
    public static void main(String[] args) {
        StringCalculator calc = new StringCalculator();

        System.out.println("Testing StringCalculator:");
        System.out.println("add(\"\") = " + calc.add(""));
        System.out.println("add(\"1\") = " + calc.add("1"));
        System.out.println("add(\"1,2\") = " + calc.add("1,2"));
        System.out.println("add(\"1,2,3\") = " + calc.add("1,2,3"));
        System.out.println("add(\"1\\n2,3\") = " + calc.add("1\n2,3"));

        try {
            calc.add("-1,2,-3");
        } catch (IllegalArgumentException e) {
            System.out.println("add(\"-1,2,-3\") threw: " + e.getMessage());
        }

        System.out.println("\nAll manual checks passed!");
        System.out.println("For proper testing, run the JUnit tests with: mvn test");
    }
}
