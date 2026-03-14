# Lesson 06: Concurrency in Java

## Introduction

Modern computers have multiple CPU cores, and modern applications need to handle many tasks
simultaneously -- serving web requests, processing data pipelines, keeping UIs responsive.
Concurrency is about structuring your program to handle multiple tasks that can overlap in
time, while parallelism is about actually executing them simultaneously on multiple cores.

Java has had concurrency support since its earliest days with threads and synchronization.
Over the years, the platform has evolved from low-level thread management to high-level
abstractions like `ExecutorService` and `CompletableFuture`. This lesson takes you through
the full spectrum.

**A warning**: Concurrent programming is one of the hardest areas in software engineering.
Bugs can be intermittent, hard to reproduce, and nearly impossible to debug with traditional
tools. The key to writing correct concurrent code is understanding the fundamentals deeply
and using the highest-level abstractions available.

---

## Why Concurrency?

### Multi-Core CPUs

Modern processors have 4, 8, 16, or more cores. A single-threaded program uses only one
core, leaving the rest idle. Concurrency lets you use all available cores.

### Responsive Applications

Without concurrency, a GUI application freezes while performing a long computation or
network request. By running these operations on background threads, the UI stays responsive.

### Throughput

A web server handling thousands of requests needs concurrency. If each request blocks while
waiting for a database query, a single-threaded server can only handle one request at a time.
With concurrency, it can handle many.

---

## Threads

A **thread** is the smallest unit of execution that the operating system can schedule.
Every Java program starts with at least one thread (the main thread).

### Creating Threads

There are two basic approaches:

```java
// Approach 1: Extend Thread
class MyThread extends Thread {
    @Override
    public void run() {
        System.out.println("Running in: " + Thread.currentThread().getName());
    }
}

MyThread t = new MyThread();
t.start(); // start(), not run()!

// Approach 2: Implement Runnable (preferred)
Runnable task = () -> System.out.println("Running in: " + Thread.currentThread().getName());
Thread t = new Thread(task);
t.start();
```

**Important**: Call `start()`, not `run()`. Calling `run()` directly executes the code on
the current thread -- it doesn't create a new thread.

### Thread Lifecycle

A thread goes through these states:

```
NEW ──> RUNNABLE ──> RUNNING ──> TERMINATED
             │          │
             │          ├──> BLOCKED (waiting for a lock)
             │          ├──> WAITING (wait(), join())
             │          └──> TIMED_WAITING (sleep(), wait(timeout))
             │                  │
             └──────────────────┘
```

### Basic Thread Operations

```java
// Sleep: pause the current thread
Thread.sleep(1000); // Sleep for 1 second (throws InterruptedException)

// Join: wait for another thread to finish
Thread worker = new Thread(() -> doWork());
worker.start();
worker.join(); // Block until worker finishes

// Yield: suggest that the scheduler give other threads a turn
Thread.yield(); // Hint only, not guaranteed

// Interrupt: request that a thread stop
worker.interrupt(); // Sets the interrupt flag
// The thread must check Thread.interrupted() or catch InterruptedException
```

---

## Thread Safety

When multiple threads access shared data, things can go wrong in subtle ways.

### Race Conditions

A **race condition** occurs when the behavior of a program depends on the relative timing
of events in different threads.

```java
// UNSAFE: Race condition on shared counter
class UnsafeCounter {
    private int count = 0;

    public void increment() {
        count++; // This is NOT atomic! It's actually: read -> add 1 -> write
    }

    public int getCount() {
        return count;
    }
}
```

If two threads call `increment()` simultaneously, they might both read `count` as 5,
both add 1 to get 6, and both write 6. The counter went from 5 to 6 instead of 5 to 7.
An increment was lost.

### Critical Sections

A **critical section** is a block of code that accesses shared data and must not be executed
by more than one thread at a time.

---

## Synchronization

Java provides several mechanisms to protect critical sections.

### The synchronized Keyword

