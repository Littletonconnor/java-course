/**
 * Exercise 07 - ANSWER: @Nested Tests - UserService
 */

import java.util.*;

// ========== Implementation ==========

class User {
    private final String id;
    private String email;
    private String name;
    private String passwordHash;
    private int failedLoginAttempts;
    private boolean locked;

    public User(String id, String email, String name, String passwordHash) {
        this.id = id;
        this.email = email;
        this.name = name;
        this.passwordHash = passwordHash;
        this.failedLoginAttempts = 0;
        this.locked = false;
    }

    public String getId() { return id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPasswordHash() { return passwordHash; }
    public int getFailedLoginAttempts() { return failedLoginAttempts; }
    public void incrementFailedAttempts() { this.failedLoginAttempts++; }
    public void resetFailedAttempts() { this.failedLoginAttempts = 0; }
    public boolean isLocked() { return locked; }
    public void setLocked(boolean locked) { this.locked = locked; }

    @Override
    public String toString() {
        return String.format("User{id='%s', email='%s', name='%s', locked=%s}", id, email, name, locked);
    }
}

class UserService {
    private final Map<String, User> usersByEmail = new HashMap<>();
    private final Map<String, User> usersById = new HashMap<>();
    private static final int MAX_FAILED_ATTEMPTS = 3;

    public User register(String email, String password, String name) {
        if (email == null || email.isEmpty()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        }
        if (usersByEmail.containsKey(email)) {
            throw new IllegalStateException("Email already registered: " + email);
        }
        if (!isStrongPassword(password)) {
            throw new IllegalArgumentException(
                "Password too weak: must be at least 8 chars with uppercase, lowercase, and digit");
        }

        String id = UUID.randomUUID().toString().substring(0, 8);
        String hash = Integer.toHexString(password.hashCode()); // Simple hash for demo
        User user = new User(id, email, name, hash);
        usersByEmail.put(email, user);
        usersById.put(id, user);
        return user;
    }

    public User authenticate(String email, String password) {
        User user = usersByEmail.get(email);
        if (user == null) {
            throw new IllegalArgumentException("User not found: " + email);
        }
        if (user.isLocked()) {
            throw new IllegalStateException("Account is locked due to too many failed attempts");
        }

        String hash = Integer.toHexString(password.hashCode());
        if (!hash.equals(user.getPasswordHash())) {
            user.incrementFailedAttempts();
            if (user.getFailedLoginAttempts() >= MAX_FAILED_ATTEMPTS) {
                user.setLocked(true);
            }
            throw new IllegalArgumentException("Incorrect password");
        }

        user.resetFailedAttempts();
        return user;
    }

    public User updateProfile(String userId, String newName, String newEmail) {
        User user = usersById.get(userId);
        if (user == null) {
            throw new IllegalArgumentException("User not found: " + userId);
        }

        // Check if new email is taken by someone else
        if (newEmail != null && !newEmail.equals(user.getEmail())) {
            User existing = usersByEmail.get(newEmail);
            if (existing != null && !existing.getId().equals(userId)) {
                throw new IllegalStateException("Email already taken: " + newEmail);
            }
            usersByEmail.remove(user.getEmail());
            user.setEmail(newEmail);
            usersByEmail.put(newEmail, user);
        }

        if (newName != null) {
            user.setName(newName);
        }

        return user;
    }

