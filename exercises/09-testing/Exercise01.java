/**
 * Exercise 01 - First Tests: StringCalculator
 *
 * Write JUnit 5 tests for a StringCalculator that has an add() method.
 * The add() method takes a string of comma-separated numbers and returns their sum.
 *
 * Rules:
 * - Empty string returns 0
 * - A single number returns that number
 * - Two or more comma-separated numbers return their sum
 * - Newlines between numbers are also valid delimiters: "1\n2,3" -> 6
 * - Negative numbers throw IllegalArgumentException with message listing the negatives
 *
 * Example:
 *   calculator.add("")       -> 0
 *   calculator.add("1")      -> 1
 *   calculator.add("1,2")    -> 3
 *   calculator.add("1,2,3")  -> 6
 *   calculator.add("1\n2,3") -> 6
 *   calculator.add("-1,2")   -> throws IllegalArgumentException("Negatives not allowed: -1")
 */

// TODO: First, implement the StringCalculator class

// class StringCalculator {
//     public int add(String numbers) {
//         // TODO: Implement according to the rules above
//     }
// }

// TODO: Then write the test class (would normally be in src/test/java/)
// Use JUnit 5 annotations: @Test, @DisplayName
// Test each rule with at least one test method:
//
// import org.junit.jupiter.api.*;
// import static org.junit.jupiter.api.Assertions.*;
//
// class StringCalculatorTest {
//
//     private StringCalculator calculator;
//
//     @BeforeEach
//     void setUp() {
//         calculator = new StringCalculator();
//     }
//
//     @Test
//     @DisplayName("should return 0 for empty string")
//     void shouldReturnZeroForEmptyString() {
//         // TODO: assertEquals(0, calculator.add(""));
//     }
//
//     @Test
//     @DisplayName("should return the number itself for single number")
//     void shouldReturnNumberForSingleNumber() {
//         // TODO
//     }
//
//     @Test
//     @DisplayName("should return sum for two comma-separated numbers")
//     void shouldReturnSumForTwoNumbers() {
//         // TODO
//     }
//
//     @Test
//     @DisplayName("should handle any amount of numbers")
//     void shouldHandleMultipleNumbers() {
//         // TODO
//     }
//
//     @Test
//     @DisplayName("should accept newline as delimiter")
//     void shouldAcceptNewlineDelimiter() {
//         // TODO
//     }
//
//     @Test
//     @DisplayName("should throw exception for negative numbers")
//     void shouldThrowForNegativeNumbers() {
//         // TODO: use assertThrows
//     }
// }

public class Exercise01 {
    public static void main(String[] args) {
        System.out.println("This exercise requires JUnit 5 on the classpath.");
        System.out.println("Implement StringCalculator and its tests.");
        System.out.println("Run with: mvn test or gradle test");
    }
}
