/**
 * Exercise 03 - ANSWER: Parameterized Tests - Password Validator
 */

import java.util.*;
import java.util.stream.*;

// ========== Implementation ==========

class ValidationResult {
    private final boolean valid;
    private final List<String> errors;

    private ValidationResult(boolean valid, List<String> errors) {
        this.valid = valid;
        this.errors = Collections.unmodifiableList(errors);
    }

    public static ValidationResult success() {
        return new ValidationResult(true, Collections.emptyList());
    }

    public static ValidationResult failure(List<String> errors) {
        return new ValidationResult(false, errors);
    }

    public boolean isValid() { return valid; }
    public List<String> getErrors() { return errors; }

    @Override
    public String toString() {
        return valid ? "VALID" : "INVALID: " + errors;
    }
}

class PasswordValidator {
    private static final String SPECIAL_CHARS = "!@#$%^&*()_+-=";

    public ValidationResult validate(String password) {
        List<String> errors = new ArrayList<>();

        if (password == null || password.length() < 8) {
            errors.add("Must be at least 8 characters long");
        }

        if (password == null || !password.chars().anyMatch(Character::isUpperCase)) {
            errors.add("Must contain at least one uppercase letter");
        }

        if (password == null || !password.chars().anyMatch(Character::isLowerCase)) {
            errors.add("Must contain at least one lowercase letter");
        }

        if (password == null || !password.chars().anyMatch(Character::isDigit)) {
            errors.add("Must contain at least one digit");
        }

        if (password == null || password.chars().noneMatch(c -> SPECIAL_CHARS.indexOf(c) >= 0)) {
            errors.add("Must contain at least one special character");
        }

        return errors.isEmpty() ? ValidationResult.success() : ValidationResult.failure(errors);
    }
}

// ========== Tests (JUnit 5 with Parameterized) ==========

/*
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("PasswordValidator")
class PasswordValidatorTest {

    private PasswordValidator validator;

    @BeforeEach
    void setUp() {
        validator = new PasswordValidator();
    }

    // --- @ValueSource: Simple valid passwords ---

    @ParameterizedTest
    @ValueSource(strings = {"ValidPass1!", "Str0ng!Pass", "C0mpl3x!ty", "MyP@ssw0rd"})
    @DisplayName("should accept valid passwords")
    void shouldAcceptValidPasswords(String password) {
        ValidationResult result = validator.validate(password);
        assertTrue(result.isValid(), "Expected valid but got errors: " + result.getErrors());
    }

    // --- @ValueSource: Simple invalid passwords ---

    @ParameterizedTest
    @ValueSource(strings = {"short", "12345678", "NoDigits!", "ALLUPPER1!", "alllower1!", "NoSpecial1a"})
    @DisplayName("should reject invalid passwords")
    void shouldRejectInvalidPasswords(String password) {
        ValidationResult result = validator.validate(password);
        assertFalse(result.isValid(), "Expected invalid for: " + password);
    }

    // --- @CsvSource: Password + expected validity ---

    @ParameterizedTest
    @CsvSource({
        "ValidPass1!, true",
        "short, false",
        "NoSpecialChar1a, false",
        "nouppercase1!, false",
        "NOLOWERCASE1!, false",
        "NoDigits!abc, false",
        "Ab1!Ab1!, true"
    })
    @DisplayName("should validate passwords correctly")
    void shouldValidatePasswords(String password, boolean expectedValid) {
        ValidationResult result = validator.validate(password);
        assertEquals(expectedValid, result.isValid(),
            "Password: " + password + " | Errors: " + result.getErrors());
    }

    // --- @MethodSource: Complex test cases with expected errors ---

    @ParameterizedTest
    @MethodSource("providePasswordsWithExpectedErrors")
    @DisplayName("should return correct error messages")
    void shouldReturnCorrectErrors(String password, List<String> expectedErrors) {
        ValidationResult result = validator.validate(password);
        assertFalse(result.isValid());
        for (String expectedError : expectedErrors) {
            assertTrue(result.getErrors().stream().anyMatch(e -> e.contains(expectedError)),
                "Expected error containing '" + expectedError + "' but got: " + result.getErrors());
        }
    }

    static Stream<Arguments> providePasswordsWithExpectedErrors() {
        return Stream.of(
            Arguments.of("short", List.of("8 characters", "uppercase", "digit", "special")),
            Arguments.of("12345678", List.of("uppercase", "lowercase", "special")),
            Arguments.of("abcdefgh", List.of("uppercase", "digit", "special")),
            Arguments.of("ABCDEFGH", List.of("lowercase", "digit", "special")),
            Arguments.of("Abcdefgh", List.of("digit", "special")),
            Arguments.of("Abcdefg1", List.of("special"))
        );
    }

    @Test
    @DisplayName("should handle null password")
    void shouldHandleNull() {
        ValidationResult result = validator.validate(null);
        assertFalse(result.isValid());
        assertFalse(result.getErrors().isEmpty());
    }

    @Test
    @DisplayName("valid password should have no errors")
    void validPasswordShouldHaveNoErrors() {
        ValidationResult result = validator.validate("Str0ng!Pass");
        assertTrue(result.isValid());
        assertTrue(result.getErrors().isEmpty());
    }
}
*/

// Runnable demo without JUnit
public class Exercise03 {
    public static void main(String[] args) {
        PasswordValidator validator = new PasswordValidator();

        String[] passwords = {
            "ValidPass1!", "short", "12345678", "NoDigits!abc",
            "nouppercase1!", "NOLOWERCASE1!", "Abcdefg1", "C0mpl3x!ty"
        };

        for (String password : passwords) {
            ValidationResult result = validator.validate(password);
            System.out.printf("%-20s -> %s%n", password, result);
        }
    }
}
