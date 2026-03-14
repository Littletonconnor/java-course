# Lesson 12: Real-World Architecture

## Overview

This lesson covers the patterns and techniques that turn a collection of classes into a well-structured, maintainable application. These are the patterns you'll encounter in production Java codebases at companies like Wealthfront. None of them are part of the Java language itself -- they're conventions and design patterns that the industry has settled on because they work.

---

## Layered Architecture

Most Java web applications follow a layered architecture:

```
  [Controllers]    -- Handle HTTP requests, parse input, return responses
       |
  [Services]       -- Business logic, validation, orchestration
       |
  [Repositories]   -- Data access, database queries
       |
  [Domain Objects] -- The core data model (User, Account, Transaction)
```

### Why Layers?

Each layer has a single responsibility and depends only on the layer below it:

- **Controllers** know about HTTP (request parameters, response codes, JSON) but NOT about databases
- **Services** know about business rules but NOT about HTTP or SQL
- **Repositories** know about databases but NOT about business rules or HTTP

This separation means you can:
- Change your database without touching business logic
- Change your web framework without touching repositories
- Test business logic without starting a web server or database

### Example Flow

A request to create a user flows through the layers:

```
1. Controller receives POST /api/users with JSON body
2. Controller parses JSON into a DTO (Data Transfer Object)
3. Controller calls UserService.register(registrationDto)
4. Service validates the input (name not blank, email format, etc.)
5. Service checks for duplicate email via UserRepository.findByEmail()
6. Service creates a User domain object
7. Service calls UserRepository.save(user)
8. Service publishes a UserRegistered event
9. Service returns the created User (or a Result type)
10. Controller converts the User to a response DTO and returns HTTP 201
```

---

## Service Layer

The service layer is where **business logic** lives. Services orchestrate operations, enforce business rules, and manage transaction boundaries.

```java
public class UserService {
    private final UserRepository userRepository;
    private final EmailService emailService;
    private final EventBus eventBus;

    public UserService(UserRepository userRepository, EmailService emailService, EventBus eventBus) {
        this.userRepository = userRepository;
        this.emailService = emailService;
        this.eventBus = eventBus;
    }

    public User register(String name, String email) {
        // Validate
        if (name == null || name.isBlank()) {
            throw new ValidationException("Name is required");
        }
        if (!isValidEmail(email)) {
            throw new ValidationException("Invalid email format");
        }

        // Check for duplicates
        if (userRepository.findByEmail(email).isPresent()) {
            throw new DuplicateEmailException(email);
        }

        // Create and save
        User user = new User(generateId(), name, email);
        userRepository.save(user);

        // Side effects
        emailService.sendWelcomeEmail(user);
        eventBus.publish(new UserRegisteredEvent(user));

        return user;
    }
}
```

### Key Principles:
- **Constructor injection**: Dependencies are passed in through the constructor, making them explicit and testable
- **No direct database access**: Services use repositories, never JDBC directly
- **Business logic is centralized**: Validation, rules, and orchestration happen here
- **Transaction boundaries**: The service method is typically the transaction boundary

---

## DTOs vs Domain Objects

### Domain Objects
Your core business entities. They represent the real-world concepts your application deals with:

```java
public class User {
    private final UserId id;
    private final String name;
    private final Email email;
    private final Instant createdAt;
    private boolean active;
    // Domain behavior, validation, business rules
}
```

### DTOs (Data Transfer Objects)
Simple data carriers used to transfer data between layers, especially across API boundaries:

```java
// What the client sends
public record CreateUserRequest(String name, String email) {}

// What the API returns
public record UserResponse(long id, String name, String email, String createdAt) {
    public static UserResponse from(User user) {
        return new UserResponse(
            user.getId().value(),
            user.getName(),
            user.getEmail().value(),
            user.getCreatedAt().toString()
        );
    }
}
```

### Why Separate Them?

1. **API stability**: Your API response format shouldn't change when you refactor internal domain objects
2. **Security**: Domain objects may have fields (password hash, internal flags) that shouldn't be exposed
3. **Flexibility**: Different API endpoints may need different views of the same domain object
4. **Validation**: DTOs can have their own validation rules separate from domain rules

---

## Configuration Management

