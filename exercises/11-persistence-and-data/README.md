# Lesson 11: Persistence & Data

## Why Persistence?

Every program you've written so far loses all its data when it stops running. Variables live in RAM, and RAM is volatile -- it's cleared when the process exits. Persistence means storing data somewhere that survives program restarts: a file, a database, or an external service.

In the real world, almost every application needs persistence. User accounts, transactions, product catalogs, configuration -- all of it needs to survive restarts, crashes, and deployments.

The dominant approach in Java is **relational databases** (PostgreSQL, MySQL, Oracle) accessed through **JDBC** (Java Database Connectivity). This lesson covers the fundamentals.

---

## JDBC Basics

JDBC is Java's standard API for talking to relational databases. It's part of the JDK (in `java.sql`) but requires a database-specific **driver** JAR to connect to an actual database.

### The Core Classes

| Class | Purpose |
|-------|---------|
| `DriverManager` | Creates database connections |
| `Connection` | Represents a session with the database |
| `Statement` | Executes a SQL query |
| `PreparedStatement` | Executes a parameterized SQL query (safe from SQL injection) |
| `ResultSet` | The rows returned by a SELECT query |

### Connecting to a Database

```java
// The JDBC URL tells the driver which database to connect to
String url = "jdbc:h2:mem:testdb";  // H2 in-memory database
String user = "sa";
String password = "";

Connection conn = DriverManager.getConnection(url, user, password);
```

The URL format varies by database:
- H2 (in-memory): `jdbc:h2:mem:testdb`
- PostgreSQL: `jdbc:postgresql://localhost:5432/mydb`
- MySQL: `jdbc:mysql://localhost:3306/mydb`

### Executing SQL

```java
// Creating a table
Statement stmt = conn.createStatement();
stmt.execute("CREATE TABLE users (id INT PRIMARY KEY, name VARCHAR(100), email VARCHAR(200))");

// Inserting data
stmt.execute("INSERT INTO users VALUES (1, 'Alice', 'alice@example.com')");

// Querying data
ResultSet rs = stmt.executeQuery("SELECT * FROM users");
while (rs.next()) {
    int id = rs.getInt("id");
    String name = rs.getString("name");
    String email = rs.getString("email");
    System.out.println(id + ": " + name + " (" + email + ")");
}
```

### ResultSet Navigation

A `ResultSet` starts positioned **before** the first row. You must call `rs.next()` to move to each row. It returns `false` when there are no more rows.

```java
ResultSet rs = stmt.executeQuery("SELECT * FROM users WHERE id = 1");
if (rs.next()) {
    // Found the user
    String name = rs.getString("name");
} else {
    // No user with that ID
}
```

---

## The Importance of PreparedStatement

**Never concatenate user input into SQL strings.** This is the single most important security rule in database programming.

### The Problem: SQL Injection

```java
// DANGEROUS -- SQL injection vulnerability
String userInput = "'; DROP TABLE users; --";
stmt.execute("SELECT * FROM users WHERE name = '" + userInput + "'");
// Executes: SELECT * FROM users WHERE name = ''; DROP TABLE users; --'
// Your users table is now deleted.
```

### The Solution: PreparedStatement

```java
// SAFE -- parameterized query
PreparedStatement ps = conn.prepareStatement("SELECT * FROM users WHERE name = ?");
ps.setString(1, userInput);  // The driver handles escaping
ResultSet rs = ps.executeQuery();
```

The `?` is a parameter placeholder. The JDBC driver ensures the value is properly escaped -- it's impossible to inject SQL through parameters.

**Rules:**
- Always use `PreparedStatement` for any query that includes user input
- Parameters are 1-indexed (first `?` is 1, second is 2, etc.)
- Use the appropriate setter: `setString()`, `setInt()`, `setLong()`, `setTimestamp()`, etc.

### PreparedStatement for Inserts and Updates

```java
PreparedStatement ps = conn.prepareStatement(
    "INSERT INTO users (id, name, email) VALUES (?, ?, ?)"
);
ps.setInt(1, 42);
ps.setString(2, "Bob");
ps.setString(3, "bob@example.com");
int rowsAffected = ps.executeUpdate();  // Returns number of rows inserted
```

---

## Connection Management

### try-with-resources

Database connections, statements, and result sets are all resources that must be closed. Use try-with-resources:

