# Lesson 04: Error Handling in Java

## Introduction

Every program encounters unexpected situations: a file that doesn't exist, a user who enters
letters instead of numbers, a network connection that drops mid-request. How your code handles
these situations determines whether your application is robust and trustworthy or fragile and
frustrating.

Java's exception handling mechanism provides a structured, type-safe way to deal with errors.
Unlike languages that rely on error codes or sentinel return values, Java forces you to
acknowledge and handle errors explicitly -- a design choice that leads to more reliable software.

---

## What Are Exceptions?

An **exception** is an event that disrupts the normal flow of a program. When an exceptional
condition occurs, Java creates an object that contains information about the error -- its type,
a message, and a stack trace showing exactly where it happened.

```java
int[] numbers = {1, 2, 3};
System.out.println(numbers[10]); // throws ArrayIndexOutOfBoundsException
```

When this code runs, Java creates an `ArrayIndexOutOfBoundsException` object and "throws" it.
If nothing catches the exception, the program terminates and prints a stack trace.

### The Exception Hierarchy

All exceptions and errors in Java descend from a single class hierarchy:

```
Throwable
├── Error                        (serious problems, don't catch these)
│   ├── OutOfMemoryError
│   ├── StackOverflowError
│   └── VirtualMachineError
│
└── Exception                    (recoverable problems)
    ├── IOException              (checked)
    ├── SQLException             (checked)
    ├── FileNotFoundException    (checked)
    │
    └── RuntimeException         (unchecked)
        ├── NullPointerException
        ├── IllegalArgumentException
        ├── IndexOutOfBoundsException
        ├── ClassCastException
        └── ArithmeticException
```

**Throwable**: The root of the hierarchy. Both `Error` and `Exception` extend it.

**Error**: Represents serious problems that a reasonable application should not try to catch.
These are typically conditions outside your control -- the JVM running out of memory, a stack
overflow from infinite recursion, or an internal JVM error. You almost never catch these.

**Exception**: Represents conditions that a reasonable application might want to catch and
recover from. This is where most of your error handling lives.

**RuntimeException**: A subclass of `Exception` that represents programming errors -- bugs
in your code rather than external problems. These are unchecked (the compiler doesn't force
you to handle them).

---

## Checked vs Unchecked Exceptions

This is one of the most important distinctions in Java, and a frequent source of confusion.

### Checked Exceptions

Any exception that extends `Exception` but NOT `RuntimeException` is **checked**. The compiler
forces you to either catch it or declare it in your method signature with `throws`.

```java
// This won't compile -- FileNotFoundException is checked
public void readFile() {
    FileReader reader = new FileReader("data.txt"); // Compiler error!
}

// Option 1: Catch it
public void readFile() {
    try {
        FileReader reader = new FileReader("data.txt");
    } catch (FileNotFoundException e) {
        System.err.println("File not found: " + e.getMessage());
    }
}

// Option 2: Declare it
public void readFile() throws FileNotFoundException {
    FileReader reader = new FileReader("data.txt");
}
```

**When to use checked exceptions**: For recoverable conditions that the caller can reasonably
be expected to handle. Examples: file not found, network timeout, invalid user input from
an external source.

### Unchecked Exceptions

Any exception that extends `RuntimeException` is **unchecked**. The compiler does not force
you to handle them. They typically represent programming errors.

```java
// This compiles fine, but will throw NullPointerException at runtime
String name = null;
System.out.println(name.length()); // NullPointerException
```

**When to use unchecked exceptions**: For programming errors that indicate bugs. If the caller
can't reasonably recover, an unchecked exception is appropriate. Examples: null pointer
dereference, array index out of bounds, illegal argument.

### The Debate

There is ongoing debate in the Java community about checked exceptions. Some developers feel
they add too much boilerplate. Modern Java frameworks (Spring, for example) tend to favor
unchecked exceptions. The key is consistency within your codebase and team.

---

## try/catch/finally Blocks

The `try/catch/finally` statement is the fundamental mechanism for handling exceptions.

### Basic try/catch

```java
try {
    int result = 10 / 0;
    System.out.println(result);
} catch (ArithmeticException e) {
    System.err.println("Cannot divide by zero: " + e.getMessage());
}
```

The code in the `try` block is monitored for exceptions. If one occurs, execution jumps
immediately to the matching `catch` block. The rest of the `try` block is skipped.

### Multiple catch blocks

