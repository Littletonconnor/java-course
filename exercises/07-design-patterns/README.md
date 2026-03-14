# Lesson 07: Design Patterns

## What Are Design Patterns?

Design patterns are reusable solutions to common problems that occur repeatedly in software design. They are not finished code you can copy-paste into your program. Instead, they are templates or blueprints for solving a particular category of problem, refined by decades of collective experience.

The concept was popularized by the "Gang of Four" (GoF) book *Design Patterns: Elements of Reusable Object-Oriented Software* (1994) by Gamma, Helm, Johnson, and Vlissides. They cataloged 23 patterns organized into three categories: creational, structural, and behavioral.

### Why Do Design Patterns Exist?

1. **Common vocabulary**: When you say "we need a Strategy here," every experienced developer knows what you mean.
2. **Proven solutions**: These patterns have been battle-tested across millions of projects over decades.
3. **Reduced complexity**: Patterns break complex design problems into well-understood building blocks.
4. **Maintainability**: Code that follows known patterns is easier for others to understand and modify.
5. **Flexibility**: Most patterns favor composition over inheritance, making systems easier to extend.

### When to Use Patterns vs. When They're Overkill

**Use a pattern when:**
- You recognize a recurring problem that a pattern is designed to solve
- The added structure provides clear benefits (flexibility, testability, readability)
- The codebase is large enough or will grow enough to justify the abstraction
- Multiple team members need to understand and maintain the code

**Skip the pattern when:**
- The problem is simple and a straightforward solution works fine
- You only have one implementation and no foreseeable need for more
- Adding the pattern would make the code harder to follow, not easier
- You're forcing a pattern where it doesn't naturally fit ("pattern fever")

> **Golden rule**: Don't use a pattern because it's clever. Use it because it solves a real problem you're facing right now or will clearly face soon.

---

## Creational Patterns

Creational patterns deal with object creation mechanisms, providing flexibility in what gets created, how it's created, and when.

### Builder Pattern

**Problem**: You have a class with many optional parameters. The constructor becomes unwieldy, or you end up with a "telescoping constructor" anti-pattern (multiple overloaded constructors with increasing parameter counts).

**Solution**: Separate the construction of a complex object from its representation. Build the object step-by-step through a fluent API.

```java
// Without Builder - hard to read, easy to mix up parameters
Pizza pizza = new Pizza("Large", "Thin", true, false, true, "Marinara", "Mozzarella");

// With Builder - clear and readable
Pizza pizza = new Pizza.Builder("Large")
    .crust("Thin")
    .sauce("Marinara")
    .cheese("Mozzarella")
    .addTopping("Mushrooms")
    .addTopping("Olives")
    .build();
```

**Key characteristics:**
- Uses a nested static `Builder` class
- Each setter method returns `this` for method chaining (fluent API)
- A `build()` method performs validation and returns the final object
- The constructed object is typically immutable

**Real-world examples:**
- `StringBuilder` in Java
- `Stream.Builder` in Java 8+
- Protocol buffer builders
- HTTP request builders in most HTTP libraries

**When to use it:**
- Constructor has more than 3-4 parameters
- Many parameters are optional
- You want to enforce immutability on the constructed object
- Object creation requires multiple steps or validation

### Factory Method Pattern

**Problem**: You need to create objects, but you don't know (or shouldn't hardcode) the exact class to instantiate. Or you want to centralize and encapsulate creation logic.

**Solution**: Define an interface or method for creating objects, letting subclasses or configuration decide which class to instantiate.

```java
// Factory method
public class NotificationFactory {
    public static Notification create(String type) {
        return switch (type) {
            case "email" -> new EmailNotification();
            case "sms"   -> new SmsNotification();
            case "push"  -> new PushNotification();
            default -> throw new IllegalArgumentException("Unknown type: " + type);
        };
    }
}

// Usage - caller doesn't need to know concrete classes
Notification notification = NotificationFactory.create("email");
notification.send("Hello!");
```

**Key characteristics:**
- Decouples object creation from usage
- Callers work with interfaces, not concrete classes
- Adding new types requires only adding a new class and updating the factory
- Can incorporate complex creation logic in one place

**Real-world examples:**
- `Calendar.getInstance()` in Java
- `NumberFormat.getInstance(Locale)` in Java
- JDBC `DriverManager.getConnection()`
- `DocumentBuilderFactory.newInstance()` in XML processing

### Singleton Pattern

**Problem**: You need exactly one instance of a class, accessible globally.

**Solution**: Make the constructor private and provide a static method to get the single instance.

```java
// Thread-safe Singleton using enum (recommended by Joshua Bloch)
public enum DatabaseConnection {
    INSTANCE;

    public void query(String sql) { /* ... */ }
}

// Thread-safe Singleton using static holder (lazy initialization)
public class DatabaseConnection {
    private DatabaseConnection() {}

    private static class Holder {
        static final DatabaseConnection INSTANCE = new DatabaseConnection();
    }

    public static DatabaseConnection getInstance() {
        return Holder.INSTANCE;
    }
}
```

