# Lesson 08: Dependency Injection

## The Problem: Tight Coupling

Consider this code:

```java
public class OrderService {
    private MySqlDatabase database = new MySqlDatabase();  // Hardcoded dependency
    private SmtpEmailService emailer = new SmtpEmailService();  // Hardcoded dependency

    public void placeOrder(Order order) {
        database.save(order);
        emailer.sendConfirmation(order.getEmail(), "Order placed!");
    }
}
```

This looks simple, but it has serious problems:

1. **Untestable**: To test `OrderService`, you must have a real MySQL database running and a real SMTP server available. Unit tests become integration tests.
2. **Inflexible**: Want to switch from MySQL to PostgreSQL? You must modify `OrderService`. Want to use SendGrid instead of SMTP? Modify again.
3. **Hidden dependencies**: Looking at the constructor, you have no idea what this class needs. Dependencies are buried inside.
4. **Violation of the Open/Closed Principle**: Every new requirement (different database, different emailer) requires changing existing code.

This is **tight coupling** -- when a class directly creates and controls its own dependencies.

---

## Inversion of Control (IoC)

**Inversion of Control** is a design principle where the flow of control is inverted compared to traditional programming:

- **Traditional**: Your code calls library code. Your class creates its own dependencies.
- **IoC**: A framework or external mechanism calls your code. Dependencies are provided to your class from the outside.

Think of it like the difference between cooking at home (you control everything) vs. eating at a restaurant (you specify what you want, but the kitchen handles the details).

IoC is a broad principle. Dependency Injection is one specific way to achieve it.

---

## Dependency Injection Explained

**Dependency Injection (DI)** means that instead of a class creating its own dependencies, those dependencies are "injected" from the outside -- typically through the constructor, a setter method, or a field.

### Constructor Injection (Preferred)

Dependencies are provided through the constructor. This is the most common and recommended approach.

```java
public class OrderService {
    private final Database database;
    private final EmailService emailer;

    // Dependencies injected via constructor
    public OrderService(Database database, EmailService emailer) {
        this.database = database;
        this.emailer = emailer;
    }

    public void placeOrder(Order order) {
        database.save(order);
        emailer.sendConfirmation(order.getEmail(), "Order placed!");
    }
}
```

**Advantages:**
- Dependencies are explicit -- you can see exactly what the class needs
- Fields can be `final` -- the object is fully initialized after construction
- Impossible to create an object in an invalid state (missing dependencies)
- Easy to test -- just pass mock/fake implementations

### Setter Injection

Dependencies are provided through setter methods after construction.

```java
public class OrderService {
    private Database database;
    private EmailService emailer;

    public void setDatabase(Database database) { this.database = database; }
    public void setEmailService(EmailService emailer) { this.emailer = emailer; }
}
```

**When to use**: Only when dependencies are truly optional or need to be changed after construction. Otherwise, prefer constructor injection.

### Field Injection (Framework Only)

Dependencies are injected directly into fields by a framework using reflection.

```java
public class OrderService {
    @Inject private Database database;
    @Inject private EmailService emailer;
}
```

**Downsides**: Fields cannot be `final`, dependencies are hidden, harder to test without the framework. Avoid in new code when possible.

---

## Manual DI: Doing It by Hand

Before reaching for a framework, understand manual DI. It's simply passing dependencies through constructors:

```java
// Define interfaces
public interface UserRepository {
    User findById(long id);
    void save(User user);
}

public interface EmailService {
    void send(String to, String subject, String body);
}

// Implement them
public class PostgresUserRepository implements UserRepository {
    private final DataSource dataSource;
    public PostgresUserRepository(DataSource dataSource) { this.dataSource = dataSource; }
    // ... implementation
}

public class SmtpEmailService implements EmailService {
    // ... implementation
}

// Wire everything together in main() or a "composition root"
public class Application {
    public static void main(String[] args) {
        DataSource dataSource = createDataSource();
        UserRepository userRepo = new PostgresUserRepository(dataSource);
        EmailService emailService = new SmtpEmailService();
        UserService userService = new UserService(userRepo, emailService);

        userService.registerUser("alice@example.com", "Alice");
    }
}
```

This is perfectly fine for small applications. The "composition root" (usually `main()`) is the one place where you wire everything together.

**When manual DI becomes painful:**
- Dozens of classes with complex dependency graphs
- Need for scoping (singleton, request-scoped, session-scoped)
- Configuration-driven binding (swap implementations based on environment)

That's when DI frameworks earn their keep.

---

## DI Frameworks: Why They Exist

DI frameworks automate the wiring. Instead of you writing `new X(new Y(new Z()))`, the framework:

1. Reads your configuration (annotations, modules, XML)
2. Builds a dependency graph
3. Creates objects in the right order
4. Injects dependencies automatically
5. Manages lifecycles (singleton, prototype, etc.)

Popular Java DI frameworks:
- **Google Guice**: Lightweight, code-based configuration, great for learning
- **Spring Framework**: Full-featured, annotation-driven, industry standard
- **Dagger**: Compile-time DI, popular in Android development
- **CDI (Jakarta EE)**: Standard for Java EE / Jakarta EE applications

---

## Google Guice Basics

Guice is Google's lightweight DI framework. It uses Java code (not XML) for configuration, making it easy to understand and refactor.

### Modules and Bindings

A Guice `Module` is where you declare your bindings -- which implementation to use for each interface:

```java
public class AppModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(UserRepository.class).to(PostgresUserRepository.class);
        bind(EmailService.class).to(SmtpEmailService.class);
    }
}
```

This says: "Whenever someone asks for a `UserRepository`, give them a `PostgresUserRepository`."