```java
// Synchronized method: locks on "this"
class SafeCounter {
    private int count = 0;

    public synchronized void increment() {
        count++;
    }

    public synchronized int getCount() {
        return count;
    }
}

// Synchronized block: locks on a specific object
class BetterCounter {
    private int count = 0;
    private final Object lock = new Object();

    public void increment() {
        synchronized (lock) {
            count++;
        }
    }
}
```

When a thread enters a `synchronized` block, it acquires the lock. Other threads attempting
to enter a block synchronized on the same lock will wait (block) until the lock is released.

### volatile

The `volatile` keyword ensures that reads and writes to a variable are visible across threads.
Without `volatile`, each thread might cache the variable and never see updates from other threads.

```java
// Without volatile, the loop might never terminate
private volatile boolean running = true;

public void run() {
    while (running) {  // Reads the actual value, not a cached copy
        doWork();
    }
}

public void stop() {
    running = false;   // Visible to the thread running the loop
}
```

**Important**: `volatile` guarantees visibility but NOT atomicity. It's not enough for
`count++` because that's a read-modify-write operation.

### Locks (java.util.concurrent.locks)

For more control than `synchronized`, use explicit `Lock` objects:

```java
import java.util.concurrent.locks.ReentrantLock;

class LockedCounter {
    private int count = 0;
    private final ReentrantLock lock = new ReentrantLock();

    public void increment() {
        lock.lock();
        try {
            count++;
        } finally {
            lock.unlock(); // ALWAYS unlock in finally!
        }
    }
}
```

Advantages of explicit locks:
- `tryLock()`: attempt to acquire without blocking
- `lockInterruptibly()`: can be interrupted while waiting
- `ReadWriteLock`: allows multiple concurrent readers

---

## Common Concurrency Problems

### Deadlock

Two or more threads each waiting for a lock that another thread holds. Nobody can proceed.

```java
// Thread 1: locks A, then tries to lock B
// Thread 2: locks B, then tries to lock A
// Both threads wait forever!

Object lockA = new Object();
Object lockB = new Object();

// Thread 1
synchronized (lockA) {
    Thread.sleep(100); // Give Thread 2 time to lock B
    synchronized (lockB) { /* ... */ } // DEADLOCK: Thread 2 holds lockB
}

// Thread 2
synchronized (lockB) {
    Thread.sleep(100);
    synchronized (lockA) { /* ... */ } // DEADLOCK: Thread 1 holds lockA
}
```

**Prevention**: Always acquire locks in the same order across all threads.

### Livelock

Threads are not blocked, but they keep changing state in response to each other without
making progress. Like two people in a hallway who keep stepping aside in the same direction.

### Starvation

A thread can never acquire the resources it needs because other threads keep taking them first.

---

## java.util.concurrent

Java's `java.util.concurrent` package provides high-level concurrency utilities that are
safer and more powerful than raw threads and synchronization.

### ExecutorService

Instead of creating threads directly, use an `ExecutorService` to manage a pool of threads:

```java
import java.util.concurrent.*;

// Create a thread pool with 4 threads
ExecutorService executor = Executors.newFixedThreadPool(4);

// Submit tasks
executor.submit(() -> System.out.println("Task 1"));
executor.submit(() -> System.out.println("Task 2"));

// Submit a task that returns a result
Future<String> future = executor.submit(() -> {
    Thread.sleep(1000);
    return "Result from background task";
});

// Get the result (blocks until ready)
String result = future.get();

// Shut down the executor when done
executor.shutdown();
executor.awaitTermination(5, TimeUnit.SECONDS);
```

### Callable and Future

`Callable` is like `Runnable` but can return a value and throw exceptions.
`Future` represents a result that will be available in the future.