**Thread-safe approaches:**
1. **Enum singleton** (simplest, recommended): `enum Singleton { INSTANCE; }`
2. **Static holder idiom**: Lazy, thread-safe via class loading guarantees
3. **Double-checked locking**: Uses `volatile` and synchronized -- more complex, rarely needed
4. **Eager initialization**: Simple `static final` field -- fine if instance is always needed

**Why Singleton is often overused:**
- It's essentially a global variable, which makes code hard to test
- It hides dependencies instead of making them explicit
- It violates the Single Responsibility Principle (manages its own lifecycle)
- Dependency Injection (Lesson 08) usually provides a better alternative
- Use it only for truly global resources: configuration, logging, connection pools

---

## Structural Patterns

Structural patterns deal with object composition -- how classes and objects are assembled to form larger structures.

### Decorator Pattern

**Problem**: You need to add responsibilities to objects dynamically, without modifying their class or creating an explosion of subclasses for every combination.

**Solution**: Wrap objects in decorator classes that implement the same interface, adding behavior before or after delegating to the wrapped object.

```java
// Base interface
public interface Coffee {
    String getDescription();
    double getCost();
}

// Concrete component
public class Espresso implements Coffee {
    public String getDescription() { return "Espresso"; }
    public double getCost() { return 1.99; }
}

// Decorator
public class MilkDecorator implements Coffee {
    private final Coffee coffee;

    public MilkDecorator(Coffee coffee) { this.coffee = coffee; }
    public String getDescription() { return coffee.getDescription() + ", Milk"; }
    public double getCost() { return coffee.getCost() + 0.50; }
}

// Usage - stack decorators dynamically
Coffee order = new MilkDecorator(new SugarDecorator(new Espresso()));
```

**Real-world example -- `java.io`:**
```java
// java.io is built entirely on the Decorator pattern
InputStream raw = new FileInputStream("data.txt");           // Base
InputStream buffered = new BufferedInputStream(raw);          // Decorator
InputStream data = new DataInputStream(buffered);             // Another decorator
```

`BufferedInputStream` doesn't change what `FileInputStream` does -- it wraps it and adds buffering behavior. You can stack these in any combination.

**When to use it:**
- You need to add features to objects without changing their class
- Subclassing would lead to a combinatorial explosion
- You want to add or remove behavior at runtime

### Adapter Pattern

**Problem**: You have a class with an interface that doesn't match what your code expects. Maybe it's a legacy class, a third-party library, or an external API.

**Solution**: Create a wrapper (adapter) that translates one interface into another.

```java
// Legacy interface (can't change)
public class FahrenheitSensor {
    public double getTemperatureF() { return 98.6; }
}

// Modern interface your system expects
public interface TemperatureSensor {
    double getTemperatureC();
}

// Adapter bridges the gap
public class FahrenheitAdapter implements TemperatureSensor {
    private final FahrenheitSensor sensor;

    public FahrenheitAdapter(FahrenheitSensor sensor) {
        this.sensor = sensor;
    }

    public double getTemperatureC() {
        return (sensor.getTemperatureF() - 32) * 5.0 / 9.0;
    }
}
```

**Real-world examples:**
- `Arrays.asList()` adapts an array to the `List` interface
- `InputStreamReader` adapts a byte stream to a character stream
- JDBC drivers adapt database-specific protocols to the JDBC interface

---

## Behavioral Patterns

Behavioral patterns deal with communication between objects -- how they interact and distribute responsibility.

### Strategy Pattern

**Problem**: You have an algorithm that varies depending on context, and you're using long `if/else` or `switch` chains to select behavior.

**Solution**: Define a family of algorithms as separate classes implementing a common interface. Swap them at runtime.

```java
public interface PaymentStrategy {
    void pay(double amount);
}

public class CreditCardPayment implements PaymentStrategy {
    public void pay(double amount) { /* charge card */ }
}

public class PayPalPayment implements PaymentStrategy {
    public void pay(double amount) { /* use PayPal API */ }
}

// Context class
public class Checkout {
    private PaymentStrategy strategy;

    public void setPaymentStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void processPayment(double amount) {
        strategy.pay(amount);
    }
}
```

**When to use it:**
- You have multiple ways to do the same thing
- You want to eliminate complex conditional logic
- Algorithms should be interchangeable at runtime
- You want to isolate algorithm-specific code for testing

**Real-world examples:**
- `Comparator<T>` in Java collections (sorting strategy)
- `LayoutManager` in Swing (layout strategy)
- Compression algorithms in I/O libraries

### Observer Pattern

**Problem**: When one object changes, other objects need to be notified, but you don't want to hardcode those dependencies.

**Solution**: Define a one-to-many dependency. When the "subject" changes state, all "observers" are notified automatically.

```java
public interface Observer {
    void update(double temperature, double humidity);
}

public class WeatherStation {
    private List<Observer> observers = new ArrayList<>();
    private double temperature;

    public void addObserver(Observer o) { observers.add(o); }
    public void removeObserver(Observer o) { observers.remove(o); }

    public void setMeasurements(double temp, double humidity) {
        this.temperature = temp;
        observers.forEach(o -> o.update(temp, humidity));
    }
}
```

