# Lesson 01: Java Fundamentals

Welcome to your first Java lesson! By the end of this lesson, you will understand the building
blocks of every Java program: variables, control flow, methods, arrays, and strings.

---

## Table of Contents

1. [What is Java?](#what-is-java)
2. [Your First Program](#your-first-program)
3. [Variables and Primitive Types](#variables-and-primitive-types)
4. [Operators](#operators)
5. [Control Flow](#control-flow)
6. [Methods](#methods)
7. [Arrays](#arrays)
8. [String Basics](#string-basics)
9. [Exercises](#exercises)

---

## What is Java?

Java is a **general-purpose, object-oriented programming language** created by James Gosling at
Sun Microsystems in 1995. It remains one of the most widely used languages in the world, powering
everything from Android apps to massive enterprise systems.

### How Java Works: Compile Once, Run Anywhere

Most languages fall into one of two camps: **compiled** (like C/C++) or **interpreted** (like
Python). Java takes a hybrid approach:

1. **You write** source code in `.java` files.
2. **The compiler** (`javac`) converts your source code into **bytecode** stored in `.class` files.
   Bytecode is not machine code for any specific processor -- it is an intermediate format.
3. **The Java Virtual Machine (JVM)** reads the bytecode and executes it on whatever operating
   system you are running.

```
YourProgram.java  -->  javac  -->  YourProgram.class  -->  JVM  -->  Runs on any OS
```

Because the JVM exists for Windows, macOS, Linux, and many other platforms, the same `.class` file
runs everywhere. This is Java's famous promise: **"Write Once, Run Anywhere" (WORA)**.

### Key Terminology

| Term | Meaning |
|------|---------|
| **JDK** (Java Development Kit) | The full toolkit: compiler, JVM, libraries, and tools. You need this to *write* Java. |
| **JRE** (Java Runtime Environment) | Just the JVM and libraries. Enough to *run* Java programs, but not compile them. |
| **JVM** (Java Virtual Machine) | The engine that executes Java bytecode. |

---

## Your First Program

Every Java journey starts here:

```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

Save this as `HelloWorld.java`, then compile and run:

```bash
javac HelloWorld.java    # Compiles to HelloWorld.class
java HelloWorld          # Runs the program
```

### Anatomy of the Program

```java
public class HelloWorld {                    // 1. Class declaration
    public static void main(String[] args) { // 2. The main method
        System.out.println("Hello, World!"); // 3. A statement
    }
}
```

1. **`public class HelloWorld`** -- Every Java file contains at least one class. The filename
   *must* match the public class name (so this file must be `HelloWorld.java`).

2. **`public static void main(String[] args)`** -- This is the **entry point** of every Java
   application. When you run `java HelloWorld`, the JVM looks for this exact method signature.
   - `public` -- accessible from anywhere
   - `static` -- belongs to the class itself, not an instance
   - `void` -- returns nothing
   - `String[] args` -- command-line arguments (we will use these later)

3. **`System.out.println(...)`** -- Prints text to the console followed by a newline.
   `System.out.print(...)` does the same without a newline.

---

## Variables and Primitive Types

A **variable** is a named container that holds a value. In Java, every variable has a **type**
that determines what kind of data it can store.

### Declaring and Initializing Variables

```java
int age;          // Declaration (no value yet)
age = 25;         // Assignment

int score = 100;  // Declaration + initialization in one line
```

### Primitive Types

Java has **8 primitive types** -- the simplest building blocks of data:

| Type | Size | Range / Description | Example |
|------|------|---------------------|---------|
| `byte` | 1 byte | -128 to 127 | `byte b = 42;` |
| `short` | 2 bytes | -32,768 to 32,767 | `short s = 1000;` |
| `int` | 4 bytes | -2.1 billion to 2.1 billion | `int x = 42;` |
| `long` | 8 bytes | Very large integers | `long big = 999999999L;` |
| `float` | 4 bytes | Decimal numbers (less precision) | `float f = 3.14f;` |
| `double` | 8 bytes | Decimal numbers (more precision) | `double d = 3.14159;` |
| `boolean` | 1 bit* | `true` or `false` | `boolean done = false;` |
| `char` | 2 bytes | A single Unicode character | `char letter = 'A';` |

> Note: `long` literals need an `L` suffix, `float` literals need an `f` suffix.

### String (Not a Primitive, but Essential)

`String` is a **class** (not a primitive), but it is so fundamental that Java gives it special
treatment:

```java
String name = "Alice";              // String literal (preferred)
String greeting = "Hello, " + name; // Concatenation with +
```

### Type Casting

Sometimes you need to convert between types:

```java
// Widening (automatic) -- no data loss
int myInt = 42;
double myDouble = myInt;  // 42.0

// Narrowing (manual) -- possible data loss, requires cast
double pi = 3.14159;
int rounded = (int) pi;  // 3 (truncated, not rounded!)
```

---

## Operators

### Arithmetic Operators

```java
int a = 10, b = 3;

int sum        = a + b;    // 13
int difference = a - b;    // 7
int product    = a * b;    // 30
int quotient   = a / b;    // 3  (integer division -- truncates!)
int remainder  = a % b;    // 1  (modulo -- the remainder)

// Watch out for integer division:
System.out.println(10 / 3);    // 3   (not 3.333...)
System.out.println(10.0 / 3);  // 3.333...  (one operand is double)
```

### Comparison Operators

These return a `boolean` (`true` or `false`):

```java
int x = 5, y = 10;

x == y   // false  (equal to)
x != y   // true   (not equal to)
x < y    // true   (less than)
x > y    // false  (greater than)
x <= y   // true   (less than or equal to)
x >= y   // false  (greater than or equal to)
```

### Logical Operators

Combine boolean expressions:

```java
boolean a = true, b = false;

a && b   // false  (AND -- both must be true)
a || b   // true   (OR -- at least one must be true)
!a       // false  (NOT -- flips the value)
```

**Short-circuit evaluation**: `&&` stops evaluating if the left side is `false`; `||` stops if
the left side is `true`. This matters when the right side has side effects.

### Assignment Operators

```java
int x = 10;
x += 5;   // x = x + 5  --> 15
x -= 3;   // x = x - 3  --> 12
x *= 2;   // x = x * 2  --> 24
x /= 4;   // x = x / 4  --> 6
x %= 4;   // x = x % 4  --> 2

x++;      // x = x + 1  (postfix increment)
x--;      // x = x - 1  (postfix decrement)
```

---

## Control Flow

### if / else if / else

```java
int temperature = 72;

if (temperature > 90) {
    System.out.println("It's hot!");
} else if (temperature > 60) {
    System.out.println("It's pleasant.");
} else {
    System.out.println("It's cold!");
}
```

### Ternary Operator (Compact if/else)

```java
String status = (age >= 18) ? "adult" : "minor";
```

### switch Statement

```java
int day = 3;

switch (day) {
    case 1:
        System.out.println("Monday");
        break;
    case 2:
        System.out.println("Tuesday");
        break;
    case 3:
        System.out.println("Wednesday");
        break;
    default:
        System.out.println("Other day");
        break;
}
```

> Important: without `break`, execution "falls through" to the next case.

### while Loop

```java
int count = 0;
while (count < 5) {
    System.out.println("Count: " + count);
    count++;
}
```

### do-while Loop

Runs at least once, then checks the condition:

```java
int count = 0;
do {
    System.out.println("Count: " + count);
    count++;
} while (count < 5);
```

### for Loop

```java
for (int i = 0; i < 5; i++) {
    System.out.println("i = " + i);
}
```

The three parts: `initialization; condition; update`.

### for-each Loop (Enhanced for)

Iterates over arrays and collections without an index variable:

```java
String[] fruits = {"apple", "banana", "cherry"};

for (String fruit : fruits) {
    System.out.println(fruit);
}
```

### break and continue

```java
for (int i = 0; i < 10; i++) {
    if (i == 5) break;        // Exit the loop entirely
    if (i % 2 == 0) continue; // Skip the rest of this iteration
    System.out.println(i);    // Prints 1, 3
}
```

---

## Methods

A **method** is a reusable block of code that performs a specific task.

### Defining a Method

```java
public static int add(int a, int b) {
    return a + b;
}
```

Breaking this down:
- `public` -- accessible from anywhere
- `static` -- belongs to the class (more on this in Lesson 02)
- `int` -- the **return type** (what the method gives back)
- `add` -- the **method name**
- `(int a, int b)` -- **parameters** (inputs)
- `return a + b;` -- sends a value back to the caller

### Calling a Method

```java
int result = add(3, 4);  // result = 7
System.out.println(result);
```

### void Methods

When a method does not return a value, use `void`:

```java
public static void greet(String name) {
    System.out.println("Hello, " + name + "!");
    // No return statement needed (though you can use "return;" to exit early)
}
```

### Method Overloading

Java allows multiple methods with the **same name** but **different parameter lists**:

```java
public static int add(int a, int b) {
    return a + b;
}

public static double add(double a, double b) {
    return a + b;
}
```

Java determines which method to call based on the argument types.

---

## Arrays

An **array** is a fixed-size container that holds multiple values of the same type.

### Declaring and Creating Arrays

```java
// Method 1: Declare size, then fill
int[] numbers = new int[5];       // Creates array of 5 ints (all 0)
numbers[0] = 10;
numbers[1] = 20;

// Method 2: Initialize with values
int[] scores = {95, 87, 73, 100, 62};

// Method 3: Explicit new with values
String[] names = new String[]{"Alice", "Bob", "Charlie"};
```

### Accessing Elements

Arrays are **zero-indexed** (the first element is at index 0):

```java
int[] scores = {95, 87, 73, 100, 62};

System.out.println(scores[0]);     // 95 (first element)
System.out.println(scores[4]);     // 62 (last element)
System.out.println(scores.length); // 5  (number of elements)
// scores[5] would throw ArrayIndexOutOfBoundsException!
```

### Iterating Over Arrays

```java
int[] scores = {95, 87, 73, 100, 62};

// Classic for loop (when you need the index)
for (int i = 0; i < scores.length; i++) {
    System.out.println("Index " + i + ": " + scores[i]);
}

// For-each loop (cleaner when you just need the values)
for (int score : scores) {
    System.out.println("Score: " + score);
}
```

### Common Pitfall: Arrays Are Fixed Size

Once created, an array cannot grow or shrink. If you need a resizable collection, you will learn
about `ArrayList` in Lesson 03.

---

## String Basics

Strings in Java are **objects**, not primitives. They are also **immutable** -- once created, a
String cannot be changed. Any method that appears to modify a String actually returns a new one.

### Creating Strings

```java
String s1 = "Hello";                  // String literal (preferred)
String s2 = new String("Hello");      // Explicit object creation (usually unnecessary)
```

### Concatenation

```java
String first = "Hello";
String second = "World";
String combined = first + ", " + second + "!";  // "Hello, World!"

// You can also concatenate other types:
int age = 25;
String message = "I am " + age + " years old."; // "I am 25 years old."
```

### Common String Methods

```java
String text = "Hello, World!";

text.length()                       // 13
text.charAt(0)                      // 'H'
text.charAt(7)                      // 'W'
text.substring(0, 5)                // "Hello"      (from index 0 up to but not including 5)
text.substring(7)                   // "World!"     (from index 7 to end)
text.toLowerCase()                  // "hello, world!"
text.toUpperCase()                  // "HELLO, WORLD!"
text.trim()                         // Removes leading/trailing whitespace
text.contains("World")              // true
text.indexOf("World")               // 7
text.replace("World", "Java")       // "Hello, Java!"
text.startsWith("Hello")            // true
text.endsWith("!")                   // true
text.isEmpty()                      // false
```

### equals() vs == (Critical!)

This is one of the most common beginner mistakes in Java:

```java
String a = "Hello";
String b = "Hello";
String c = new String("Hello");

// == compares REFERENCES (are they the same object in memory?)
System.out.println(a == b);       // true  (Java reuses literal strings)
System.out.println(a == c);       // false (c is a different object!)

// .equals() compares VALUES (do they contain the same characters?)
System.out.println(a.equals(b));  // true
System.out.println(a.equals(c));  // true  <-- This is what you almost always want!
```

**Rule of thumb**: Always use `.equals()` to compare Strings (and objects in general). Use `==`
only for primitives.

---

## Exercises

Now it is time to practice! Each exercise has a starter file with TODO comments telling you what
to implement. Complete solutions are in the `answers/` directory, but try to solve each one on
your own first.

| # | File | Topic | Description |
|---|------|-------|-------------|
| 1 | `Exercise01.java` | Variables & Output | Declare variables of each primitive type and print them |
| 2 | `Exercise02.java` | Temperature Converter | Convert Fahrenheit to Celsius using methods |
| 3 | `Exercise03.java` | FizzBuzz | The classic FizzBuzz problem for numbers 1-100 |
| 4 | `Exercise04.java` | Array Statistics | Find the min, max, and average of an array |
| 5 | `Exercise05.java` | String Reversal | Reverse a string without StringBuilder.reverse() |
| 6 | `Exercise06.java` | Grade Calculator | Convert a numeric score to a letter grade |
| 7 | `Exercise07.java` | Palindrome Checker | Check if a string reads the same forwards and backwards |
| 8 | `Exercise08.java` | Number Guessing Game | A "higher/lower" guessing game with user input |

### How to Compile and Run

```bash
# Compile a single exercise
javac Exercise01.java

# Run it
java Exercise01

# Compile and run an answer
javac answers/Exercise01.java
java -cp answers Exercise01
```

Good luck, and remember: the best way to learn programming is by writing code!
