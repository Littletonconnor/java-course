/**
 * Exercise 06 - TDD: Roman Numeral Converter
 *
 * Build a RomanNumeralConverter using Test-Driven Development.
 * Write the test FIRST, then make it pass. Follow the Red-Green-Refactor cycle.
 *
 * Roman numeral rules:
 * - I=1, V=5, X=10, L=50, C=100, D=500, M=1000
 * - Subtractive notation: IV=4, IX=9, XL=40, XC=90, CD=400, CM=900
 * - Read left to right; if a smaller value precedes a larger, subtract it
 *
 * TDD Steps (follow this order):
 * 1. Test "I" -> 1 (RED, then GREEN)
 * 2. Test "V" -> 5
 * 3. Test "X" -> 10
 * 4. Test "II" -> 2
 * 5. Test "IV" -> 4 (subtractive!)
 * 6. Test "IX" -> 9
 * 7. Test "XLII" -> 42
 * 8. Test "MCMXCIV" -> 1994
 * 9. Test "MMXXIV" -> 2024
 * 10. Test invalid input throws exception
 *
 * Also implement toRoman(int number) converting Arabic to Roman:
 * 1. Test 1 -> "I"
 * 2. Test 4 -> "IV"
 * 3. Test 9 -> "IX"
 * 4. Test 1994 -> "MCMXCIV"
 *
 * Each step: write test (watch it fail) -> write minimum code (watch it pass) -> refactor
 */

// TODO: Create RomanNumeralConverter class
//   - int toArabic(String roman)
//   - String toRoman(int number)

// TODO: Create RomanNumeralConverterTest following TDD steps above
//
// class RomanNumeralConverterTest {
//     private RomanNumeralConverter converter;
//
//     @BeforeEach
//     void setUp() { converter = new RomanNumeralConverter(); }
//
//     // Step 1: Write this test first, watch it fail, then implement
//     @Test void shouldConvertI() { assertEquals(1, converter.toArabic("I")); }
//
//     // Step 2: Extend implementation to handle V
//     @Test void shouldConvertV() { assertEquals(5, converter.toArabic("V")); }
//
//     // ... continue step by step
// }

public class Exercise06 {
    public static void main(String[] args) {
        System.out.println("This exercise requires JUnit 5 on the classpath.");
        System.out.println("Follow TDD: write test first, then make it pass.");
        System.out.println("See the TDD steps in the comments above.");
    }
}