**Real-world examples:**
- Event listeners in Swing/JavaFX (`ActionListener`, `ChangeListener`)
- `java.util.Observable` (deprecated but illustrative)
- Message queues and pub-sub systems
- `PropertyChangeListener` in JavaBeans

### Template Method Pattern

**Problem**: You have an algorithm with defined steps, but some steps vary between implementations. You want to enforce the overall structure while allowing customization.

**Solution**: Define the algorithm skeleton in a base class method, with abstract methods for the steps that vary.

```java
public abstract class DataProcessor {
    // Template method - defines the algorithm skeleton
    public final void process() {
        readData();
        validateData();
        transformData();
        outputData();
    }

    protected abstract void readData();
    protected abstract void validateData();
    protected abstract void transformData();
    protected abstract void outputData();
}

public class CsvProcessor extends DataProcessor {
    protected void readData() { /* read CSV file */ }
    protected void validateData() { /* validate CSV rows */ }
    protected void transformData() { /* map columns */ }
    protected void outputData() { /* write to database */ }
}
```

**Key characteristics:**
- The template method is usually `final` to prevent subclasses from changing the algorithm structure
- Uses the "Hollywood Principle": "Don't call us, we'll call you"
- Hooks: Optional methods with default implementations that subclasses may override

**Real-world examples:**
- `HttpServlet.service()` calling `doGet()`, `doPost()`, etc.
- `AbstractList` in Java Collections
- JUnit's test lifecycle (`setUp()`, test, `tearDown()`)

---

## Pattern Relationships: When Patterns Work Together

Patterns rarely exist in isolation. Here are common combinations:

| Combination | Use Case |
|---|---|
| **Builder + Strategy** | Build a configurable object, then plug in a strategy for behavior |
| **Factory + Strategy** | Factory selects and returns the right strategy based on context |
| **Observer + Strategy** | Observers use different strategies to react to the same event |
| **Decorator + Strategy** | Decorators wrap strategies to add cross-cutting behavior (logging, caching) |
| **Template Method + Strategy** | Template defines steps; strategies handle specific step implementations |
| **Builder + Template Method** | Builder constructs the template; subclasses fill in the steps |
| **Factory + Singleton** | Factory manages singleton instances of various types |

### Example: Builder + Strategy + Template Method

A report generator could combine all three:
1. **Builder** configures what the report contains (title, columns, filters)
2. **Strategy** determines the output format (PDF, CSV, HTML)
3. **Template Method** defines the generation pipeline (header -> body -> footer)

---

## Anti-Patterns: What NOT to Do

### God Class
A single class that knows too much and does too much. It handles data access, business logic, formatting, and validation all in one place. Violates Single Responsibility Principle.

**Signs**: Class has thousands of lines, dozens of methods, and dependencies on everything.
**Fix**: Break it into focused classes, each with a single responsibility.

### Spaghetti Code
Code with tangled control flow -- deeply nested conditions, goto-like jumps, and unclear execution paths. Logic is scattered and intertwined, making it nearly impossible to follow.

**Signs**: Methods with multiple responsibilities, deep nesting, unclear flow.
**Fix**: Extract methods, use early returns, apply patterns to organize behavior.

### Premature Abstraction
Creating elaborate pattern structures "just in case" you need them later. This adds complexity without current benefit, and the abstraction often turns out to be wrong when real requirements emerge.

**Signs**: Interfaces with one implementation, abstract classes with one subclass, factories that produce one type.
**Fix**: Follow YAGNI (You Aren't Gonna Need It). Refactor to patterns when you see a clear need, not before.

### Other Common Anti-Patterns
- **Singleton overuse**: Using Singleton for convenience rather than necessity, creating hidden global state
- **Golden Hammer**: Applying a favorite pattern to every problem regardless of fit
- **Copy-Paste Programming**: Duplicating code instead of abstracting common behavior
- **Lava Flow**: Dead code and forgotten experiments left in the codebase because no one dares remove them

---

## Exercises

| # | Pattern(s) | Description |
|---|---|---|
| 1 | Builder | Build a Pizza class with a fluent builder |
| 2 | Factory Method | Create a NotificationFactory for different notification types |
| 3 | Strategy | Payment system with swappable payment strategies |
| 4 | Observer | Weather station notifying multiple display units |
| 5 | Decorator | Coffee ordering system with stackable decorators |
| 6 | Template Method | Data processing pipeline with customizable steps |
| 7 | Adapter | Adapt a legacy Fahrenheit sensor for a Celsius-based system |
| 8 | Combined | Report generator using Builder + Strategy + Template Method |

---

## Further Reading

- *Design Patterns: Elements of Reusable Object-Oriented Software* -- Gamma, Helm, Johnson, Vlissides (the GoF book)
- *Head First Design Patterns* -- Freeman & Robson (more approachable)
- *Effective Java* -- Joshua Bloch (patterns in idiomatic Java)
- *Refactoring to Patterns* -- Kerievsky (evolving toward patterns from existing code)