```java
Callable<Integer> expensiveTask = () -> {
    Thread.sleep(2000);
    return 42;
};

Future<Integer> future = executor.submit(expensiveTask);

// Check if done without blocking
if (future.isDone()) {
    System.out.println("Result: " + future.get());
}

// Block with timeout
try {
    Integer result = future.get(3, TimeUnit.SECONDS);
} catch (TimeoutException e) {
    future.cancel(true); // Cancel if too slow
}
```

---

## Concurrent Collections

Standard collections (ArrayList, HashMap) are NOT thread-safe. The `java.util.concurrent`
package provides thread-safe alternatives.

### ConcurrentHashMap

```java
ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();

// Thread-safe operations
map.put("key", 1);
map.putIfAbsent("key", 2);  // Only puts if key doesn't exist
map.compute("key", (k, v) -> v == null ? 1 : v + 1);  // Atomic update
map.merge("key", 1, Integer::sum);  // Atomic merge
```

### CopyOnWriteArrayList

Thread-safe list that creates a copy on every modification. Efficient when reads vastly
outnumber writes.

```java
CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<>();
list.add("item");
// Safe to iterate even while other threads modify the list
for (String item : list) {
    System.out.println(item);
}
```

### BlockingQueue

A queue that blocks on `take()` when empty and on `put()` when full. Perfect for
producer-consumer patterns.

```java
BlockingQueue<String> queue = new LinkedBlockingQueue<>(10); // Capacity 10

// Producer
queue.put("item"); // Blocks if queue is full

// Consumer
String item = queue.take(); // Blocks if queue is empty
```

---

## CompletableFuture

`CompletableFuture` is Java's most powerful tool for async programming. It lets you chain
async operations, combine results, and handle errors in a functional style.

### Creating CompletableFutures

```java
// Run async with no return value
CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
    System.out.println("Running async");
});

// Run async with a return value
CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
    return "Hello from async";
});
```

### Chaining Operations

```java
CompletableFuture<String> future = CompletableFuture
    .supplyAsync(() -> fetchUserName(userId))       // async: get user name
    .thenApply(name -> "Hello, " + name)            // sync: transform result
    .thenApply(String::toUpperCase);                 // sync: transform again

String result = future.get(); // "HELLO, ALICE"
```

### Combining Futures

```java
CompletableFuture<String> userFuture = CompletableFuture.supplyAsync(() -> fetchUser());
CompletableFuture<String> orderFuture = CompletableFuture.supplyAsync(() -> fetchOrders());

// Combine two futures
CompletableFuture<String> combined = userFuture.thenCombine(orderFuture,
    (user, orders) -> user + " has orders: " + orders);

// Wait for all futures
CompletableFuture<Void> allDone = CompletableFuture.allOf(userFuture, orderFuture);

// Wait for any future
CompletableFuture<Object> anyDone = CompletableFuture.anyOf(userFuture, orderFuture);
```

### Error Handling

```java
CompletableFuture<String> future = CompletableFuture
    .supplyAsync(() -> riskyOperation())
    .exceptionally(ex -> {
        System.err.println("Failed: " + ex.getMessage());
        return "default value";
    });

// Or use handle() for both success and failure
CompletableFuture<String> handled = CompletableFuture
    .supplyAsync(() -> riskyOperation())
    .handle((result, ex) -> {
        if (ex != null) return "Error: " + ex.getMessage();
        return "Success: " + result;
    });
```

---

## Thread Pools and Why They Matter

Creating a new thread for every task is expensive. Thread pools maintain a set of reusable
threads.

```java
// Fixed pool: exactly N threads
ExecutorService fixed = Executors.newFixedThreadPool(4);

// Cached pool: creates threads as needed, reuses idle ones
ExecutorService cached = Executors.newCachedThreadPool();

// Single thread: guarantees sequential execution
ExecutorService single = Executors.newSingleThreadExecutor();

// Scheduled: for delayed or periodic tasks
ScheduledExecutorService scheduled = Executors.newScheduledThreadPool(2);
scheduled.scheduleAtFixedRate(() -> System.out.println("tick"),
    0, 1, TimeUnit.SECONDS);
```

