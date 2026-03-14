package com.example;

import java.util.*;

public class Exercise01 {

    record User(long id, String name, String email) {}

    interface UserRepository {
        Optional<User> findById(long id);
        Optional<User> findByEmail(String email);
        List<User> findAll();
        void save(User user);
    }

    interface EmailService {
        void sendWelcomeEmail(String to, String name);
    }

    static class ValidationException extends RuntimeException {
        ValidationException(String message) { super(message); }
    }

    static class DuplicateEmailException extends RuntimeException {
        DuplicateEmailException(String email) { super("Email already registered: " + email); }
    }

    static class InMemoryUserRepository implements UserRepository {
        private final Map<Long, User> byId = new HashMap<>();
        private final Map<String, User> byEmail = new HashMap<>();

        @Override
        public Optional<User> findById(long id) {
            return Optional.ofNullable(byId.get(id));
        }

        @Override
        public Optional<User> findByEmail(String email) {
            return Optional.ofNullable(byEmail.get(email.toLowerCase()));
        }

        @Override
        public List<User> findAll() {
            return new ArrayList<>(byId.values());
        }

        @Override
        public void save(User user) {
            byId.put(user.id(), user);
            byEmail.put(user.email().toLowerCase(), user);
        }
    }

    static class ConsoleEmailService implements EmailService {
        @Override
        public void sendWelcomeEmail(String to, String name) {
            System.out.println("[EMAIL] Welcome email sent to " + name + " at " + to);
        }
    }

    static class UserService {
        private final UserRepository userRepository;
        private final EmailService emailService;
        private long nextId = 1;

        UserService(UserRepository userRepository, EmailService emailService) {
            this.userRepository = userRepository;
            this.emailService = emailService;
        }

        public User register(String name, String email) {
            // Validate name
            if (name == null || name.isBlank()) {
                throw new ValidationException("Name is required");
            }

            // Validate email
            if (email == null || email.isBlank()) {
                throw new ValidationException("Email is required");
            }
            if (!email.contains("@")) {
                throw new ValidationException("Invalid email format: " + email);
            }

            // Check for duplicates
            if (userRepository.findByEmail(email).isPresent()) {
                throw new DuplicateEmailException(email);
            }

            // Create and save
            User user = new User(nextId++, name, email);
            userRepository.save(user);

            // Send welcome email
            emailService.sendWelcomeEmail(email, name);

            return user;
        }
    }

    public static void main(String[] args) {
        UserRepository repo = new InMemoryUserRepository();
        EmailService emailService = new ConsoleEmailService();
        UserService service = new UserService(repo, emailService);

        try {
            User alice = service.register("Alice", "alice@example.com");
            System.out.println("Registered: " + alice);
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        try {
            service.register("Alice2", "alice@example.com");
            System.out.println("ERROR: Should have thrown DuplicateEmailException");
        } catch (DuplicateEmailException e) {
            System.out.println("Correctly caught: " + e.getMessage());
        }

        try {
            service.register("", "test@example.com");
            System.out.println("ERROR: Should have thrown ValidationException");
        } catch (ValidationException e) {
            System.out.println("Correctly caught: " + e.getMessage());
        }

        try {
            service.register("Bob", "not-an-email");
            System.out.println("ERROR: Should have thrown ValidationException");
        } catch (ValidationException e) {
            System.out.println("Correctly caught: " + e.getMessage());
        }

        System.out.println("\nAll users: " + repo.findAll());
    }
}