Hard-coding values like database URLs, feature flags, and timeout values is a recipe for disaster. Configuration should be externalized.

```java
public class AppConfig {
    private final Properties properties;

    public AppConfig(String filePath) {
        this.properties = new Properties();
        try (var input = new FileInputStream(filePath)) {
            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config: " + filePath, e);
        }
    }

    public String getString(String key) {
        String value = properties.getProperty(key);
        if (value == null) throw new ConfigException("Missing config key: " + key);
        return value;
    }

    public int getInt(String key) {
        return Integer.parseInt(getString(key));
    }

    public boolean getBoolean(String key) {
        return Boolean.parseBoolean(getString(key));
    }

    public String getString(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }
}
```

### Environment-Specific Configuration

Different environments (dev, staging, production) need different settings:

```properties
# application-dev.properties
db.url=jdbc:h2:mem:devdb
db.pool.size=5
feature.newDashboard=true

# application-prod.properties
db.url=jdbc:postgresql://prod-db:5432/myapp
db.pool.size=20
feature.newDashboard=false
```

---

## Result Types

Exceptions are the standard Java way to signal errors, but they have problems:
- They're invisible in method signatures (unchecked exceptions)
- They break the normal control flow
- They're expensive to create (capturing stack traces)
- They're easy to forget to catch

**Result types** make success/failure explicit in the return type:

```java
public sealed interface Result<T> {
    record Success<T>(T value) implements Result<T> {}
    record Failure<T>(String error) implements Result<T> {}

    static <T> Result<T> success(T value) { return new Success<>(value); }
    static <T> Result<T> failure(String error) { return new Failure<>(error); }

    default boolean isSuccess() { return this instanceof Success; }
    default boolean isFailure() { return this instanceof Failure; }
}
```

Usage:
```java
public Result<User> register(String name, String email) {
    if (name == null || name.isBlank()) {
        return Result.failure("Name is required");
    }
    if (userRepository.findByEmail(email).isPresent()) {
        return Result.failure("Email already registered");
    }
    User user = new User(generateId(), name, email);
    userRepository.save(user);
    return Result.success(user);
}

// Caller MUST handle both cases -- the compiler enforces it
Result<User> result = service.register("Alice", "alice@example.com");
if (result.isSuccess()) {
    System.out.println("Created: " + ((Result.Success<User>) result).value());
} else {
    System.out.println("Failed: " + ((Result.Failure<User>) result).error());
}
```

The key advantage: the method signature tells you it can fail, and the caller is forced to deal with it.

---

## Monitoring and Observability

Production applications need to be observable. You can't fix what you can't see.

### Logging

```java
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UserService {
    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    public User register(String name, String email) {
        log.info("Registering user: name={}, email={}", name, email);
        // ... logic ...
        log.info("User registered successfully: id={}", user.getId());
        return user;
    }
}
```

Log levels: ERROR > WARN > INFO > DEBUG > TRACE

### Metrics

Track counts, rates, and durations:
- `user.registration.count` -- How many users registered?
- `user.registration.duration_ms` -- How long does registration take?
- `user.registration.errors` -- How many registrations failed?

### Health Checks

Endpoints that report whether the application is healthy:
```
GET /health
{
  "status": "UP",
  "database": "UP",
  "diskSpace": "UP"
}
```

---

## Circuit Breakers

When your application calls external services (APIs, databases, third-party services), those services can fail. A **circuit breaker** prevents your application from repeatedly calling a failing service, which would waste resources and slow everything down.

### States

```
CLOSED (normal) --> OPEN (failing) --> HALF_OPEN (testing)
     ^                                      |
     |______________________________________|
                  (if test succeeds)
```

- **CLOSED**: Requests pass through normally. If failures exceed a threshold, transition to OPEN.
- **OPEN**: All requests immediately fail without calling the service. After a timeout, transition to HALF_OPEN.
- **HALF_OPEN**: One test request is allowed through. If it succeeds, transition to CLOSED. If it fails, transition back to OPEN.

