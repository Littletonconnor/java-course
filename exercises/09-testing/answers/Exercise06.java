/**
 * Exercise 06 - ANSWER: TDD - Roman Numeral Converter
 */

import java.util.*;

// ========== Implementation (built incrementally via TDD) ==========

class RomanNumeralConverter {

    private static final LinkedHashMap<String, Integer> ROMAN_TO_ARABIC = new LinkedHashMap<>();
    private static final LinkedHashMap<Integer, String> ARABIC_TO_ROMAN = new LinkedHashMap<>();

    static {
        // Order matters: longer strings first for subtractive notation
        ROMAN_TO_ARABIC.put("M", 1000);
        ROMAN_TO_ARABIC.put("CM", 900);
        ROMAN_TO_ARABIC.put("D", 500);
        ROMAN_TO_ARABIC.put("CD", 400);
        ROMAN_TO_ARABIC.put("C", 100);
        ROMAN_TO_ARABIC.put("XC", 90);
        ROMAN_TO_ARABIC.put("L", 50);
        ROMAN_TO_ARABIC.put("XL", 40);
        ROMAN_TO_ARABIC.put("X", 10);
        ROMAN_TO_ARABIC.put("IX", 9);
        ROMAN_TO_ARABIC.put("V", 5);
        ROMAN_TO_ARABIC.put("IV", 4);
        ROMAN_TO_ARABIC.put("I", 1);

        // Reverse mapping for Arabic -> Roman
        ARABIC_TO_ROMAN.put(1000, "M");
        ARABIC_TO_ROMAN.put(900, "CM");
        ARABIC_TO_ROMAN.put(500, "D");
        ARABIC_TO_ROMAN.put(400, "CD");
        ARABIC_TO_ROMAN.put(100, "C");
        ARABIC_TO_ROMAN.put(90, "XC");
        ARABIC_TO_ROMAN.put(50, "L");
        ARABIC_TO_ROMAN.put(40, "XL");
        ARABIC_TO_ROMAN.put(10, "X");
        ARABIC_TO_ROMAN.put(9, "IX");
        ARABIC_TO_ROMAN.put(5, "V");
        ARABIC_TO_ROMAN.put(4, "IV");
        ARABIC_TO_ROMAN.put(1, "I");
    }

    public int toArabic(String roman) {
        if (roman == null || roman.isEmpty()) {
            throw new IllegalArgumentException("Input cannot be null or empty");
        }

        String upper = roman.toUpperCase();
        int result = 0;
        int i = 0;

        while (i < upper.length()) {
            // Try two-character match first (subtractive notation)
            if (i + 1 < upper.length()) {
                String twoChar = upper.substring(i, i + 2);
                if (ROMAN_TO_ARABIC.containsKey(twoChar)) {
                    result += ROMAN_TO_ARABIC.get(twoChar);
                    i += 2;
                    continue;
                }
            }

            // Single character match
            String oneChar = upper.substring(i, i + 1);
            if (ROMAN_TO_ARABIC.containsKey(oneChar)) {
                result += ROMAN_TO_ARABIC.get(oneChar);
                i++;
            } else {
                throw new IllegalArgumentException("Invalid Roman numeral character: " + oneChar);
            }
        }

        return result;
    }

    public String toRoman(int number) {
        if (number <= 0 || number > 3999) {
            throw new IllegalArgumentException("Number must be between 1 and 3999, got: " + number);
        }

        StringBuilder result = new StringBuilder();
        int remaining = number;

        for (Map.Entry<Integer, String> entry : ARABIC_TO_ROMAN.entrySet()) {
            int value = entry.getKey();
            String symbol = entry.getValue();
            while (remaining >= value) {
                result.append(symbol);
                remaining -= value;
            }
        }

        return result.toString();
    }
}

// ========== Tests (JUnit 5, following TDD order) ==========