```java
try (Connection conn = DriverManager.getConnection(url, user, password);
     PreparedStatement ps = conn.prepareStatement("SELECT * FROM users WHERE id = ?")) {
    ps.setInt(1, userId);
    try (ResultSet rs = ps.executeQuery()) {
        if (rs.next()) {
            return rs.getString("name");
        }
    }
}
// Connection, PreparedStatement, and ResultSet are all closed automatically
```

**Failing to close connections is a common bug** that causes connection pool exhaustion, database lockups, and mysterious production outages. Always use try-with-resources.

### Connection Pools

In production, you don't create a new connection for every query. Database connections are expensive to establish (TCP handshake, authentication, etc.). Instead, you use a **connection pool** that maintains a set of open connections and lends them out as needed.

Popular connection pools: HikariCP (the standard), Apache DBCP, c3p0.

```java
// Conceptually (using HikariCP)
HikariConfig config = new HikariConfig();
config.setJdbcUrl("jdbc:postgresql://localhost:5432/mydb");
config.setUsername("user");
config.setPassword("password");
config.setMaximumPoolSize(10);  // At most 10 connections

HikariDataSource dataSource = new HikariDataSource(config);

// Get a connection from the pool (fast -- no new TCP connection)
try (Connection conn = dataSource.getConnection()) {
    // Use connection...
}
// Connection is returned to the pool, not actually closed
```

---

## The Repository Pattern

Raw JDBC code scattered throughout your application is unmaintainable. The **Repository pattern** abstracts data access behind an interface:

```java
public interface UserRepository {
    Optional<User> findById(long id);
    List<User> findAll();
    void save(User user);
    void update(User user);
    void deleteById(long id);
}
```

The implementation handles all the JDBC details:

```java
public class JdbcUserRepository implements UserRepository {
    private final Connection connection;

    public JdbcUserRepository(Connection connection) {
        this.connection = connection;
    }

    @Override
    public Optional<User> findById(long id) {
        try (PreparedStatement ps = connection.prepareStatement(
                "SELECT id, name, email FROM users WHERE id = ?")) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new RepositoryException("Failed to find user by id: " + id, e);
        }
    }

    private User mapRow(ResultSet rs) throws SQLException {
        return new User(
            rs.getLong("id"),
            rs.getString("name"),
            rs.getString("email")
        );
    }
}
```

### Why This Pattern Matters

1. **Testability** -- Mock the interface in unit tests, no database needed
2. **Swappability** -- Replace JDBC with JPA, or switch databases, without changing business logic
3. **Single responsibility** -- SQL lives in one place, not scattered across the codebase
4. **Consistency** -- All data access follows the same patterns

---

## Transactions

A **transaction** is a group of operations that either ALL succeed or ALL fail. There's no partial completion.

### ACID Properties

| Property | Meaning |
|----------|---------|
| **Atomicity** | All operations succeed or all are rolled back. No partial state. |
| **Consistency** | The database moves from one valid state to another. Constraints are maintained. |
| **Isolation** | Concurrent transactions don't interfere with each other. |
| **Durability** | Once committed, data survives crashes and power failures. |

### Using Transactions in JDBC

```java
Connection conn = dataSource.getConnection();
conn.setAutoCommit(false);  // Start a transaction

try {
    // Debit account A
    PreparedStatement debit = conn.prepareStatement(
        "UPDATE accounts SET balance = balance - ? WHERE id = ?");
    debit.setBigDecimal(1, amount);
    debit.setLong(2, fromAccountId);
    debit.executeUpdate();

    // Credit account B
    PreparedStatement credit = conn.prepareStatement(
        "UPDATE accounts SET balance = balance + ? WHERE id = ?");
    credit.setBigDecimal(1, amount);
    credit.setLong(2, toAccountId);
    credit.executeUpdate();

    conn.commit();  // Both succeed -- make it permanent
} catch (SQLException e) {
    conn.rollback();  // Something failed -- undo everything
    throw e;
} finally {
    conn.setAutoCommit(true);  // Reset for future use
    conn.close();
}
```

Without a transaction, if the debit succeeds but the credit fails (crash, constraint violation, etc.), money disappears. With a transaction, the rollback undoes the debit -- the database is still consistent.

### Isolation Levels

Isolation levels control how much transactions can "see" each other's uncommitted changes:

| Level | Dirty Reads | Non-Repeatable Reads | Phantom Reads | Performance |
|-------|:-:|:-:|:-:|---|
| READ_UNCOMMITTED | Yes | Yes | Yes | Fastest |
| READ_COMMITTED | No | Yes | Yes | Good (PostgreSQL default) |
| REPEATABLE_READ | No | No | Yes | Moderate (MySQL default) |
| SERIALIZABLE | No | No | No | Slowest |

Most applications use READ_COMMITTED. Higher isolation levels prevent more anomalies but reduce concurrency.

```java
conn.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);
```

---

## ORM Concepts (Hibernate/JPA)

Writing JDBC code by hand is tedious and error-prone. **ORM (Object-Relational Mapping)** frameworks like Hibernate map Java objects to database tables automatically.

### Entity Classes

```java
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "email", unique = true)
    private String email;

    // getters, setters, constructors
}
```

Hibernate reads these annotations and generates SQL:
- `INSERT INTO users (name, email) VALUES (?, ?)` for saving
- `SELECT * FROM users WHERE id = ?` for loading
- `UPDATE users SET name = ?, email = ? WHERE id = ?` for updating

### Session/EntityManager Lifecycle

JPA uses an `EntityManager` (Hibernate calls it `Session`) to manage entities:

```java
EntityManager em = entityManagerFactory.createEntityManager();
em.getTransaction().begin();

User user = new User("Alice", "alice@example.com");
em.persist(user);  // INSERT

user.setName("Alice Smith");  // Hibernate detects the change
em.getTransaction().commit();  // UPDATE is generated automatically

em.close();
```

The EntityManager tracks changes to entities and generates SQL at commit time. This is called **dirty checking**.

### When to Use ORM vs Raw JDBC

| Use ORM (Hibernate/JPA) when... | Use raw JDBC when... |
|---|---|
| Standard CRUD operations | Complex queries with specific SQL needs |
| Rapid development | Maximum performance control |
| Object-rich domain model | Bulk operations (millions of rows) |
| Team familiarity with JPA | Simple projects with few tables |

---

## The DAO Pattern

The DAO (Data Access Object) pattern is similar to the Repository pattern but more database-centric:

```java
public interface UserDao {
    User findById(long id);
    List<User> findByEmail(String email);
    long insert(User user);
    void update(User user);
    void delete(long id);
}
```

The practical difference between Repository and DAO is mostly philosophical:
- **Repository** -- Domain-oriented. Methods return domain objects. Hides the data store entirely.
- **DAO** -- Data-oriented. Methods may expose database concepts (IDs, SQL-like queries).

In modern code, the terms are often used interchangeably.

---

## Type-Safe Identifiers

A subtle but important pattern: wrapping primitive IDs in type-safe wrappers.

### The Problem

```java
void transferMoney(long fromAccountId, long toAccountId, BigDecimal amount);

// Easy to accidentally swap the arguments:
transferMoney(toAccountId, fromAccountId, amount);  // Compiles fine, transfers backwards!
```

Both parameters are `long`, so the compiler can't help you. You can pass any `long` for any `long`.

### The Solution

```java
public record UserId(long value) {}
public record AccountId(long value) {}

void transferMoney(AccountId from, AccountId to, BigDecimal amount);

// Now this doesn't compile:
transferMoney(new UserId(1), new AccountId(2), amount);  // ERROR: UserId != AccountId
```

The compiler enforces that you can't accidentally pass a UserId where an AccountId is expected. This prevents an entire category of bugs.

### Using Type-Safe IDs with Repositories

```java
public interface UserRepository {
    Optional<User> findById(UserId id);
    void save(User user);
}

public interface AccountRepository {
    Optional<Account> findById(AccountId id);
    void save(Account account);
}

// This is now impossible to confuse:
UserId userId = new UserId(42);
AccountId accountId = new AccountId(100);

userRepository.findById(userId);       // Correct
accountRepository.findById(accountId); // Correct
userRepository.findById(accountId);    // COMPILE ERROR
```

---

## Exercises

| Exercise | Topic | File(s) |
|----------|-------|---------|
| 1 | JDBC basics | `Exercise01.java` |
| 2 | PreparedStatement | `Exercise02.java` |
| 3 | Repository pattern | `Exercise03.java` + interfaces |
| 4 | Transactions | `Exercise04.java` |
| 5 | Type-safe IDs | `Exercise05.java` |
| 6 | Generic repository | `Exercise06.java` |

This lesson uses H2, an in-memory database that requires no installation. Just add it as a Maven dependency and go.