```java
public class CircuitBreaker {
    private enum State { CLOSED, OPEN, HALF_OPEN }
    private State state = State.CLOSED;
    private int failureCount = 0;
    private final int failureThreshold;
    private long lastFailureTime;
    private final long resetTimeoutMs;

    public <T> T execute(Supplier<T> action, Supplier<T> fallback) {
        if (state == State.OPEN) {
            if (System.currentTimeMillis() - lastFailureTime > resetTimeoutMs) {
                state = State.HALF_OPEN;
            } else {
                return fallback.get();  // Fast fail
            }
        }
        try {
            T result = action.get();
            onSuccess();
            return result;
        } catch (Exception e) {
            onFailure();
            return fallback.get();
        }
    }
}
```

---

## Thread-Safe Singletons and Stateful Services

In multi-threaded applications (every web server), shared mutable state is dangerous. Common patterns:

### Lazy Singleton (Thread-Safe)

```java
public class ConfigService {
    private static volatile ConfigService instance;

    private ConfigService() { /* load config */ }

    public static ConfigService getInstance() {
        if (instance == null) {
            synchronized (ConfigService.class) {
                if (instance == null) {
                    instance = new ConfigService();
                }
            }
        }
        return instance;
    }
}
```

### Stateless Services (Preferred)

The best way to handle concurrency is to avoid shared mutable state entirely. Make services stateless -- all state is passed in as parameters or stored in the database.

```java
// Stateless: safe to share across threads
public class PricingService {
    private final ProductRepository productRepository;  // Immutable reference

    public BigDecimal calculateTotal(List<Long> productIds) {
        // All state is local to this method call
        return productIds.stream()
            .map(productRepository::findById)
            .filter(Optional::isPresent)
            .map(Optional::get)
            .map(Product::getPrice)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
```

---

## Event-Driven Patterns

Instead of one service directly calling another, services communicate through events. This reduces coupling.

### The Event Bus Pattern

```java
// Define events
public record UserRegisteredEvent(User user, Instant timestamp) {}
public record OrderPlacedEvent(Order order, Instant timestamp) {}

// Event bus: publish and subscribe
public class EventBus {
    private final Map<Class<?>, List<Consumer<?>>> listeners = new ConcurrentHashMap<>();

    public <T> void subscribe(Class<T> eventType, Consumer<T> listener) {
        listeners.computeIfAbsent(eventType, k -> new CopyOnWriteArrayList<>()).add(listener);
    }

    public <T> void publish(T event) {
        List<Consumer<?>> eventListeners = listeners.get(event.getClass());
        if (eventListeners != null) {
            for (Consumer<?> listener : eventListeners) {
                ((Consumer<T>) listener).accept(event);
            }
        }
    }
}
```

### Usage

```java
// Wire up listeners
eventBus.subscribe(UserRegisteredEvent.class, event -> {
    emailService.sendWelcomeEmail(event.user());
});

eventBus.subscribe(UserRegisteredEvent.class, event -> {
    analyticsService.trackRegistration(event.user());
});

// In the service, just publish the event
eventBus.publish(new UserRegisteredEvent(user, Instant.now()));
```

### Benefits
- **Loose coupling**: The registration service doesn't know about email or analytics
- **Extensibility**: Add new reactions to events without modifying existing code
- **Testability**: Test event publishing separately from event handling

---

## Putting It All Together

A real application combines all these patterns:

```
Controller (HTTP)
  -> parses request into DTO
  -> calls Service

Service (Business Logic)
  -> validates input
  -> calls Repository for data access
  -> uses Result type for error handling
  -> publishes Events for side effects
  -> reads Configuration for settings
  -> uses CircuitBreaker for external calls

Repository (Data Access)
  -> JDBC/JPA queries
  -> maps database rows to domain objects

EventBus (Side Effects)
  -> email notifications
  -> analytics tracking
  -> audit logging

Configuration (Settings)
  -> environment-specific values
  -> feature flags
  -> timeout settings
```

---

## Exercises

| Exercise | Topic | File(s) |
|----------|-------|---------|
| 1 | Service layer | `Exercise01.java` |
| 2 | Result type | `Exercise02.java` |
| 3 | Configuration | `Exercise03.java` |
| 4 | Circuit breaker | `Exercise04.java` |
| 5 | Event system | `Exercise05.java` |
| 6 | Full stack | `Exercise06.java` (combines everything) |

These exercises build on each other conceptually. Exercise 6 brings together patterns from all previous exercises into a mini application.
