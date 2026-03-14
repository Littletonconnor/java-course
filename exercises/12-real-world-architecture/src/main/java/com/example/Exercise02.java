package com.example;

import java.util.*;
import java.util.function.Function;

/**
 * Exercise 2: Result Type
 *
 * Create a Result<T> type that represents either success (with a value) or
 * failure (with an error message). Then refactor a service to use it instead
 * of throwing exceptions.
 *
 * TODO:
 * 1. Implement the Result<T> sealed interface with Success and Failure records
 * 2. Add map(), flatMap(), and orElse() methods
 * 3. Refactor UserService.register() to return Result<User> instead of throwing exceptions
 * 4. Chain Result operations together
 */
public class Exercise02 {

    // TODO: Implement Result<T> as a sealed interface
    // It should have:
    //   - Success<T> record with a value field
    //   - Failure<T> record with an error String field
    //   - Static factory methods: Result.success(value), Result.failure(error)
    //   - isSuccess() and isFailure() methods
    //   - map(Function<T, R>) -- transform the value if success, pass through if failure
    //   - flatMap(Function<T, Result<R>>) -- chain operations that return Results
    //   - orElse(T defaultValue) -- get the value or a default if failure

    // Placeholder -- replace with your implementation
    sealed interface Result<T> {
        record Success<T>(T value) implements Result<T> {}
        record Failure<T>(String error) implements Result<T> {}

        static <T> Result<T> success(T value) {
            return new Success<>(value);
        }

        static <T> Result<T> failure(String error) {
            return new Failure<>(error);
        }

        default boolean isSuccess() {
            return this instanceof Success;
        }

        default boolean isFailure() {
            return this instanceof Failure;
        }

        // TODO: Implement map -- applies the function to the value if Success,
        // returns Failure unchanged
        // <R> Result<R> map(Function<T, R> mapper);

        // TODO: Implement flatMap -- like map, but the function returns a Result
        // <R> Result<R> flatMap(Function<T, Result<R>> mapper);

        // TODO: Implement orElse -- returns the value if Success, defaultValue if Failure
        // T orElse(T defaultValue);
    }

    record User(long id, String name, String email) {}

    interface UserRepository {
        Optional<User> findByEmail(String email);
        void save(User user);
    }

    // TODO: Refactor this service to return Result<User> instead of throwing exceptions
    static class UserService {
        private final UserRepository repo;
        private long nextId = 1;

        UserService(UserRepository repo) {
            this.repo = repo;
        }

        /**
         * TODO: Change the return type to Result<User>.
         * Instead of throwing exceptions, return Result.failure("error message").
         * On success, return Result.success(user).
         */
        public User register(String name, String email) {
            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("Name is required");
            }
            if (email == null || !email.contains("@")) {
                throw new IllegalArgumentException("Valid email is required");
            }
            if (repo.findByEmail(email).isPresent()) {
                throw new IllegalArgumentException("Email already registered");
            }
            User user = new User(nextId++, name, email);
            repo.save(user);
            return user;
        }
    }

    public static void main(String[] args) {
        // Simple in-memory repository
        Map<String, User> store = new HashMap<>();
        UserRepository repo = new UserRepository() {
            public Optional<User> findByEmail(String email) { return Optional.ofNullable(store.get(email)); }
            public void save(User user) { store.put(user.email(), user); }
        };

        UserService service = new UserService(repo);

        // TODO: After refactoring to Result<User>, the usage looks like:
        // Result<User> result = service.register("Alice", "alice@example.com");
        // if (result.isSuccess()) {
        //     System.out.println("Registered: " + ((Result.Success<User>) result).value());
        // } else {
        //     System.out.println("Failed: " + ((Result.Failure<User>) result).error());
        // }

        // For now, using exceptions:
        try {
            User user = service.register("Alice", "alice@example.com");
            System.out.println("Registered: " + user);
        } catch (Exception e) {
            System.out.println("Failed: " + e.getMessage());
        }

        // TODO: Demonstrate map and flatMap chaining
        // Result<String> greeting = service.register("Bob", "bob@example.com")
        //     .map(user -> "Welcome, " + user.name() + "!");
        // System.out.println(greeting);

        System.out.println("\nExercise 2 - implement Result type and refactor the service!");
    }
}
