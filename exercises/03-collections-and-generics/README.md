# Lesson 03: Collections & Generics

In Lesson 01 you used arrays -- fixed-size containers. In Lesson 02 you built classes that hold
data. Now you will learn about Java's **Collections Framework**: a rich set of resizable,
feature-packed data structures, along with **Generics**, which make collections type-safe.

---

## Table of Contents

1. [Why Collections Over Arrays?](#why-collections-over-arrays)
2. [List Interface](#list-interface)
3. [Set Interface](#set-interface)
4. [Map Interface](#map-interface)
5. [Iterating Collections](#iterating-collections)
6. [Collections Utility Class](#collections-utility-class)
7. [Generics](#generics)
8. [Writing Generic Classes and Methods](#writing-generic-classes-and-methods)
9. [Type Erasure](#type-erasure)
10. [Comparable vs Comparator](#comparable-vs-comparator)
11. [Exercises](#exercises)

---

## Why Collections Over Arrays?

Arrays are useful but have significant limitations:

| Feature | Arrays | Collections |
|---------|--------|-------------|
| Size | Fixed at creation | Grows/shrinks dynamically |
| Type safety | Yes | Yes (with generics) |
| Contains check | Manual loop | `.contains()` method |
| Remove element | Manual shifting | `.remove()` method |
| Utility methods | `Arrays` class | Rich API on each collection |
| Key-value pairs | Not supported | `Map` interface |
| No duplicates | Not enforced | `Set` interface |

```java
// Array: must know size upfront, no easy add/remove
String[] names = new String[3];
names[0] = "Alice";
// What if you need to add a 4th name? You are stuck.

// ArrayList: grows automatically, rich API
ArrayList<String> names = new ArrayList<>();
names.add("Alice");
names.add("Bob");
names.add("Charlie");
names.add("Diana");  // No problem, it grows!
names.remove("Bob");  // Easy removal
```

### The Collections Hierarchy

```
         Iterable
            |
        Collection
       /    |     \
     List  Set   Queue
      |     |
  ArrayList HashSet
  LinkedList TreeSet
```

And separately:

```
    Map
   / | \
HashMap TreeMap LinkedHashMap
```

---

## List Interface

A `List` is an **ordered collection** that allows duplicates. Elements have an index (0-based),
just like arrays.

### ArrayList

The most commonly used List implementation. Backed by a resizable array.

```java
import java.util.ArrayList;
import java.util.List;

// Good practice: declare as List, instantiate as ArrayList
List<String> fruits = new ArrayList<>();

fruits.add("Apple");         // Add to end
fruits.add("Banana");
fruits.add("Cherry");
fruits.add(1, "Blueberry"); // Insert at index 1

System.out.println(fruits);           // [Apple, Blueberry, Banana, Cherry]
System.out.println(fruits.get(0));    // Apple
System.out.println(fruits.size());    // 4
System.out.println(fruits.contains("Banana")); // true

fruits.remove("Banana");              // Remove by value
fruits.remove(0);                     // Remove by index
fruits.set(0, "Blackberry");          // Replace element at index 0
```

### LinkedList

A doubly-linked list. Better for frequent insertions/removals in the middle, worse for random
access by index.

```java
import java.util.LinkedList;
import java.util.List;

List<String> items = new LinkedList<>();
items.add("First");
items.add("Second");
items.add("Third");
```

### When to Use Each

| Operation | ArrayList | LinkedList |
|-----------|-----------|------------|
| `get(index)` | O(1) -- fast | O(n) -- slow |
| `add(end)` | O(1) amortized | O(1) |
| `add(middle)` | O(n) -- shifting | O(1) -- if you have the node |
| `remove(middle)` | O(n) -- shifting | O(1) -- if you have the node |
| Memory | Less (contiguous array) | More (node pointers) |

**Rule of thumb**: Use `ArrayList` unless you have a specific reason to use `LinkedList`.
ArrayList is faster in almost all real-world scenarios due to CPU cache efficiency.

---

## Set Interface

A `Set` is a collection with **no duplicate elements**. If you try to add a duplicate, it is
silently ignored.

### HashSet

Unordered. Uses hashing for O(1) add/remove/contains. The most common Set implementation.

```java
import java.util.HashSet;
import java.util.Set;

Set<String> colors = new HashSet<>();
colors.add("Red");
colors.add("Green");
colors.add("Blue");
colors.add("Red");    // Duplicate -- ignored!

System.out.println(colors);           // [Red, Green, Blue] (order may vary)
System.out.println(colors.size());    // 3
System.out.println(colors.contains("Green")); // true
```

### TreeSet

Sorted in natural order (or by a custom Comparator). O(log n) operations.

```java
import java.util.TreeSet;
import java.util.Set;

Set<String> sorted = new TreeSet<>();
sorted.add("Cherry");
sorted.add("Apple");
sorted.add("Banana");

System.out.println(sorted); // [Apple, Banana, Cherry] -- always sorted!
```

### LinkedHashSet

Maintains **insertion order** while still preventing duplicates.

```java
import java.util.LinkedHashSet;
import java.util.Set;

Set<String> ordered = new LinkedHashSet<>();
ordered.add("Cherry");
ordered.add("Apple");
ordered.add("Banana");

System.out.println(ordered); // [Cherry, Apple, Banana] -- insertion order
```

---

## Map Interface

A `Map` stores **key-value pairs**. Each key maps to exactly one value. Keys must be unique.

### HashMap

The most common Map implementation. Unordered, O(1) operations.

```java
import java.util.HashMap;
import java.util.Map;

Map<String, Integer> ages = new HashMap<>();
ages.put("Alice", 30);
ages.put("Bob", 25);
ages.put("Charlie", 35);

System.out.println(ages.get("Alice"));        // 30
System.out.println(ages.containsKey("Bob"));  // true
System.out.println(ages.size());              // 3

ages.put("Alice", 31);  // Update: keys are unique, so this replaces the value
System.out.println(ages.get("Alice"));        // 31

ages.remove("Bob");
System.out.println(ages);  // {Alice=31, Charlie=35}
```

### TreeMap

Sorted by keys. O(log n) operations.

```java
import java.util.TreeMap;
import java.util.Map;

Map<String, String> capitals = new TreeMap<>();
capitals.put("USA", "Washington D.C.");
capitals.put("France", "Paris");
capitals.put("Japan", "Tokyo");

System.out.println(capitals);
// {France=Paris, Japan=Tokyo, USA=Washington D.C.} -- sorted by key
```

### LinkedHashMap

Maintains insertion order.

### Iterating Over a Map

```java
Map<String, Integer> scores = new HashMap<>();
scores.put("Alice", 95);
scores.put("Bob", 87);

// Iterate over entries (most common)
for (Map.Entry<String, Integer> entry : scores.entrySet()) {
    System.out.println(entry.getKey() + " = " + entry.getValue());
}

// Iterate over keys only
for (String key : scores.keySet()) {
    System.out.println("Key: " + key);
}

// Iterate over values only
for (int value : scores.values()) {
    System.out.println("Value: " + value);
}
```

---

## Iterating Collections

### for-each Loop (Recommended)

```java
List<String> names = List.of("Alice", "Bob", "Charlie");

for (String name : names) {
    System.out.println(name);
}
```

### Iterator (When You Need to Remove During Iteration)

```java
import java.util.Iterator;

List<String> names = new ArrayList<>(List.of("Alice", "Bob", "Charlie"));

Iterator<String> it = names.iterator();
while (it.hasNext()) {
    String name = it.next();
    if (name.startsWith("B")) {
        it.remove(); // Safe removal during iteration!
    }
}
// names is now [Alice, Charlie]
```

> Warning: Calling `list.remove()` inside a for-each loop throws
> `ConcurrentModificationException`. Use an Iterator instead.

### ListIterator (Bidirectional)

```java
import java.util.ListIterator;

List<String> names = new ArrayList<>(List.of("Alice", "Bob", "Charlie"));

ListIterator<String> lit = names.listIterator();
while (lit.hasNext()) {
    String name = lit.next();
    if (name.equals("Bob")) {
        lit.set("Robert"); // Replace current element
    }
}
// names is now [Alice, Robert, Charlie]
```

---

## Collections Utility Class

The `java.util.Collections` class provides useful static methods:

```java
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

List<Integer> numbers = new ArrayList<>(List.of(3, 1, 4, 1, 5, 9, 2, 6));

// Sort
Collections.sort(numbers);           // [1, 1, 2, 3, 4, 5, 6, 9]

// Reverse
Collections.reverse(numbers);        // [9, 6, 5, 4, 3, 2, 1, 1]

// Shuffle (random order)
Collections.shuffle(numbers);

// Min and Max
int min = Collections.min(numbers);  // 1
int max = Collections.max(numbers);  // 9

// Frequency
int count = Collections.frequency(numbers, 1);  // 2

// Unmodifiable (read-only) view
List<Integer> readOnly = Collections.unmodifiableList(numbers);
// readOnly.add(10); // Throws UnsupportedOperationException!

// Fill all elements with a value
Collections.fill(numbers, 0);        // [0, 0, 0, 0, 0, 0, 0, 0]
```

---

## Generics

Generics allow you to write code that works with **any type** while maintaining **type safety**
at compile time.

### The Problem Without Generics

Before Java 5, collections had no type parameter:

```java
// Old style (raw types) -- DON'T do this
List names = new ArrayList();
names.add("Alice");
names.add(42);  // No error! Any object can go in.

String name = (String) names.get(1); // ClassCastException at runtime!
```

### The Solution: Type Parameters

```java
// With generics -- type-safe
List<String> names = new ArrayList<>();
names.add("Alice");
// names.add(42);  // Compile error! Can only add Strings.

String name = names.get(0); // No cast needed
```

### Generic Classes

You can define your own generic classes:

```java
public class Box<T> {
    private T contents;

    public void put(T item) {
        this.contents = item;
    }

    public T get() {
        return contents;
    }
}

Box<String> stringBox = new Box<>();
stringBox.put("Hello");
String s = stringBox.get();  // No cast needed

Box<Integer> intBox = new Box<>();
intBox.put(42);
int n = intBox.get();
```

### Generic Methods

```java
public static <T> void printArray(T[] array) {
    for (T element : array) {
        System.out.print(element + " ");
    }
    System.out.println();
}

// Works with any type
printArray(new String[]{"Hello", "World"});
printArray(new Integer[]{1, 2, 3});
```

### Bounded Type Parameters

Restrict the type parameter to certain types:

```java
// T must be a Number or a subclass of Number (Integer, Double, etc.)
public static <T extends Number> double sum(List<T> list) {
    double total = 0;
    for (T item : list) {
        total += item.doubleValue(); // Safe because T extends Number
    }
    return total;
}

sum(List.of(1, 2, 3));           // Works: Integer extends Number
sum(List.of(1.5, 2.5));          // Works: Double extends Number
// sum(List.of("a", "b"));       // Compile error: String is not a Number
```

### Wildcards

Wildcards provide flexibility when you don't care about the exact type:

```java
// ? extends Number -- accepts Number or any subclass (upper bound)
public static double sum(List<? extends Number> list) {
    double total = 0;
    for (Number n : list) {
        total += n.doubleValue();
    }
    return total;
}

// ? super Integer -- accepts Integer or any superclass (lower bound)
public static void addNumbers(List<? super Integer> list) {
    list.add(1);
    list.add(2);
}

// ? -- unbounded wildcard, accepts any type
public static void printList(List<?> list) {
    for (Object item : list) {
        System.out.println(item);
    }
}
```

**PECS Rule**: Producer Extends, Consumer Super.
- Use `? extends T` when you only READ from the collection (it produces values).
- Use `? super T` when you only WRITE to the collection (it consumes values).

---

## Writing Generic Classes and Methods

### A Generic Pair Class

```java
public class Pair<A, B> {
    private A first;
    private B second;

    public Pair(A first, B second) {
        this.first = first;
        this.second = second;
    }

    public A getFirst() { return first; }
    public B getSecond() { return second; }

    @Override
    public String toString() {
        return "(" + first + ", " + second + ")";
    }
}

Pair<String, Integer> nameAge = new Pair<>("Alice", 30);
Pair<Double, Double> coordinates = new Pair<>(42.36, -71.06);
```

### Multiple Type Parameters

```java
public class Triple<A, B, C> {
    private A first;
    private B second;
    private C third;
    // ... constructor, getters, etc.
}
```

### Generic Method Example

```java
public static <T extends Comparable<T>> T findMax(List<T> list) {
    if (list.isEmpty()) {
        throw new IllegalArgumentException("List is empty");
    }
    T max = list.get(0);
    for (T item : list) {
        if (item.compareTo(max) > 0) {
            max = item;
        }
    }
    return max;
}
```

---

## Type Erasure

A brief but important concept: Java generics exist **only at compile time**. At runtime, all
generic type information is **erased** and replaced with `Object` (or the bound type).

```java
// What you write:
List<String> names = new ArrayList<>();

// What the JVM sees at runtime:
List names = new ArrayList();  // No <String>!
```

This means:
- You cannot use `instanceof` with generics: `if (list instanceof List<String>)` is not allowed
- You cannot create generic arrays: `new T[10]` is not allowed
- You cannot call `new T()` inside a generic class

Type erasure exists for **backward compatibility** with pre-Java 5 code.

---

## Comparable vs Comparator

Both are used for sorting, but they serve different purposes.

### Comparable (Natural Ordering)

A class implements `Comparable` to define its **natural ordering** -- the default way instances
of that class should be sorted.

```java
public class Student implements Comparable<Student> {
    private String name;
    private double gpa;

    public Student(String name, double gpa) {
        this.name = name;
        this.gpa = gpa;
    }

    // Natural ordering: by GPA (ascending)
    @Override
    public int compareTo(Student other) {
        return Double.compare(this.gpa, other.gpa);
    }
    // Returns: negative if this < other, 0 if equal, positive if this > other
}

List<Student> students = new ArrayList<>();
students.add(new Student("Alice", 3.8));
students.add(new Student("Bob", 3.2));
students.add(new Student("Charlie", 3.9));

Collections.sort(students); // Uses compareTo() -- sorted by GPA ascending
```

### Comparator (Custom Ordering)

A `Comparator` is a separate object that defines an **alternative ordering**. You can create
multiple Comparators for different sort orders.

```java
import java.util.Comparator;

// Sort by name instead of GPA
Comparator<Student> byName = new Comparator<Student>() {
    @Override
    public int compare(Student a, Student b) {
        return a.getName().compareTo(b.getName());
    }
};

Collections.sort(students, byName); // Sorted by name alphabetically

// Or more concisely with a lambda (Java 8+):
Collections.sort(students, (a, b) -> a.getName().compareTo(b.getName()));

// Even more concise:
students.sort(Comparator.comparing(Student::getName));
```

### Comparable vs Comparator Summary

| Aspect | Comparable | Comparator |
|--------|-----------|------------|
| Defined in | The class itself | A separate class/lambda |
| Method | `compareTo(T other)` | `compare(T a, T b)` |
| Orderings | One (natural) | Many (create multiple Comparators) |
| Use when | There is one obvious default ordering | You need multiple sort orders |

---

## Exercises

| # | File | Topic | Description |
|---|------|-------|-------------|
| 1 | `Exercise01.java` | List Basics | Todo list manager using ArrayList |
| 2 | `Exercise02.java` | Set Operations | Union, intersection, difference |
| 3 | `Exercise03.java` | Word Frequency | Count word occurrences with HashMap |
| 4 | `Exercise04.java` | Generic Stack | Implement Stack\<T\> from scratch |
| 5 | `Exercise05.java` | Sorting | Comparable and Comparator |
| 6 | `Exercise06.java` | Map Grouping | Group strings by first letter |
| 7 | `Exercise07.java` | Generic Pair | Pair\<A,B\> class and min/max method |
| 8 | `Exercise08.java` | Phone Book | TreeMap-based contact manager |

### How to Compile and Run

```bash
javac Exercise01.java
java Exercise01
```

Collections and generics are essential tools you will use in virtually every Java program.
Master these, and you are well on your way to writing professional Java code!
