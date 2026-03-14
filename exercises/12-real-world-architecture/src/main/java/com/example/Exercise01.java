package com.example;

import java.util.*;

/**
 * Exercise 1: Service Layer
 *
 * Build a UserService with registration logic that validates input,
 * checks for duplicates, saves the user, and sends a welcome email.
 *
 * This exercise demonstrates the service layer pattern: business logic lives
 * in the service, data access is delegated to a repository, and side effects
 * (like sending email) are delegated to other services.
 *
 * TODO:
 * 1. Implement the UserRepository interface (in-memory, using a Map)
 * 2. Implement the EmailService interface (just print to console)
 * 3. Implement UserService.register() with:
 *    - Validate name is not null/blank
 *    - Validate email contains "@"
 *    - Check for duplicate email via repository
 *    - Save the user via repository
 *    - Send welcome email via email service
 *    - Return the created user
 * 4. Throw appropriate exceptions for validation failures and duplicates
 */
public class Exercise01 {

    // Domain object
    record User(long id, String name, String email) {}

    // Repository interface -- abstracts data access
    interface UserRepository {
        Optional<User> findById(long id);
        Optional<User> findByEmail(String email);
        List<User> findAll();
        void save(User user);
    }

    // Email service interface -- abstracts email sending
    interface EmailService {
        void sendWelcomeEmail(String to, String name);
    }

    // Custom exceptions
    static class ValidationException extends RuntimeException {
        ValidationException(String message) { super(message); }
    }

    static class DuplicateEmailException extends RuntimeException {
        DuplicateEmailException(String email) { super("Email already registered: " + email); }
    }

    // TODO: Implement InMemoryUserRepository
    static class InMemoryUserRepository implements UserRepository {
        // Hint: use a Map<Long, User> for storage and another Map<String, User> for email lookup

        @Override
        public Optional<User> findById(long id) {
            return Optional.empty();
        }

        @Override
        public Optional<User> findByEmail(String email) {
            return Optional.empty();
        }

        @Override
        public List<User> findAll() {
            return List.of();
        }

        @Override
        public void save(User user) {
            // TODO
        }
    }

    // TODO: Implement ConsoleEmailService
    static class ConsoleEmailService implements EmailService {
        @Override
        public void sendWelcomeEmail(String to, String name) {
            // TODO: Print a welcome message to the console
        }
    }

    // TODO: Implement UserService
    static class UserService {
        private final UserRepository userRepository;
        private final EmailService emailService;
        private long nextId = 1;

        UserService(UserRepository userRepository, EmailService emailService) {
            this.userRepository = userRepository;
            this.emailService = emailService;
        }

        /**
         * Register a new user.
         *
         * Validation rules:
         * - Name must not be null or blank
         * - Email must not be null or blank
         * - Email must contain "@"
         * - Email must not already be registered
         *
         * On success: save user, send welcome email, return the user
         */
        public User register(String name, String email) {
            // TODO: Implement registration logic
            throw new UnsupportedOperationException("Implement me!");
        }
    }

    public static void main(String[] args) {
        UserRepository repo = new InMemoryUserRepository();
        EmailService emailService = new ConsoleEmailService();
        UserService service = new UserService(repo, emailService);

        // Test successful registration
        try {
            User alice = service.register("Alice", "alice@example.com");
            System.out.println("Registered: " + alice);
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        // Test duplicate email
        try {
            service.register("Alice2", "alice@example.com");
            System.out.println("ERROR: Should have thrown DuplicateEmailException");
        } catch (DuplicateEmailException e) {
            System.out.println("Correctly caught: " + e.getMessage());
        }

        // Test blank name
        try {
            service.register("", "test@example.com");
            System.out.println("ERROR: Should have thrown ValidationException");
        } catch (ValidationException e) {
            System.out.println("Correctly caught: " + e.getMessage());
        }

        // Test invalid email
        try {
            service.register("Bob", "not-an-email");
            System.out.println("ERROR: Should have thrown ValidationException");
        } catch (ValidationException e) {
            System.out.println("Correctly caught: " + e.getMessage());
        }

        // Print all registered users
        System.out.println("\nAll users: " + repo.findAll());
    }
}