**Choosing pool size**: A common guideline is:
- CPU-bound tasks: pool size = number of CPU cores
- I/O-bound tasks: pool size = number of cores * (1 + wait time / compute time)

---

## Atomic Operations

The `java.util.concurrent.atomic` package provides lock-free, thread-safe operations on
single variables.

### AtomicInteger

```java
AtomicInteger counter = new AtomicInteger(0);

counter.incrementAndGet();     // Atomic ++counter
counter.getAndIncrement();     // Atomic counter++
counter.addAndGet(5);          // Atomic counter += 5
counter.compareAndSet(5, 10);  // If counter == 5, set to 10 (CAS)
counter.updateAndGet(x -> x * 2); // Atomic counter *= 2
```

### Compare-And-Swap (CAS)

CAS is the fundamental operation behind atomic variables. It says: "If the current value
is X, change it to Y. Otherwise, do nothing and tell me it failed."

```java
// CAS loop pattern
AtomicInteger value = new AtomicInteger(0);
int expected, updated;
do {
    expected = value.get();
    updated = expected + 1;
} while (!value.compareAndSet(expected, updated));
```

This is more efficient than locking because it doesn't block other threads. If there's
contention, threads retry instead of waiting.

### AtomicReference

For atomic operations on object references:

```java
AtomicReference<String> ref = new AtomicReference<>("initial");
ref.compareAndSet("initial", "updated");
ref.updateAndGet(s -> s.toUpperCase());
```

---

## Best Practices

### 1. Minimize Shared State

The less state threads share, the fewer synchronization problems you'll have.

```java
// BAD: Shared mutable state
class SharedState {
    private List<String> results = new ArrayList<>(); // Shared and mutable!
    public void addResult(String result) {
        synchronized (results) { results.add(result); }
    }
}

// BETTER: Each thread works independently, combine at the end
List<Future<String>> futures = tasks.stream()
    .map(task -> executor.submit(task))
    .collect(Collectors.toList());
List<String> results = futures.stream()
    .map(f -> { try { return f.get(); } catch (Exception e) { throw new RuntimeException(e); } })
    .collect(Collectors.toList());
```

### 2. Prefer Immutability

Immutable objects are inherently thread-safe. No synchronization needed.

```java
// Immutable class: automatically thread-safe
public final class Point {
    private final int x;
    private final int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() { return x; }
    public int getY() { return y; }
}
```

### 3. Use Higher-Level Abstractions

Prefer `ExecutorService` over raw `Thread`. Prefer `CompletableFuture` over manual
callback management. Prefer `ConcurrentHashMap` over `synchronized HashMap`.

### 4. Always Handle InterruptedException Properly

```java
// BAD: Swallowing the interrupt
try {
    Thread.sleep(1000);
} catch (InterruptedException e) {
    // Don't just ignore it!
}

// GOOD: Restore the interrupt flag
try {
    Thread.sleep(1000);
} catch (InterruptedException e) {
    Thread.currentThread().interrupt(); // Restore the flag
    throw new RuntimeException("Interrupted", e);
}
```

### 5. Always Shut Down ExecutorServices

```java
ExecutorService executor = Executors.newFixedThreadPool(4);
try {
    // Submit tasks...
} finally {
    executor.shutdown();
    if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
        executor.shutdownNow();
    }
}
```

---

## Exercises

| Exercise | Topic | Description |
|----------|-------|-------------|
| 01 | Thread basics | Interleaved messages from two threads |
| 02 | Race conditions | Demonstrate and fix a shared counter race condition |
| 03 | Producer-consumer | BlockingQueue with multiple producers and consumers |
| 04 | ExecutorService | Parallel task processing with a thread pool |
| 05 | CompletableFuture | Chained async operations with error handling |
| 06 | Thread-safe cache | ConcurrentHashMap cache with expiration |

Start with the starter files, implement the TODOs, then check your work against the
files in the `answers/` directory.
