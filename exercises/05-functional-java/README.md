# Lesson 05: Functional Java

## Introduction

Java 8 was a watershed moment for the language. It introduced lambda expressions, functional
interfaces, the Stream API, and Optional -- tools that allow you to write more concise,
expressive, and composable code. These features brought functional programming concepts into
a language that was historically purely object-oriented.

This lesson teaches you to think functionally: treating computation as the evaluation of
functions, favoring immutability, and composing small building blocks into powerful pipelines.

---

## Functional Programming Concepts

### Pure Functions

A **pure function** has two properties:
1. Given the same inputs, it always returns the same output (deterministic).
2. It has no side effects (doesn't modify external state, write to disk, print to console, etc.).

```java
// Pure function: always returns the same result for the same input
public static int add(int a, int b) {
    return a + b;
}

// Impure function: depends on and modifies external state
private static int counter = 0;
public static int addAndCount(int a, int b) {
    counter++;  // Side effect!
    return a + b;
}
```

Pure functions are easier to test, reason about, and parallelize. The Stream API works best
when your operations are pure.

### Immutability

Immutable data cannot be changed after creation. Instead of modifying existing objects, you
create new ones.

```java
// Mutable approach (traditional Java)
List<String> names = new ArrayList<>();
names.add("Alice");
names.add("Bob");

// Immutable approach (functional style)
List<String> names = List.of("Alice", "Bob"); // Unmodifiable
List<String> moreNames = Stream.concat(names.stream(), Stream.of("Charlie"))
    .collect(Collectors.toList());
```

Immutability eliminates entire categories of bugs, especially in concurrent code.

### First-Class Functions

In functional programming, functions are "first-class citizens" -- they can be assigned to
variables, passed as arguments, and returned from other functions. Java achieves this through
functional interfaces and lambda expressions.

```java
// Function assigned to a variable
Function<String, Integer> length = String::length;

// Function passed as an argument
List<String> sorted = names.stream()
    .sorted(Comparator.comparing(length))
    .collect(Collectors.toList());

// Function returned from a method
public static Predicate<String> longerThan(int n) {
    return s -> s.length() > n;
}
```

---

## Lambda Expressions

A lambda expression is a concise way to represent an anonymous function -- a function without
a name that you can define inline.

### Syntax

```java
// Full syntax
(Type param1, Type param2) -> { statements; return value; }

// Type inference (compiler figures out the types)
(param1, param2) -> { statements; return value; }

// Single expression (no braces or return needed)
(param1, param2) -> expression

// Single parameter (no parentheses needed)
param -> expression

// No parameters
() -> expression
```

### Examples

```java
// Before: Anonymous inner class
Comparator<String> byLength = new Comparator<String>() {
    @Override
    public int compare(String a, String b) {
        return Integer.compare(a.length(), b.length());
    }
};

// After: Lambda expression
Comparator<String> byLength = (a, b) -> Integer.compare(a.length(), b.length());

// Runnable
Runnable task = () -> System.out.println("Hello from a lambda!");

// Predicate
Predicate<Integer> isPositive = n -> n > 0;
```

### Variable Capture and Effectively Final

Lambdas can capture variables from their enclosing scope, but those variables must be
**effectively final** (their value never changes after initialization).

```java
String greeting = "Hello"; // Effectively final -- never reassigned

// This works: greeting is effectively final
Function<String, String> greeter = name -> greeting + ", " + name;

int count = 0;
// This does NOT compile: count is modified, so it's not effectively final
// Runnable bad = () -> count++;
```

Why this restriction? Lambdas might execute on different threads, and allowing mutation
of shared variables would create race conditions.

---

## Functional Interfaces

A **functional interface** is an interface with exactly one abstract method. Java provides
many built-in functional interfaces in `java.util.function`.

### Key Functional Interfaces

| Interface | Method | Description |
|-----------|--------|-------------|
| `Predicate<T>` | `boolean test(T t)` | Takes a value, returns true/false |
| `Function<T, R>` | `R apply(T t)` | Takes a value, returns a transformed value |
| `Consumer<T>` | `void accept(T t)` | Takes a value, returns nothing (side effect) |
| `Supplier<T>` | `T get()` | Takes nothing, returns a value |
| `BiFunction<T, U, R>` | `R apply(T t, U u)` | Takes two values, returns a result |
| `UnaryOperator<T>` | `T apply(T t)` | Takes and returns the same type |
| `BinaryOperator<T>` | `T apply(T t1, T t2)` | Takes two of the same type, returns one |

### Predicate<T>

Tests a condition:

```java
Predicate<String> isLong = s -> s.length() > 10;
Predicate<String> startsWithA = s -> s.startsWith("A");

// Composition
Predicate<String> isLongAndStartsWithA = isLong.and(startsWithA);
Predicate<String> isShortOrStartsWithA = isLong.negate().or(startsWithA);

List<String> filtered = names.stream()
    .filter(isLongAndStartsWithA)
    .collect(Collectors.toList());
```

### Function<T, R>

Transforms a value:

```java
Function<String, Integer> toLength = String::length;
Function<Integer, String> toHex = Integer::toHexString;

// Composition: apply toLength first, then toHex
Function<String, String> lengthAsHex = toLength.andThen(toHex);

// compose: apply toHex to the input of toLength (reverse order)
// Function<Integer, Integer> hexLength = toLength.compose(toHex);
```

### Consumer<T>

Performs a side effect:

```java
Consumer<String> printer = System.out::println;
Consumer<String> logger = s -> System.err.println("[LOG] " + s);

// Chain consumers
Consumer<String> printAndLog = printer.andThen(logger);
names.forEach(printAndLog);
```

### Supplier<T>

Provides values lazily:

```java
Supplier<LocalDateTime> now = LocalDateTime::now;
Supplier<Double> randomValue = Math::random;
Supplier<List<String>> emptyList = ArrayList::new;

// Useful for lazy initialization and default values
String name = Optional.ofNullable(userName).orElseGet(() -> "Anonymous");
```

---

## Method References

Method references are a shorthand for lambdas that simply call an existing method.

### Four Types of Method References

```java
// 1. Static method reference: ClassName::staticMethod
Function<String, Integer> parser = Integer::parseInt;
// Equivalent to: s -> Integer.parseInt(s)

// 2. Instance method on a specific object: instance::method
String prefix = "Hello";
Function<String, String> greeter = prefix::concat;
// Equivalent to: s -> prefix.concat(s)

// 3. Instance method on the parameter: ClassName::instanceMethod
Function<String, String> upper = String::toUpperCase;
// Equivalent to: s -> s.toUpperCase()

// 4. Constructor reference: ClassName::new
Supplier<ArrayList<String>> listFactory = ArrayList::new;
Function<String, StringBuilder> sbFactory = StringBuilder::new;
// Equivalent to: s -> new StringBuilder(s)
```

### When to Use Method References

Use method references when the lambda simply delegates to an existing method. They're more
readable when the intent is clear:

```java
// Method reference is clearer here
names.stream().map(String::toUpperCase).collect(Collectors.toList());

// Lambda is clearer here (the logic isn't a simple delegation)
names.stream().map(s -> s.substring(0, Math.min(s.length(), 3))).collect(Collectors.toList());
```

---

## The Stream API

A **Stream** is a sequence of elements that supports aggregate operations. Streams are lazy,
potentially infinite, and can be processed in parallel.

### Creating Streams

```java
// From a collection
List<String> list = List.of("a", "b", "c");
Stream<String> fromList = list.stream();

// From values
Stream<String> fromValues = Stream.of("x", "y", "z");

// From an array
String[] array = {"a", "b", "c"};
Stream<String> fromArray = Arrays.stream(array);

// Infinite streams
Stream<Integer> ones = Stream.generate(() -> 1);
Stream<Integer> counting = Stream.iterate(0, n -> n + 1);

// From a range
IntStream range = IntStream.rangeClosed(1, 100); // 1 to 100 inclusive
```

### Intermediate vs Terminal Operations

**Intermediate operations** return a new stream and are lazy (nothing happens until a terminal
operation is called):
- `filter`, `map`, `flatMap`, `sorted`, `distinct`, `peek`, `limit`, `skip`

**Terminal operations** trigger the processing and produce a result:
- `collect`, `forEach`, `reduce`, `count`, `min`, `max`, `anyMatch`, `allMatch`, `findFirst`

```java
// Nothing happens here -- intermediate operations are lazy
Stream<String> stream = names.stream()
    .filter(n -> n.length() > 3)
    .map(String::toUpperCase);

// NOW the pipeline executes, because collect is a terminal operation
List<String> result = stream.collect(Collectors.toList());
```

**Important**: A stream can only be consumed once. After a terminal operation, the stream
is closed.

---

## Stream Operations in Detail

### filter

Keeps elements that match a predicate:

```java
List<Integer> evens = numbers.stream()
    .filter(n -> n % 2 == 0)
    .collect(Collectors.toList());
```

### map

Transforms each element:

```java
List<Integer> lengths = words.stream()
    .map(String::length)
    .collect(Collectors.toList());
```

### flatMap

Maps each element to a stream, then flattens all the streams into one:

```java
List<List<String>> nested = List.of(
    List.of("a", "b"),
    List.of("c", "d"),
    List.of("e")
);

List<String> flat = nested.stream()
    .flatMap(Collection::stream)
    .collect(Collectors.toList());
// ["a", "b", "c", "d", "e"]
```

### reduce

Combines all elements into a single result:

```java
// Sum of all numbers
int sum = numbers.stream()
    .reduce(0, Integer::sum);

// Longest string
Optional<String> longest = words.stream()
    .reduce((a, b) -> a.length() >= b.length() ? a : b);

// With identity, accumulator, and combiner (for parallel)
int total = numbers.stream()
    .reduce(0, (subtotal, element) -> subtotal + element, Integer::sum);
```

### collect

The most versatile terminal operation. Gathers stream elements into a collection or other
data structure:

```java
List<String> list = stream.collect(Collectors.toList());
Set<String> set = stream.collect(Collectors.toSet());
String joined = stream.collect(Collectors.joining(", "));
```

---

## Collectors

The `Collectors` utility class provides many useful collector implementations.

### Basic Collectors

```java
// To list, set, or specific collection
List<String> list = stream.collect(Collectors.toList());
Set<String> set = stream.collect(Collectors.toSet());
TreeSet<String> treeSet = stream.collect(Collectors.toCollection(TreeSet::new));

// To map
Map<String, Integer> nameLengths = names.stream()
    .collect(Collectors.toMap(
        name -> name,         // key mapper
        String::length        // value mapper
    ));

// Joining strings
String csv = names.stream()
    .collect(Collectors.joining(", ", "[", "]"));
// "[Alice, Bob, Charlie]"
```

### Grouping and Partitioning

```java
// Group by a classifier
Map<String, List<Employee>> byDept = employees.stream()
    .collect(Collectors.groupingBy(Employee::getDepartment));

// Group by with downstream collector
Map<String, Long> countByDept = employees.stream()
    .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));

// Partition by a predicate (true/false groups)
Map<Boolean, List<Employee>> seniorVsJunior = employees.stream()
    .collect(Collectors.partitioningBy(e -> e.getYearsOfService() > 5));
```

### Statistical Collectors

```java
// Counting
long count = stream.collect(Collectors.counting());

// Summing
int totalSalary = employees.stream()
    .collect(Collectors.summingInt(Employee::getSalary));

// Averaging
double avgSalary = employees.stream()
    .collect(Collectors.averagingDouble(Employee::getSalary));

// All statistics at once
IntSummaryStatistics stats = employees.stream()
    .collect(Collectors.summarizingInt(Employee::getSalary));
// stats.getMax(), stats.getMin(), stats.getAverage(), stats.getSum(), stats.getCount()
```

---

## Optional

`Optional<T>` is a container that may or may not contain a value. It's Java's way of
representing "a value that might not be there" without using null.

### Creating Optionals

```java
Optional<String> present = Optional.of("hello");       // Must not be null
Optional<String> empty = Optional.empty();              // No value
Optional<String> maybe = Optional.ofNullable(getValue()); // May be null
```

### Checking and Getting Values

```java
if (opt.isPresent()) {
    System.out.println(opt.get());
}

// Better: use ifPresent with a Consumer
opt.ifPresent(System.out::println);

// Provide a default
String value = opt.orElse("default");
String value = opt.orElseGet(() -> computeDefault()); // Lazy
String value = opt.orElseThrow(() -> new RuntimeException("Missing!"));
```

### Transforming Optionals

```java
// map: transform the value if present
Optional<Integer> length = maybeName.map(String::length);

// flatMap: when the transformation itself returns an Optional
Optional<String> city = findUser(id)
    .flatMap(User::getAddress)    // getAddress returns Optional<Address>
    .flatMap(Address::getCity);   // getCity returns Optional<String>

// filter: keep the value only if it matches
Optional<String> longName = maybeName.filter(n -> n.length() > 5);
```

### Optional Anti-Patterns

```java
// BAD: Using Optional as a method parameter
public void process(Optional<String> name) { } // Don't do this

// BAD: Using Optional for fields
private Optional<String> middleName; // Don't do this

// BAD: Using isPresent/get instead of functional methods
if (opt.isPresent()) {
    return opt.get().toUpperCase();
} else {
    return "DEFAULT";
}

// GOOD: Use map and orElse
return opt.map(String::toUpperCase).orElse("DEFAULT");
```

Optional should primarily be used as a return type to indicate that a method might not
return a value.

---

## When to Use Streams vs Loops

Streams are not always better than loops. Consider these factors:

### Use Streams When:
- You're doing filter/map/reduce operations on collections
- The pipeline is straightforward and readable
- You want to leverage parallel processing
- You're grouping, partitioning, or collecting data

### Use Loops When:
- You need to modify the collection while iterating
- The logic requires complex state management between iterations
- You need to break out of the loop early (streams don't support `break`)
- Performance is critical and the overhead of stream creation matters
- The loop body has side effects that make the pipeline hard to follow

```java
// Stream is cleaner here
List<String> upperNames = names.stream()
    .filter(n -> n.length() > 3)
    .map(String::toUpperCase)
    .sorted()
    .collect(Collectors.toList());

// Loop is cleaner here (complex state between iterations)
int maxStreak = 0;
int currentStreak = 0;
for (boolean win : results) {
    if (win) {
        currentStreak++;
        maxStreak = Math.max(maxStreak, currentStreak);
    } else {
        currentStreak = 0;
    }
}
```

---

## Chaining and Composing Functions

One of the most powerful aspects of functional programming is composition -- building complex
behavior from simple building blocks.

```java
// Compose predicates
Predicate<Product> affordable = p -> p.getPrice() < 50;
Predicate<Product> inStock = p -> p.getQuantity() > 0;
Predicate<Product> electronics = p -> "Electronics".equals(p.getCategory());

Predicate<Product> buyable = affordable.and(inStock).and(electronics);

// Compose functions
Function<String, String> trim = String::trim;
Function<String, String> lower = String::toLowerCase;
Function<String, String> sanitize = trim.andThen(lower);

// Build a processing pipeline
Function<List<String>, List<String>> pipeline = list -> list.stream()
    .map(sanitize)
    .filter(s -> !s.isEmpty())
    .distinct()
    .sorted()
    .collect(Collectors.toList());
```

---

## Exercises

| Exercise | Topic | Description |
|----------|-------|-------------|
| 01 | Lambdas | Rewrite anonymous inner classes as lambda expressions |
| 02 | Predicate composition | Chain predicates to filter products |
| 03 | Stream transformations | Transform strings with filter, map, sort |
| 04 | Stream reduction | Calculate statistics on order amounts |
| 05 | Collectors | Group employees and compute department statistics |
| 06 | Optional | Build a safe lookup chain handling missing values |
| 07 | FlatMap | Extract unique words from sentences |
| 08 | Custom functional interface | Define and use a transformation pipeline |

Start with the starter files, implement the TODOs, then check your work against the
files in the `answers/` directory.