```java
try {
    String text = readFile("config.txt");
    int value = Integer.parseInt(text.trim());
} catch (FileNotFoundException e) {
    System.err.println("Config file missing: " + e.getMessage());
} catch (IOException e) {
    System.err.println("Error reading config: " + e.getMessage());
} catch (NumberFormatException e) {
    System.err.println("Config contains non-numeric value: " + e.getMessage());
}
```

**Order matters**: Catch blocks are evaluated top to bottom. Put more specific exceptions
before more general ones. The compiler will error if a more general catch block comes before
a more specific one (since the specific block would be unreachable).

### Multi-catch (Java 7+)

When you want to handle multiple exception types the same way:

```java
try {
    // some code
} catch (FileNotFoundException | NumberFormatException e) {
    System.err.println("Configuration error: " + e.getMessage());
}
```

Note: The caught exception variable `e` is implicitly final in a multi-catch.

### The finally Block

The `finally` block executes regardless of whether an exception was thrown, caught, or
propagated. It is guaranteed to run (with very few exceptions, like `System.exit()` or
the JVM crashing).

```java
FileReader reader = null;
try {
    reader = new FileReader("data.txt");
    // process file
} catch (IOException e) {
    System.err.println("Error: " + e.getMessage());
} finally {
    // This runs no matter what
    if (reader != null) {
        try {
            reader.close();
        } catch (IOException e) {
            // Even closing can fail!
        }
    }
}
```

Use `finally` for cleanup: closing resources, releasing locks, resetting state. But as
you can see, this gets verbose -- which is why try-with-resources was introduced.

---

## try-with-resources (AutoCloseable)

Java 7 introduced try-with-resources to simplify resource management. Any object that
implements `AutoCloseable` (or its parent `Closeable`) can be declared in the try statement
and will be automatically closed when the block exits.

```java
// Before: verbose and error-prone
BufferedReader reader = null;
try {
    reader = new BufferedReader(new FileReader("data.txt"));
    String line = reader.readLine();
    System.out.println(line);
} catch (IOException e) {
    e.printStackTrace();
} finally {
    if (reader != null) {
        try { reader.close(); } catch (IOException e) { /* swallowed */ }
    }
}

// After: clean and correct
try (BufferedReader reader = new BufferedReader(new FileReader("data.txt"))) {
    String line = reader.readLine();
    System.out.println(line);
} catch (IOException e) {
    e.printStackTrace();
}
// reader is automatically closed here, even if an exception occurred
```

### Multiple Resources

```java
try (
    FileInputStream fis = new FileInputStream("input.txt");
    FileOutputStream fos = new FileOutputStream("output.txt");
    BufferedReader reader = new BufferedReader(new InputStreamReader(fis));
    BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(fos))
) {
    String line;
    while ((line = reader.readLine()) != null) {
        writer.write(line);
        writer.newLine();
    }
}
// All four resources are closed in reverse order of declaration
```

### Creating Your Own AutoCloseable

```java
public class DatabaseConnection implements AutoCloseable {
    public DatabaseConnection(String url) {
        System.out.println("Opening connection to " + url);
    }

    public void query(String sql) {
        System.out.println("Executing: " + sql);
    }

    @Override
    public void close() {
        System.out.println("Closing connection");
    }
}

// Usage
try (DatabaseConnection db = new DatabaseConnection("jdbc:mydb://localhost")) {
    db.query("SELECT * FROM users");
} // close() is called automatically
```

---

## Throwing Exceptions: throw and throws

### throw

Use `throw` to create and throw an exception:

```java
public void setAge(int age) {
    if (age < 0) {
        throw new IllegalArgumentException("Age cannot be negative: " + age);
    }
    if (age > 150) {
        throw new IllegalArgumentException("Age is unrealistically high: " + age);
    }
    this.age = age;
}
```

### throws

Use `throws` in a method signature to declare that the method might throw a checked exception:

```java
public String readConfig(String path) throws IOException {
    try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
        return reader.readLine();
    }
}
```

The `throws` clause tells the caller: "You need to handle this exception or declare it yourself."
This creates a chain of responsibility -- the exception propagates up the call stack until
something handles it.

---

## Creating Custom Exceptions

Custom exceptions make your code more readable and allow callers to catch specific error
conditions.

### Basic Custom Exception (Checked)

```java
public class InsufficientFundsException extends Exception {
    private final double amount;
    private final double balance;

    public InsufficientFundsException(double amount, double balance) {
        super(String.format("Cannot withdraw %.2f: only %.2f available", amount, balance));
        this.amount = amount;
        this.balance = balance;
    }

    public double getAmount() { return amount; }
    public double getBalance() { return balance; }
}
```