    private boolean isStrongPassword(String password) {
        if (password == null || password.length() < 8) return false;
        boolean hasUpper = password.chars().anyMatch(Character::isUpperCase);
        boolean hasLower = password.chars().anyMatch(Character::isLowerCase);
        boolean hasDigit = password.chars().anyMatch(Character::isDigit);
        return hasUpper && hasLower && hasDigit;
    }
}

// ========== Tests (JUnit 5 with @Nested) ==========

/*
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("UserService")
class UserServiceTest {

    private UserService service;

    @BeforeEach
    void setUp() {
        service = new UserService();
    }

    @Nested
    @DisplayName("Registration")
    class Registration {

        @Test
        @DisplayName("should register a new user successfully")
        void shouldRegisterNewUser() {
            User user = service.register("alice@example.com", "Str0ngPass", "Alice");
            assertNotNull(user);
            assertEquals("alice@example.com", user.getEmail());
            assertEquals("Alice", user.getName());
            assertNotNull(user.getId());
        }

        @Test
        @DisplayName("should reject duplicate email")
        void shouldRejectDuplicateEmail() {
            service.register("alice@example.com", "Str0ngPass", "Alice");
            assertThrows(IllegalStateException.class,
                () -> service.register("alice@example.com", "An0therPass", "Alice2"));
        }

        @Test
        @DisplayName("should reject weak password - too short")
        void shouldRejectShortPassword() {
            assertThrows(IllegalArgumentException.class,
                () -> service.register("alice@example.com", "Short1", "Alice"));
        }

        @Test
        @DisplayName("should reject weak password - no uppercase")
        void shouldRejectNoUppercase() {
            assertThrows(IllegalArgumentException.class,
                () -> service.register("alice@example.com", "nouppercase1", "Alice"));
        }

        @Test
        @DisplayName("should reject weak password - no digit")
        void shouldRejectNoDigit() {
            assertThrows(IllegalArgumentException.class,
                () -> service.register("alice@example.com", "NoDigitHere", "Alice"));
        }

        @Test
        @DisplayName("should reject null email")
        void shouldRejectNullEmail() {
            assertThrows(IllegalArgumentException.class,
                () -> service.register(null, "Str0ngPass", "Alice"));
        }
    }

    @Nested
    @DisplayName("Authentication")
    class Authentication {

        @BeforeEach
        void registerUser() {
            service.register("alice@example.com", "Str0ngPass", "Alice");
        }

        @Test
        @DisplayName("should authenticate with correct credentials")
        void shouldAuthenticateWithCorrectCredentials() {
            User user = service.authenticate("alice@example.com", "Str0ngPass");
            assertNotNull(user);
            assertEquals("alice@example.com", user.getEmail());
        }

        @Test
        @DisplayName("should reject wrong password")
        void shouldRejectWrongPassword() {
            assertThrows(IllegalArgumentException.class,
                () -> service.authenticate("alice@example.com", "WrongPass1"));
        }

        @Test
        @DisplayName("should reject unknown email")
        void shouldRejectUnknownEmail() {
            assertThrows(IllegalArgumentException.class,
                () -> service.authenticate("unknown@example.com", "Str0ngPass"));
        }

        @Test
        @DisplayName("should lock account after 3 failed attempts")
        void shouldLockAfterThreeFailedAttempts() {
            // Fail 3 times
            for (int i = 0; i < 3; i++) {
                assertThrows(IllegalArgumentException.class,
                    () -> service.authenticate("alice@example.com", "Wrong1Pass"));
            }

            // Next attempt should fail with locked message
            IllegalStateException ex = assertThrows(IllegalStateException.class,
                () -> service.authenticate("alice@example.com", "Str0ngPass"));
            assertTrue(ex.getMessage().contains("locked"));
        }

        @Test
        @DisplayName("successful login should reset failed attempts")
        void successfulLoginShouldResetAttempts() {
            // Fail twice
            assertThrows(IllegalArgumentException.class,
                () -> service.authenticate("alice@example.com", "Wrong1Pass"));
            assertThrows(IllegalArgumentException.class,
                () -> service.authenticate("alice@example.com", "Wrong1Pass"));

            // Succeed
            User user = service.authenticate("alice@example.com", "Str0ngPass");
            assertEquals(0, user.getFailedLoginAttempts());

            // Fail twice more - should NOT be locked (counter was reset)
            assertThrows(IllegalArgumentException.class,
                () -> service.authenticate("alice@example.com", "Wrong1Pass"));
            assertThrows(IllegalArgumentException.class,
                () -> service.authenticate("alice@example.com", "Wrong1Pass"));

            // Still not locked
            assertDoesNotThrow(() -> service.authenticate("alice@example.com", "Str0ngPass"));
        }
    }

    @Nested
    @DisplayName("Profile Update")
    class ProfileUpdate {

        private User registeredUser;

        @BeforeEach
        void registerUser() {
            registeredUser = service.register("alice@example.com", "Str0ngPass", "Alice");
        }

        @Test
        @DisplayName("should update name")
        void shouldUpdateName() {
            User updated = service.updateProfile(registeredUser.getId(), "Alice Smith", null);
            assertEquals("Alice Smith", updated.getName());
            assertEquals("alice@example.com", updated.getEmail()); // Unchanged
        }

        @Test
        @DisplayName("should update email")
        void shouldUpdateEmail() {
            User updated = service.updateProfile(registeredUser.getId(), null, "newalice@example.com");
            assertEquals("newalice@example.com", updated.getEmail());
            assertEquals("Alice", updated.getName()); // Unchanged
        }

        @Test
        @DisplayName("should update both name and email")
        void shouldUpdateBoth() {
            User updated = service.updateProfile(registeredUser.getId(), "Alice Smith", "newalice@example.com");
            assertEquals("Alice Smith", updated.getName());
            assertEquals("newalice@example.com", updated.getEmail());
        }

        @Test
        @DisplayName("should reject duplicate email from another user")
        void shouldRejectDuplicateEmail() {
            service.register("bob@example.com", "Str0ngPass", "Bob");
            assertThrows(IllegalStateException.class,
                () -> service.updateProfile(registeredUser.getId(), null, "bob@example.com"));
        }

        @Test
        @DisplayName("should allow keeping same email")
        void shouldAllowSameEmail() {
            assertDoesNotThrow(
                () -> service.updateProfile(registeredUser.getId(), null, "alice@example.com"));
        }

        @Test
        @DisplayName("should throw for unknown user ID")
        void shouldThrowForUnknownId() {
            assertThrows(IllegalArgumentException.class,
                () -> service.updateProfile("unknown-id", "Name", null));
        }
    }
}
*/

// Runnable demo without JUnit
public class Exercise07 {
    public static void main(String[] args) {
        UserService service = new UserService();

        System.out.println("=== Registration ===");
        User alice = service.register("alice@example.com", "Str0ngPass", "Alice");
        System.out.println("Registered: " + alice);

        try {
            service.register("alice@example.com", "An0therPass", "Alice2");
        } catch (IllegalStateException e) {
            System.out.println("Duplicate rejected: " + e.getMessage());
        }

        System.out.println("\n=== Authentication ===");
        User authed = service.authenticate("alice@example.com", "Str0ngPass");
        System.out.println("Authenticated: " + authed);

        try {
            service.authenticate("alice@example.com", "WrongPass");
        } catch (IllegalArgumentException e) {
            System.out.println("Wrong password: " + e.getMessage());
        }

        System.out.println("\n=== Profile Update ===");
        User updated = service.updateProfile(alice.getId(), "Alice Smith", "newalice@example.com");
        System.out.println("Updated: " + updated);

        System.out.println("\nFor @Nested test structure, see the JUnit test code in comments.");
    }
}
