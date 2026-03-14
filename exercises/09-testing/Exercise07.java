/**
 * Exercise 07 - @Nested Tests: UserService Test Organization
 *
 * Organize tests for a UserService using @Nested groups:
 * - Registration tests
 * - Authentication tests
 * - Profile update tests
 *
 * UserService features:
 * - register(String email, String password, String name): creates user
 *     - Throws if email already exists
 *     - Throws if password is too weak
 * - authenticate(String email, String password): returns User or throws
 *     - Throws if email not found
 *     - Throws if password incorrect
 *     - Tracks failed attempts, locks after 3 failures
 * - updateProfile(String userId, String newName, String newEmail): updates user
 *     - Throws if user not found
 *     - Throws if new email already taken by another user
 *
 * Use @Nested to group related tests:
 *   UserServiceTest
 *     Registration
 *       should register new user
 *       should reject duplicate email
 *       should reject weak password
 *     Authentication
 *       should authenticate with correct credentials
 *       should reject wrong password
 *       should lock after 3 failed attempts
 *     ProfileUpdate
 *       should update name
 *       should update email
 *       should reject duplicate email
 */

// TODO: Create User class: id, email, name, passwordHash

// TODO: Create UserService with a simple in-memory store

// TODO: Write UserServiceTest with @Nested groups:
//
// @DisplayName("UserService")
// class UserServiceTest {
//     private UserService service;
//
//     @BeforeEach
//     void setUp() { service = new UserService(); }
//
//     @Nested
//     @DisplayName("Registration")
//     class Registration {
//         @Test @DisplayName("should register a new user successfully")
//         void shouldRegisterNewUser() { ... }
//
//         @Test @DisplayName("should reject duplicate email")
//         void shouldRejectDuplicateEmail() { ... }
//
//         @Test @DisplayName("should reject weak password")
//         void shouldRejectWeakPassword() { ... }
//     }
//
//     @Nested
//     @DisplayName("Authentication")
//     class Authentication {
//         @BeforeEach
//         void registerUser() {
//             service.register("alice@example.com", "Str0ng!Pass", "Alice");
//         }
//         ... tests
//     }
//
//     @Nested
//     @DisplayName("Profile Update")
//     class ProfileUpdate { ... }
// }

public class Exercise07 {
    public static void main(String[] args) {
        System.out.println("This exercise requires JUnit 5 on the classpath.");
        System.out.println("Implement UserService and organize tests with @Nested.");
    }
}