### Basic Custom Exception (Unchecked)

```java
public class InvalidConfigurationException extends RuntimeException {
    public InvalidConfigurationException(String message) {
        super(message);
    }

    public InvalidConfigurationException(String message, Throwable cause) {
        super(message, cause);
    }
}
```

### Best Practices for Custom Exceptions

1. **Extend the right class**: Extend `Exception` for recoverable conditions, `RuntimeException`
   for programming errors.
2. **Provide multiple constructors**: At minimum, provide constructors for message-only and
   message-with-cause.
3. **Include relevant context**: Add fields that help the caller understand and handle the error.
4. **Follow naming conventions**: Exception class names should end with "Exception".
5. **Keep the hierarchy shallow**: Don't create deep exception hierarchies. One or two levels
   of custom exceptions is usually sufficient.

---

## Best Practices

### 1. Catch Specific Exceptions

```java
// BAD: Catches everything, including programming errors
try {
    processData();
} catch (Exception e) {
    log.error("Error", e);
}

// GOOD: Catches only what you expect and can handle
try {
    processData();
} catch (DataFormatException e) {
    log.warn("Invalid data format, using defaults", e);
    useDefaults();
} catch (IOException e) {
    log.error("Cannot read data source", e);
    throw new DataAccessException("Failed to process data", e);
}
```

### 2. Don't Swallow Exceptions

```java
// BAD: The exception disappears -- you'll never know something went wrong
try {
    importantOperation();
} catch (Exception e) {
    // do nothing
}

// GOOD: At minimum, log it
try {
    importantOperation();
} catch (SpecificException e) {
    log.error("Operation failed", e);
    // Handle or rethrow
}
```

### 3. Fail Fast

Validate inputs at the boundary. Don't let bad data travel deep into your system before failing.

```java
public void transferMoney(Account from, Account to, double amount) {
    // Fail fast: validate everything up front
    Objects.requireNonNull(from, "Source account must not be null");
    Objects.requireNonNull(to, "Destination account must not be null");
    if (amount <= 0) {
        throw new IllegalArgumentException("Transfer amount must be positive: " + amount);
    }
    if (from.equals(to)) {
        throw new IllegalArgumentException("Cannot transfer to the same account");
    }

    // Now proceed with confidence
    from.debit(amount);
    to.credit(amount);
}
```

### 4. Use Exception Chaining

When catching a low-level exception and throwing a higher-level one, always include the
original as the cause:

```java
try {
    connection.execute(sql);
} catch (SQLException e) {
    // Preserve the original exception as the cause
    throw new DataAccessException("Failed to execute query: " + sql, e);
}
```

### 5. Clean Up Resources

Always use try-with-resources for `AutoCloseable` objects. For other resources, use `finally`.

### 6. Document Exceptions

Use `@throws` Javadoc tags to document when and why your methods throw exceptions:

```java
/**
 * Withdraws the specified amount from this account.
 *
 * @param amount the amount to withdraw
 * @throws IllegalArgumentException if amount is negative or zero
 * @throws InsufficientFundsException if the account balance is too low
 */
public void withdraw(double amount) throws InsufficientFundsException {
    // ...
}
```

---

## Defensive Programming

Defensive programming means writing code that anticipates and handles potential problems
before they cause failures.

### Validating Inputs

```java
public User createUser(String name, String email, int age) {
    if (name == null || name.isBlank()) {
        throw new IllegalArgumentException("Name must not be null or blank");
    }
    if (email == null || !email.contains("@")) {
        throw new IllegalArgumentException("Invalid email address: " + email);
    }
    if (age < 0 || age > 150) {
        throw new IllegalArgumentException("Age must be between 0 and 150: " + age);
    }
    return new User(name, email, age);
}
```

### Using Objects.requireNonNull

```java
public class OrderService {
    private final OrderRepository repository;
    private final EmailService emailService;

    public OrderService(OrderRepository repository, EmailService emailService) {
        this.repository = Objects.requireNonNull(repository, "repository must not be null");
        this.emailService = Objects.requireNonNull(emailService, "emailService must not be null");
    }
}
```

### Preconditions

