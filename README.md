# Java Programming Course

A comprehensive, self-paced Java course designed for beginners. Progress from writing your first line of Java through professional-level design patterns, build systems, and architecture.

## Prerequisites

- Basic comfort with a terminal/command line
- A text editor or IDE (IntelliJ IDEA Community or VS Code with Java extensions recommended)
- JDK 17+ installed ([Eclipse Temurin](https://adoptium.net/) or [Amazon Corretto](https://aws.amazon.com/corretto/))
- Maven 3.8+ (needed for lessons 10+)

### Verify Your Setup

```bash
java -version    # Should show 17 or higher
javac -version   # Should match
mvn -version     # Needed for lesson 10+
```

## Course Roadmap

### Phase 1: Foundations (Lessons 1-3)
Build the core skills. Every Java program you'll ever write uses these concepts.

| Lesson | Topic | Exercises | Key Concepts |
|--------|-------|-----------|--------------|
| 01 | **Java Fundamentals** | 8 | Variables, types, control flow, methods, arrays |
| 02 | **Object-Oriented Programming** | 8 | Classes, objects, inheritance, interfaces, polymorphism |
| 03 | **Collections & Generics** | 8 | Lists, Maps, Sets, type parameters, iteration |

### Phase 2: Intermediate (Lessons 4-6)
Write robust, modern Java. These lessons separate beginners from competent developers.

| Lesson | Topic | Exercises | Key Concepts |
|--------|-------|-----------|--------------|
| 04 | **Error Handling** | 6 | Exceptions, try/catch, custom exceptions, defensive programming |
| 05 | **Functional Java** | 8 | Lambdas, streams, Optional, method references, functional interfaces |
| 06 | **Concurrency** | 6 | Threads, synchronization, concurrent collections, ExecutorService |

### Phase 3: Professional (Lessons 7-9)
Write code that other developers want to work with. Industry patterns and practices.

| Lesson | Topic | Exercises | Key Concepts |
|--------|-------|-----------|--------------|
| 07 | **Design Patterns** | 8 | Builder, Factory, Strategy, Observer, Template Method, Decorator |
| 08 | **Dependency Injection** | 6 | Inversion of control, Guice basics, modules, testing with DI |
| 09 | **Testing** | 8 | JUnit 5, assertions, mocking, test organization, TDD |

### Phase 4: Real-World (Lessons 10-12)
Build and ship production software. How professional Java projects actually work.

| Lesson | Topic | Exercises | Key Concepts |
|--------|-------|-----------|--------------|
| 10 | **Maven & Build Systems** | 8 | POM files, dependencies, modules, versioning, releases |
| 11 | **Persistence & Data** | 6 | JDBC, repositories, transactions, ORM concepts |
| 12 | **Real-World Architecture** | 6 | Service layers, configuration, type safety, monitoring |

## How to Use This Course

### Recommended Workflow

1. **Read the lesson README** - Understand concepts before writing code
2. **Describe your approach** - Before coding, explain in English what you plan to do
3. **Write the code** - Attempt every exercise. Struggle is learning.
4. **Debug patiently** - Read error messages carefully. They're clues, not obstacles.
5. **Compare with answers** - Only AFTER you have a working solution, check `answers/`
6. **Reflect** - What was hard? What surprised you? Write it down.

### Pace

- **Target**: 2-3 exercises per session
- **Depth over speed**: Understanding one exercise deeply beats rushing through five
- **Revisit**: If a later lesson feels hard, go back and redo earlier exercises
- **Practice**: Write extra code beyond the exercises. Experiment freely.

### Running Exercises

For lessons 01-09, compile and run individual files:
```bash
cd exercises/01-java-fundamentals

# Compile your solution
javac Exercise01.java

# Run it
java Exercise01
```

For lessons 10-12, use Maven:
```bash
cd exercises/10-maven-and-modules/my-first-project

# Build and test
mvn clean test
```

## Four Questions to Always Ask

1. **What does this code actually do?** - Can you trace through it line by line?
2. **What could go wrong?** - What inputs would break it? What assumptions are you making?
3. **Is there a simpler way?** - The best code is often the shortest code that's still clear.
4. **Could I explain this to someone else?** - If not, you don't understand it yet.

## Quick Reference

### Java Primitive Types
| Type | Size | Range | Example |
|------|------|-------|---------|
| `byte` | 8-bit | -128 to 127 | `byte b = 42;` |
| `short` | 16-bit | -32,768 to 32,767 | `short s = 1000;` |
| `int` | 32-bit | -2^31 to 2^31-1 | `int i = 42000;` |
| `long` | 64-bit | -2^63 to 2^63-1 | `long l = 42000L;` |
| `float` | 32-bit | ~7 decimal digits | `float f = 3.14f;` |
| `double` | 64-bit | ~15 decimal digits | `double d = 3.14159;` |
| `boolean` | 1-bit | true/false | `boolean b = true;` |
| `char` | 16-bit | Unicode character | `char c = 'A';` |

### Access Modifiers
| Modifier | Class | Package | Subclass | World |
|----------|-------|---------|----------|-------|
| `public` | Yes | Yes | Yes | Yes |
| `protected` | Yes | Yes | Yes | No |
| (default) | Yes | Yes | No | No |
| `private` | Yes | No | No | No |

### Common Collection Types
| Interface | Implementation | Use When |
|-----------|---------------|----------|
| `List<T>` | `ArrayList<T>` | Ordered, index-based access |
| `List<T>` | `LinkedList<T>` | Frequent insertions/removals |
| `Set<T>` | `HashSet<T>` | Unique elements, no order needed |
| `Set<T>` | `TreeSet<T>` | Unique elements, sorted |
| `Map<K,V>` | `HashMap<K,V>` | Key-value lookup |
| `Map<K,V>` | `TreeMap<K,V>` | Key-value lookup, sorted keys |
| `Queue<T>` | `ArrayDeque<T>` | FIFO processing |

### Common Design Patterns
| Pattern | Purpose | When to Use |
|---------|---------|-------------|
| Builder | Construct complex objects step by step | Many optional parameters |
| Factory | Create objects without specifying exact class | Object creation varies by context |
| Strategy | Swap algorithms at runtime | Multiple ways to do the same thing |
| Observer | Notify dependents of state changes | Event-driven systems |
| Template Method | Define algorithm skeleton, let subclasses fill steps | Common workflow with varying steps |
| Decorator | Add behavior to objects dynamically | Extend functionality without subclassing |
