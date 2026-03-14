# Lesson 02: Object-Oriented Programming

In Lesson 01, you learned to write procedural code: variables, loops, methods, and arrays. Now
you will learn **Object-Oriented Programming (OOP)**, the paradigm that makes Java truly powerful.
OOP lets you model real-world concepts as **objects** that bundle data and behavior together.

---

## Table of Contents

1. [What is OOP?](#what-is-oop)
2. [Classes: Fields, Constructors, Methods](#classes-fields-constructors-methods)
3. [Encapsulation](#encapsulation)
4. [The `this` Keyword](#the-this-keyword)
5. [Static vs Instance Members](#static-vs-instance-members)
6. [Inheritance](#inheritance)
7. [Abstract Classes](#abstract-classes)
8. [Interfaces](#interfaces)
9. [Polymorphism](#polymorphism)
10. [The Object Class](#the-object-class)
11. [Exercises](#exercises)

---

## What is OOP?

Object-Oriented Programming is built on one core idea: **objects are bundles of data and behavior**.

Think about a real-world bank account:
- **Data**: account number, owner name, balance
- **Behavior**: deposit, withdraw, check balance

In procedural code, these would be separate variables and functions with no formal connection.
In OOP, they live together inside an **object**:

```java
BankAccount myAccount = new BankAccount("Alice", 1000.0);
myAccount.deposit(500.0);
System.out.println(myAccount.getBalance()); // 1500.0
```

### The Four Pillars of OOP

| Pillar | Description |
|--------|-------------|
| **Encapsulation** | Hide internal details, expose only what is necessary |
| **Inheritance** | Create new classes based on existing ones |
| **Polymorphism** | Treat different types through a common interface |
| **Abstraction** | Focus on *what* something does, not *how* it does it |

We will cover each of these in this lesson.

---

## Classes: Fields, Constructors, Methods

A **class** is a blueprint for creating objects. It defines what data an object holds (fields)
and what it can do (methods).

### Defining a Class

```java
public class Dog {
    // Fields (instance variables) -- the data each Dog holds
    String name;
    String breed;
    int age;

    // Constructor -- called when you create a new Dog
    public Dog(String name, String breed, int age) {
        this.name = name;
        this.breed = breed;
        this.age = age;
    }

    // Method -- behavior that a Dog can perform
    public void bark() {
        System.out.println(name + " says: Woof!");
    }

    public String describe() {
        return name + " is a " + age + "-year-old " + breed + ".";
    }
}
```

### Creating Objects (Instances)

```java
Dog myDog = new Dog("Buddy", "Golden Retriever", 3);
myDog.bark();                         // "Buddy says: Woof!"
System.out.println(myDog.describe()); // "Buddy is a 3-year-old Golden Retriever."

Dog anotherDog = new Dog("Max", "Poodle", 5);
anotherDog.bark();                    // "Max says: Woof!"
```

Each object has its **own copy** of the fields. Changing `myDog.name` does not affect
`anotherDog.name`.

### Constructor Overloading

You can have multiple constructors with different parameter lists:

```java
public class Dog {
    String name;
    String breed;
    int age;

    // Full constructor
    public Dog(String name, String breed, int age) {
        this.name = name;
        this.breed = breed;
        this.age = age;
    }

    // Simplified constructor with default age
    public Dog(String name, String breed) {
        this(name, breed, 0); // Calls the other constructor
    }
}
```

---

## Encapsulation

Encapsulation means **hiding the internal state** of an object and requiring all interaction
to go through well-defined methods. This protects your data from being put into an invalid state.

### The Problem Without Encapsulation

```java
// BAD: Fields are public, anyone can set invalid values
public class BankAccount {
    public double balance;
}

BankAccount account = new BankAccount();
account.balance = -1000; // Oops! Negative balance -- nothing stops this!
```

### The Solution: Private Fields + Getters/Setters

```java
public class BankAccount {
    private double balance; // Only accessible within this class

    public BankAccount(double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
        this.balance = initialBalance;
    }

    // Getter -- read the balance
    public double getBalance() {
        return balance;
    }

    // Controlled modification -- not a simple setter!
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            return false; // Withdrawal denied
        }
        balance -= amount;
        return true;
    }
}
```

Now it is **impossible** for external code to set a negative balance. The `withdraw` method
enforces the business rule.

### Access Modifiers

| Modifier | Class | Package | Subclass | World |
|----------|-------|---------|----------|-------|
| `public` | Yes | Yes | Yes | Yes |
| `protected` | Yes | Yes | Yes | No |
| *(default/package)* | Yes | Yes | No | No |
| `private` | Yes | No | No | No |

**Rule of thumb**: Make fields `private`, make methods `public` (or `protected` if they are
only for subclasses).

---

## The `this` Keyword

`this` refers to **the current object** -- the specific instance whose method is being called.

### Disambiguating Field Names

When a constructor or method parameter has the same name as a field, use `this` to distinguish them:

```java
public class Point {
    private int x;
    private int y;

    public Point(int x, int y) {
        this.x = x;  // this.x is the field, x is the parameter
        this.y = y;
    }
}
```

### Calling Another Constructor

```java
public class Point {
    private int x;
    private int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Point() {
        this(0, 0); // Calls the two-argument constructor
    }
}
```

### Returning `this` for Method Chaining

```java
public class Builder {
    private String name;
    private int value;

    public Builder setName(String name) {
        this.name = name;
        return this; // Returns the current object
    }

    public Builder setValue(int value) {
        this.value = value;
        return this;
    }
}

// Usage: method chaining
Builder b = new Builder().setName("test").setValue(42);
```

---

## Static vs Instance Members

### Instance Members (the default)

Every object gets its own copy of instance fields, and instance methods operate on a specific object:

```java
public class Counter {
    private int count; // Each Counter object has its own count

    public void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }
}

Counter a = new Counter();
Counter b = new Counter();
a.increment();
a.increment();
b.increment();
System.out.println(a.getCount()); // 2
System.out.println(b.getCount()); // 1 -- separate from a
```

### Static Members (shared across all objects)

Static fields belong to the **class itself**, not to any particular object. Static methods can
be called without creating an object.

```java
public class Counter {
    private int count;                     // Instance field
    private static int totalCounters = 0;  // Static field -- shared by ALL instances

    public Counter() {
        totalCounters++; // Every time we create a Counter, this increments
    }

    public void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }

    // Static method -- called on the class, not an object
    public static int getTotalCounters() {
        return totalCounters;
    }
}

Counter a = new Counter();
Counter b = new Counter();
System.out.println(Counter.getTotalCounters()); // 2 -- called on the class
```

### Key Rules

- Static methods **cannot** access instance fields or call instance methods (there is no `this`).
- Instance methods **can** access static fields and call static methods.
- `main` is static, which is why all methods in Lesson 01 were also static.

---

## Inheritance

Inheritance lets you create a new class based on an existing class. The new class (**subclass**)
inherits all the fields and methods of the existing class (**superclass**) and can add new ones
or override existing ones.

### Basic Inheritance with `extends`

```java
// Superclass (parent)
public class Animal {
    protected String name;

    public Animal(String name) {
        this.name = name;
    }

    public void eat() {
        System.out.println(name + " is eating.");
    }

    public String getName() {
        return name;
    }
}

// Subclass (child)
public class Dog extends Animal {
    private String breed;

    public Dog(String name, String breed) {
        super(name);        // Call the parent constructor
        this.breed = breed;
    }

    public void bark() {
        System.out.println(name + " says: Woof!");
    }

    public String getBreed() {
        return breed;
    }
}
```

A `Dog` has everything an `Animal` has (name, eat(), getName()) plus its own additions
(breed, bark(), getBreed()).

### The `super` Keyword

- **`super(arguments)`** -- calls the parent constructor (must be the first line in the
  subclass constructor)
- **`super.methodName()`** -- calls the parent's version of a method

### Method Overriding with `@Override`

A subclass can **replace** a parent's method with its own version:

```java
public class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }

    @Override  // This annotation is optional but strongly recommended
    public void eat() {
        System.out.println(name + " is eating... delicately.");
    }
}
```

The `@Override` annotation tells the compiler "I intend to override a parent method." If you
misspell the method name or get the parameters wrong, the compiler will catch the error.

### What Gets Inherited?

- **Yes**: public and protected fields/methods
- **No**: private fields/methods (they exist in the object but are not directly accessible)
- **No**: constructors (but you can call them with `super()`)

---

## Abstract Classes

An **abstract class** is a class that cannot be instantiated directly. It serves as a base class
that defines a common structure and forces subclasses to implement certain methods.

```java
// Cannot create an instance of Shape directly
public abstract class Shape {
    private String color;

    public Shape(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    // Abstract method -- no body! Subclasses MUST implement this.
    public abstract double area();

    // Concrete method -- has a body, subclasses inherit it as-is
    public void describe() {
        System.out.println("A " + color + " shape with area " + area());
    }
}

public class Circle extends Shape {
    private double radius;

    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}
```

### When to Use Abstract Classes

- When you want to share code among closely related classes
- When subclasses share fields or non-abstract methods
- When you want to define a template that subclasses must follow

---

## Interfaces

An **interface** defines a contract: a set of methods that implementing classes must provide.
Unlike abstract classes, interfaces cannot have instance fields or constructors (though they
can have default methods and static methods since Java 8).

### Defining an Interface

```java
public interface Drawable {
    void draw();           // Abstract by default -- no body
    double getArea();      // Another abstract method
}
```

### Implementing an Interface

```java
public class Circle implements Drawable {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a circle with radius " + radius);
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
}
```

### A Class Can Implement Multiple Interfaces

This is a key advantage over inheritance (Java only allows single inheritance):

```java
public interface Printable {
    void print();
}

public interface Saveable {
    void save(String filename);
}

// A class can implement as many interfaces as it needs
public class Document implements Printable, Saveable {
    @Override
    public void print() { /* ... */ }

    @Override
    public void save(String filename) { /* ... */ }
}
```

### Default Methods (Java 8+)

Interfaces can provide default implementations:

```java
public interface Greetable {
    String getName();

    // Default method -- implementing classes inherit this but can override it
    default String greet() {
        return "Hello, " + getName() + "!";
    }
}
```

### Interface vs Abstract Class

| Feature | Interface | Abstract Class |
|---------|-----------|---------------|
| Multiple inheritance | Yes (implement many) | No (extend one) |
| Instance fields | No | Yes |
| Constructors | No | Yes |
| Default methods | Yes (Java 8+) | Yes (always) |
| Use when... | Defining a capability | Sharing code among related classes |

---

## Polymorphism

Polymorphism means "many forms." It allows you to **treat different types through a common
interface**. This is one of the most powerful features of OOP.

### Polymorphism Through Inheritance

```java
Animal myAnimal;

myAnimal = new Dog("Buddy", "Golden Retriever");
myAnimal.eat();  // Calls Dog's eat() if overridden, otherwise Animal's eat()

myAnimal = new Cat("Whiskers");
myAnimal.eat();  // Calls Cat's eat() -- same variable, different behavior!
```

### Polymorphism Through Interfaces

```java
Drawable[] shapes = {
    new Circle(5.0),
    new Rectangle(3.0, 4.0),
    new Triangle(3.0, 4.0, 5.0)
};

// Each shape draws itself differently, but we treat them all the same
for (Drawable shape : shapes) {
    shape.draw();
    System.out.println("Area: " + shape.getArea());
}
```

### Why Polymorphism Matters

Without polymorphism, you would need separate code for each type:

```java
// BAD: Without polymorphism
if (shape instanceof Circle) {
    ((Circle) shape).draw();
} else if (shape instanceof Rectangle) {
    ((Rectangle) shape).draw();
}
// This gets worse with every new shape type!
```

With polymorphism, adding a new shape type requires **zero changes** to existing code. You just
create a new class that implements `Drawable`.

---

## The Object Class

Every class in Java implicitly extends `java.lang.Object`. This means every object has these
methods available:

### toString()

Returns a string representation of the object. The default is not very useful:

```java
Dog d = new Dog("Buddy", "Poodle");
System.out.println(d.toString()); // Something like "Dog@1a2b3c" -- not helpful!
```

Override it to provide meaningful output:

```java
@Override
public String toString() {
    return "Dog{name='" + name + "', breed='" + breed + "'}";
}
```

Now `System.out.println(d)` prints `Dog{name='Buddy', breed='Poodle'}`.
(Note: `println` automatically calls `toString()`.)

### equals()

Checks if two objects are "equal." The default uses `==` (reference equality), but you should
override it to compare the actual data:

```java
@Override
public boolean equals(Object obj) {
    // Same reference? Definitely equal.
    if (this == obj) return true;

    // Null or different class? Not equal.
    if (obj == null || getClass() != obj.getClass()) return false;

    // Cast and compare fields
    Dog other = (Dog) obj;
    return name.equals(other.name) && breed.equals(other.breed);
}
```

### hashCode()

If you override `equals()`, you **must** also override `hashCode()`. Objects that are equal
must have the same hash code:

```java
@Override
public int hashCode() {
    int result = name.hashCode();
    result = 31 * result + breed.hashCode();
    return result;
}
```

This becomes important when you use objects as keys in HashMaps (Lesson 03).

---

## Exercises

Each exercise has a starter file with TODO comments. Complete solutions are in `answers/`.

| # | File | Topic | Description |
|---|------|-------|-------------|
| 1 | `Exercise01.java` | BankAccount | Deposit, withdraw, enforce no negative balance |
| 2 | `Exercise02.java` | Inheritance | Shape hierarchy with Circle and Rectangle |
| 3 | `Exercise03.java` | Interfaces | Sortable interface on Student and Employee |
| 4 | `Exercise04.java` | Encapsulation | ImmutablePerson class |
| 5 | `Exercise05.java` | Polymorphism | Animal hierarchy with speak() |
| 6 | `Exercise06.java` | toString/equals | Book class with overridden methods |
| 7 | `Exercise07.java` | Abstract Class | Vehicle hierarchy |
| 8 | `Exercise08.java` | Composition | Library containing Books |

### How to Compile and Run

```bash
javac Exercise01.java
java Exercise01
```

Good luck! OOP is the foundation of all professional Java development.
