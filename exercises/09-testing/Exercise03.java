/**
 * Exercise 03 - Parameterized Tests: Password Validator
 *
 * Create a PasswordValidator and test it with @ParameterizedTest using
 * multiple input cases.
 *
 * Password rules:
 * - At least 8 characters long
 * - Contains at least one uppercase letter
 * - Contains at least one lowercase letter
 * - Contains at least one digit
 * - Contains at least one special character (!@#$%^&*()_+-=)
 *
 * The validator should return a ValidationResult with:
 * - boolean isValid
 * - List<String> errors (empty if valid)
 *
 * Write parameterized tests using:
 * - @ValueSource for simple valid/invalid passwords
 * - @CsvSource for password + expected validity pairs
 * - @MethodSource for complex test cases with expected error messages
 */

// TODO: Create ValidationResult class
//   - boolean isValid()
//   - List<String> getErrors()

// TODO: Create PasswordValidator class
//   - ValidationResult validate(String password)
//   - Returns appropriate errors for each failed rule

// TODO: Write PasswordValidatorTest with parameterized tests:
//
// @ParameterizedTest
// @ValueSource(strings = {"ValidPass1!", "Str0ng!Pass", "C0mpl3x!ty"})
// void shouldAcceptValidPasswords(String password) { ... }
//
// @ParameterizedTest
// @ValueSource(strings = {"short", "12345678", "NoDigits!", "NOLOWER1!"})
// void shouldRejectInvalidPasswords(String password) { ... }
//
// @ParameterizedTest
// @CsvSource({
//     "ValidPass1!, true",
//     "short, false",
//     "NoSpecialChar1, false",
//     "nouppercase1!, false"
// })
// void shouldValidatePasswords(String password, boolean expected) { ... }
//
// @ParameterizedTest
// @MethodSource("providePasswordsWithExpectedErrors")
// void shouldReturnCorrectErrors(String password, List<String> expectedErrors) { ... }
//
// static Stream<Arguments> providePasswordsWithExpectedErrors() { ... }

public class Exercise03 {
    public static void main(String[] args) {
        System.out.println("This exercise requires JUnit 5 on the classpath.");
        System.out.println("Implement PasswordValidator and parameterized tests.");
    }
}