Some teams use a utility class (like Guava's `Preconditions`) for validation:

```java
public void setQuantity(int quantity) {
    if (quantity < 0) {
        throw new IllegalArgumentException("Quantity must not be negative: " + quantity);
    }
    if (quantity > MAX_QUANTITY) {
        throw new IllegalArgumentException(
            "Quantity " + quantity + " exceeds maximum " + MAX_QUANTITY);
    }
    this.quantity = quantity;
}
```

---

## Common Exceptions Every Java Developer Encounters

### NullPointerException

The most common Java exception. Occurs when you try to use a reference that is `null`.

```java
String name = null;
name.length();          // NullPointerException
```

**Prevention**: Use `Objects.requireNonNull()`, the `Optional` class, null checks, and
the `@NonNull`/`@Nullable` annotations.

### IllegalArgumentException

Thrown to indicate that a method received an inappropriate argument.

```java
public void setPort(int port) {
    if (port < 0 || port > 65535) {
        throw new IllegalArgumentException("Port out of range: " + port);
    }
}
```

### IndexOutOfBoundsException

Thrown when an index (array, string, list) is out of range.

```java
List<String> list = List.of("a", "b", "c");
list.get(5); // IndexOutOfBoundsException
```

### ClassCastException

Thrown when you try to cast an object to an incompatible type.

```java
Object obj = "hello";
Integer num = (Integer) obj; // ClassCastException
```

**Prevention**: Use `instanceof` before casting.

### IOException

Thrown when an I/O operation fails -- file not found, network error, disk full.

```java
// Always handle IOException when working with files, network, etc.
try (var reader = new BufferedReader(new FileReader("missing.txt"))) {
    reader.readLine();
} catch (IOException e) {
    // handle it
}
```

### IllegalStateException

Thrown when a method is called at an inappropriate time -- the object is not in the right
state for the operation.

```java
Iterator<String> it = list.iterator();
it.remove(); // IllegalStateException -- must call next() first
```

---

## Exception Anti-Patterns to Avoid

### 1. Using Exceptions for Flow Control

```java
// BAD: Exceptions are expensive; don't use them for normal control flow
try {
    int i = 0;
    while (true) {
        array[i++].process();
    }
} catch (ArrayIndexOutOfBoundsException e) {
    // We're done iterating
}

// GOOD: Use a normal loop
for (int i = 0; i < array.length; i++) {
    array[i].process();
}
```

### 2. Catching Throwable or Error

```java
// BAD: Don't catch Throwable -- it includes Errors you shouldn't handle
try {
    riskyOperation();
} catch (Throwable t) {
    log.error("Something went wrong", t);
}

// GOOD: Catch specific Exception types
try {
    riskyOperation();
} catch (SpecificException e) {
    handleGracefully(e);
}
```

### 3. Returning null Instead of Throwing

```java
// BAD: Caller has to remember to check for null
public User findUser(String id) {
    try {
        return repository.find(id);
    } catch (Exception e) {
        return null; // Caller will get a NullPointerException later
    }
}

// GOOD: Throw a meaningful exception or return Optional
public User findUser(String id) {
    return Optional.ofNullable(repository.find(id))
        .orElseThrow(() -> new UserNotFoundException("No user with id: " + id));
}
```

### 4. Logging and Rethrowing

```java
// BAD: The same exception gets logged multiple times as it propagates
try {
    doSomething();
} catch (SomeException e) {
    log.error("Error!", e);
    throw e; // Now the caller logs it again
}

// GOOD: Either log OR rethrow, not both (unless you're at a boundary)
try {
    doSomething();
} catch (SomeException e) {
    throw new HigherLevelException("Context about what we were doing", e);
}
```

### 5. Overly Broad throws Clauses

```java
// BAD: Tells the caller nothing useful
public void processOrder() throws Exception {
    // ...
}

// GOOD: Be specific about what can go wrong
public void processOrder() throws OrderValidationException, PaymentException {
    // ...
}
```

---

## Exercises

Work through the exercises in order. Each builds on concepts from the previous ones.

| Exercise | Topic | Description |
|----------|-------|-------------|
| 01 | try/catch | Safe division with error handling |
| 02 | try-with-resources | Reading files with proper resource management |
| 03 | Custom exceptions | Bank account with domain-specific exceptions |
| 04 | Input validation | User registration with comprehensive validation |
| 05 | Exception chaining | Wrapping low-level exceptions in domain exceptions |
| 06 | Retry logic | Retrying unreliable operations |

Start with the starter files (Exercise01.java through Exercise06.java), implement the TODOs,
then check your work against the files in the `answers/` directory.