### @Inject Annotation

Mark constructors with `@Inject` so Guice knows how to create them:

```java
public class UserService {
    private final UserRepository repository;
    private final EmailService emailService;

    @Inject
    public UserService(UserRepository repository, EmailService emailService) {
        this.repository = repository;
        this.emailService = emailService;
    }
}
```

### Creating the Injector

```java
public class Application {
    public static void main(String[] args) {
        Injector injector = Guice.createInjector(new AppModule());
        UserService userService = injector.getInstance(UserService.class);
        userService.registerUser("alice@example.com", "Alice");
    }
}
```

### @Provides Methods

For complex object construction that can't be expressed with simple `bind().to()`:

```java
public class AppModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(UserRepository.class).to(PostgresUserRepository.class);
    }

    @Provides
    HttpClient provideHttpClient() {
        return HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .followRedirects(HttpClient.Redirect.NORMAL)
            .build();
    }
}
```

### @Singleton and Scoping

By default, Guice creates a new instance every time. Use `@Singleton` to share one instance:

```java
// In the module
bind(DatabasePool.class).to(HikariPool.class).in(Singleton.class);

// Or on the class itself
@Singleton
public class HikariPool implements DatabasePool { ... }

// Or on a @Provides method
@Provides @Singleton
HttpClient provideHttpClient() { ... }
```

### @Named for Distinguishing Same-Type Bindings

When you need multiple bindings of the same type:

```java
public class DatabaseModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(DataSource.class)
            .annotatedWith(Names.named("read"))
            .toInstance(createReadDataSource());
        bind(DataSource.class)
            .annotatedWith(Names.named("write"))
            .toInstance(createWriteDataSource());
    }
}

public class UserRepository {
    @Inject
    public UserRepository(
        @Named("read") DataSource readDs,
        @Named("write") DataSource writeDs
    ) {
        // readDs points to read replica, writeDs to primary
    }
}
```

### @ImplementedBy for Simple Cases

For simple one-to-one bindings, you can annotate the interface directly:

```java
@ImplementedBy(SmtpEmailService.class)
public interface EmailService {
    void send(String to, String subject, String body);
}
```

This is a "default binding" -- a module can override it if needed.

---

## How DI Enables Testing

DI's biggest practical benefit is testability. When dependencies are injected, you can swap real implementations for test doubles:

```java
// Production code
public class OrderService {
    private final PaymentGateway gateway;
    private final EmailService emailer;

    @Inject
    public OrderService(PaymentGateway gateway, EmailService emailer) {
        this.gateway = gateway;
        this.emailer = emailer;
    }

    public boolean processOrder(Order order) {
        boolean charged = gateway.charge(order.getTotal());
        if (charged) {
            emailer.sendConfirmation(order.getEmail(), "Payment received!");
        }
        return charged;
    }
}

// Test code - no framework needed, just constructor injection
@Test
void testProcessOrder_sendsEmailOnSuccess() {
    FakePaymentGateway fakeGateway = new FakePaymentGateway(true); // always succeeds
    FakeEmailService fakeEmailer = new FakeEmailService();

    OrderService service = new OrderService(fakeGateway, fakeEmailer);
    boolean result = service.processOrder(testOrder);

    assertTrue(result);
    assertEquals(1, fakeEmailer.getSentEmails().size());
}
```

No real payment processing. No real emails sent. Fast, reliable, isolated tests.

---

## Service Locator Anti-Pattern vs. DI

A **Service Locator** is a registry that classes query to find their dependencies:

```java
// Service Locator - ANTI-PATTERN in most cases
public class OrderService {
    public void placeOrder(Order order) {
        Database db = ServiceLocator.get(Database.class);      // Hidden dependency
        EmailService email = ServiceLocator.get(EmailService.class); // Hidden dependency
        // ...
    }
}
```

**Why it's problematic:**
- Dependencies are hidden -- you can't tell what a class needs by looking at its constructor
- Harder to test -- must configure the global locator before each test
- Runtime failures instead of compile-time errors -- missing bindings fail when code runs, not when it compiles
- Global mutable state -- locator is essentially a global variable

**DI is preferred** because dependencies are explicit, visible in the constructor, and enforced at compile time.

---

## When DI Is Overkill

DI frameworks add complexity. They're not always warranted:

- **Simple scripts or utilities**: A 200-line program doesn't need Guice
- **Very few dependencies**: If your app has 3 classes, manual wiring in `main()` is fine
- **Performance-critical paths**: DI frameworks use reflection, which has overhead (though usually negligible)
- **Prototypes and experiments**: Don't over-engineer throwaway code

**Rule of thumb**: Start with manual DI (constructor injection with interfaces). Add a framework when the wiring becomes painful to manage by hand.

---

## Exercises

| # | Topic | Description |
|---|---|---|
| 1 | Tight coupling | Show tightly coupled code, then refactor to use interfaces and constructor injection |
| 2 | Manual DI | Wire up UserService -> UserRepository -> Database by hand |
| 3 | Guice basics | Configure the same application using Guice modules and @Inject |
| 4 | @Provides and @Singleton | Provide a configured HttpClient as a singleton |
| 5 | Named bindings | Inject different database connections using @Named |
| 6 | Testing with DI | Swap a real EmailService for a FakeEmailService in tests |

---

## Further Reading

- *Dependency Injection: Principles, Practices, and Patterns* -- Seemann & van Deursen
- [Google Guice Wiki](https://github.com/google/guice/wiki)
- *Clean Architecture* -- Robert C. Martin (Chapter on dependency rules)
- *Effective Java* -- Joshua Bloch (Item 5: Prefer dependency injection)
