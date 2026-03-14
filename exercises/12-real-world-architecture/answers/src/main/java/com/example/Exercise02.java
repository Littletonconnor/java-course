package com.example;

import java.util.*;
import java.util.function.Function;

public class Exercise02 {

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

        @SuppressWarnings("unchecked")
        default <R> Result<R> map(Function<T, R> mapper) {
            if (this instanceof Success<T> s) {
                return Result.success(mapper.apply(s.value()));
            }
            return (Result<R>) this; // Failure carries through
        }

        @SuppressWarnings("unchecked")
        default <R> Result<R> flatMap(Function<T, Result<R>> mapper) {
            if (this instanceof Success<T> s) {
                return mapper.apply(s.value());
            }
            return (Result<R>) this;
        }

        default T orElse(T defaultValue) {
            if (this instanceof Success<T> s) {
                return s.value();
            }
            return defaultValue;
        }
    }

    record User(long id, String name, String email) {}

    interface UserRepository {
        Optional<User> findByEmail(String email);
        void save(User user);
    }

    static class UserService {
        private final UserRepository repo;
        private long nextId = 1;

        UserService(UserRepository repo) {
            this.repo = repo;
        }

        // Returns Result instead of throwing exceptions
        public Result<User> register(String name, String email) {
            if (name == null || name.isBlank()) {
                return Result.failure("Name is required");
            }
            if (email == null || !email.contains("@")) {
                return Result.failure("Valid email is required");
            }
            if (repo.findByEmail(email).isPresent()) {
                return Result.failure("Email already registered: " + email);
            }
            User user = new User(nextId++, name, email);
            repo.save(user);
            return Result.success(user);
        }
    }

    public static void main(String[] args) {
        Map<String, User> store = new HashMap<>();
        UserRepository repo = new UserRepository() {
            public Optional<User> findByEmail(String email) { return Optional.ofNullable(store.get(email)); }
            public void save(User user) { store.put(user.email(), user); }
        };

        UserService service = new UserService(repo);

        // Successful registration
        Result<User> result1 = service.register("Alice", "alice@example.com");
        System.out.println("Result 1: " + result1);

        // Duplicate email
        Result<User> result2 = service.register("Alice2", "alice@example.com");
        System.out.println("Result 2: " + result2);

        // Invalid input
        Result<User> result3 = service.register("", "test@example.com");
        System.out.println("Result 3: " + result3);

        // Demonstrate map
        Result<String> greeting = service.register("Bob", "bob@example.com")
                .map(user -> "Welcome, " + user.name() + "!");
        System.out.println("Greeting: " + greeting);

        // Demonstrate flatMap (chaining operations that can fail)
        Result<String> chained = service.register("Charlie", "charlie@example.com")
                .flatMap(user -> {
                    if (user.name().length() < 3) {
                        return Result.failure("Name too short for premium");
                    }
                    return Result.success("Premium account created for " + user.name());
                });
        System.out.println("Chained: " + chained);

        // Demonstrate orElse
        User defaultUser = new User(0, "Unknown", "unknown@example.com");
        User resolved = service.register("", "bad").orElse(defaultUser);
        System.out.println("OrElse: " + resolved);

        // Map on failure passes through
        Result<String> failedMap = service.register("", "bad")
                .map(user -> "This won't execute");
        System.out.println("Failed map: " + failedMap);
    }
}