/*
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("RomanNumeralConverter (TDD)")
class RomanNumeralConverterTest {

    private RomanNumeralConverter converter;

    @BeforeEach
    void setUp() {
        converter = new RomanNumeralConverter();
    }

    // === TDD Step 1: Single characters ===

    @Test @DisplayName("I -> 1")
    void shouldConvertI() { assertEquals(1, converter.toArabic("I")); }

    @Test @DisplayName("V -> 5")
    void shouldConvertV() { assertEquals(5, converter.toArabic("V")); }

    @Test @DisplayName("X -> 10")
    void shouldConvertX() { assertEquals(10, converter.toArabic("X")); }

    @Test @DisplayName("L -> 50")
    void shouldConvertL() { assertEquals(50, converter.toArabic("L")); }

    @Test @DisplayName("C -> 100")
    void shouldConvertC() { assertEquals(100, converter.toArabic("C")); }

    @Test @DisplayName("D -> 500")
    void shouldConvertD() { assertEquals(500, converter.toArabic("D")); }

    @Test @DisplayName("M -> 1000")
    void shouldConvertM() { assertEquals(1000, converter.toArabic("M")); }

    // === TDD Step 2: Additive notation ===

    @Test @DisplayName("II -> 2")
    void shouldConvertII() { assertEquals(2, converter.toArabic("II")); }

    @Test @DisplayName("III -> 3")
    void shouldConvertIII() { assertEquals(3, converter.toArabic("III")); }

    @Test @DisplayName("VIII -> 8")
    void shouldConvertVIII() { assertEquals(8, converter.toArabic("VIII")); }

    // === TDD Step 3: Subtractive notation ===

    @Test @DisplayName("IV -> 4")
    void shouldConvertIV() { assertEquals(4, converter.toArabic("IV")); }

    @Test @DisplayName("IX -> 9")
    void shouldConvertIX() { assertEquals(9, converter.toArabic("IX")); }

    @Test @DisplayName("XL -> 40")
    void shouldConvertXL() { assertEquals(40, converter.toArabic("XL")); }

    @Test @DisplayName("XC -> 90")
    void shouldConvertXC() { assertEquals(90, converter.toArabic("XC")); }

    @Test @DisplayName("CD -> 400")
    void shouldConvertCD() { assertEquals(400, converter.toArabic("CD")); }

    @Test @DisplayName("CM -> 900")
    void shouldConvertCM() { assertEquals(900, converter.toArabic("CM")); }

    // === TDD Step 4: Complex numbers ===

    @Test @DisplayName("XLII -> 42")
    void shouldConvertXLII() { assertEquals(42, converter.toArabic("XLII")); }

    @Test @DisplayName("MCMXCIV -> 1994")
    void shouldConvertMCMXCIV() { assertEquals(1994, converter.toArabic("MCMXCIV")); }

    @Test @DisplayName("MMXXIV -> 2024")
    void shouldConvertMMXXIV() { assertEquals(2024, converter.toArabic("MMXXIV")); }

    @Test @DisplayName("MMMCMXCIX -> 3999")
    void shouldConvertMax() { assertEquals(3999, converter.toArabic("MMMCMXCIX")); }

    // === TDD Step 5: Error handling ===

    @Test @DisplayName("null input should throw exception")
    void shouldThrowForNull() {
        assertThrows(IllegalArgumentException.class, () -> converter.toArabic(null));
    }

    @Test @DisplayName("empty input should throw exception")
    void shouldThrowForEmpty() {
        assertThrows(IllegalArgumentException.class, () -> converter.toArabic(""));
    }

    @Test @DisplayName("invalid character should throw exception")
    void shouldThrowForInvalidChar() {
        assertThrows(IllegalArgumentException.class, () -> converter.toArabic("ABC"));
    }

    // === TDD Step 6: Arabic to Roman ===

    @Test @DisplayName("1 -> I")
    void shouldConvert1() { assertEquals("I", converter.toRoman(1)); }

    @Test @DisplayName("4 -> IV")
    void shouldConvert4() { assertEquals("IV", converter.toRoman(4)); }

    @Test @DisplayName("9 -> IX")
    void shouldConvert9() { assertEquals("IX", converter.toRoman(9)); }

    @Test @DisplayName("42 -> XLII")
    void shouldConvert42() { assertEquals("XLII", converter.toRoman(42)); }

    @Test @DisplayName("1994 -> MCMXCIV")
    void shouldConvert1994() { assertEquals("MCMXCIV", converter.toRoman(1994)); }

    @Test @DisplayName("2024 -> MMXXIV")
    void shouldConvert2024() { assertEquals("MMXXIV", converter.toRoman(2024)); }

    @Test @DisplayName("0 should throw exception")
    void shouldThrowForZero() {
        assertThrows(IllegalArgumentException.class, () -> converter.toRoman(0));
    }

    @Test @DisplayName("negative should throw exception")
    void shouldThrowForNegative() {
        assertThrows(IllegalArgumentException.class, () -> converter.toRoman(-1));
    }

    // === Roundtrip test ===

    @Test @DisplayName("roundtrip: toRoman then toArabic should return original")
    void shouldRoundtrip() {
        for (int i = 1; i <= 3999; i++) {
            String roman = converter.toRoman(i);
            int arabic = converter.toArabic(roman);
            assertEquals(i, arabic, "Roundtrip failed for " + i + " -> " + roman);
        }
    }
}
*/

// Runnable demo without JUnit
public class Exercise06 {
    public static void main(String[] args) {
        RomanNumeralConverter converter = new RomanNumeralConverter();

        // toArabic tests
        String[][] toArabicTests = {
            {"I", "1"}, {"V", "5"}, {"X", "10"}, {"IV", "4"}, {"IX", "9"},
            {"XLII", "42"}, {"MCMXCIV", "1994"}, {"MMXXIV", "2024"}
        };

        System.out.println("=== Roman to Arabic ===");
        for (String[] test : toArabicTests) {
            int result = converter.toArabic(test[0]);
            int expected = Integer.parseInt(test[1]);
            String status = result == expected ? "PASS" : "FAIL";
            System.out.printf("  %s: %s -> %d (expected %d)%n", status, test[0], result, expected);
        }

        // toRoman tests
        int[][] toRomanTests = {{1, 1}, {4, 4}, {9, 9}, {42, 42}, {1994, 1994}, {2024, 2024}};
        String[] expectedRomans = {"I", "IV", "IX", "XLII", "MCMXCIV", "MMXXIV"};

        System.out.println("\n=== Arabic to Roman ===");
        for (int i = 0; i < toRomanTests.length; i++) {
            String result = converter.toRoman(toRomanTests[i][0]);
            String status = result.equals(expectedRomans[i]) ? "PASS" : "FAIL";
            System.out.printf("  %s: %d -> %s (expected %s)%n", status, toRomanTests[i][0], result, expectedRomans[i]);
        }

        // Error handling
        System.out.println("\n=== Error Handling ===");
        try { converter.toArabic(null); } catch (IllegalArgumentException e) {
            System.out.println("  PASS: null input caught: " + e.getMessage());
        }
        try { converter.toRoman(0); } catch (IllegalArgumentException e) {
            System.out.println("  PASS: zero caught: " + e.getMessage());
        }
    }
}
