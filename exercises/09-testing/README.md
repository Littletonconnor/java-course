# Lesson 09: Testing

## Why Test?

Testing is not optional in professional software development. Here's why:

1. **Confidence**: Tests let you change code without fear. Refactor aggressively, knowing tests will catch regressions.
2. **Documentation**: Tests show how code is intended to be used. They're living documentation that never goes stale.
3. **Regression Prevention**: Once a bug is found and a test is written for it, that bug can never silently return.
4. **Design Feedback**: Code that's hard to test is usually poorly designed. Testing forces you to write decoupled, modular code.
5. **Speed**: Running a test suite takes seconds. Manual testing takes minutes to hours. Over a project's lifetime, automated tests save enormous amounts of time.

---

## The Testing Pyramid

```
        /  E2E   \        Few, slow, expensive
       /----------\
      / Integration \      Some, moderate speed
     /--------------\
    /   Unit Tests    \    Many, fast, cheap
   /------------------\
```

### Unit Tests (Base of the Pyramid)
- Test a single class or method in isolation
- Dependencies are mocked or faked
- Run in milliseconds
- Should make up the majority of your tests (~70%)

### Integration Tests (Middle)
- Test how multiple components work together
- May use real databases, file systems, or network calls
- Run in seconds
- Catch issues that unit tests miss (~20%)

### End-to-End Tests (Top)
- Test the entire system from user's perspective
- Slow, brittle, and expensive to maintain
- Use sparingly for critical user flows (~10%)

---

## JUnit 5 Basics

JUnit 5 (also called JUnit Jupiter) is the standard testing framework for Java.

### Dependencies

```xml
<!-- Maven -->
<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter</artifactId>
    <version>5.10.2</version>
    <scope>test</scope>
</dependency>
```

### Core Annotations

```java
import org.junit.jupiter.api.*;

class CalculatorTest {

    private Calculator calculator;

    @BeforeAll
    static void setUpAll() {
        // Runs ONCE before all tests in this class
        // Must be static
        System.out.println("Starting calculator tests");
    }

    @BeforeEach
    void setUp() {
        // Runs before EACH test method
        calculator = new Calculator();
    }

    @Test
    void testAddition() {
        assertEquals(4, calculator.add(2, 2));
    }

    @Test
    @DisplayName("Division by zero should throw ArithmeticException")
    void testDivisionByZero() {
        assertThrows(ArithmeticException.class, () -> calculator.divide(1, 0));
    }

    @AfterEach
    void tearDown() {
        // Runs after EACH test method
        // Clean up resources
    }

    @AfterAll
    static void tearDownAll() {
        // Runs ONCE after all tests in this class
        System.out.println("Finished calculator tests");
    }
}
```

### Assertions

```java
import static org.junit.jupiter.api.Assertions.*;

// Basic assertions
assertEquals(expected, actual);
assertEquals(expected, actual, "Custom failure message");
assertNotEquals(unexpected, actual);

// Boolean assertions
assertTrue(condition);
assertFalse(condition);

// Null assertions
assertNull(value);
assertNotNull(value);

// Same reference
assertSame(expected, actual);

// Exception assertions
Exception ex = assertThrows(IllegalArgumentException.class, () -> {
    service.process(null);
});
assertEquals("Input cannot be null", ex.getMessage());

// Grouped assertions - runs ALL assertions even if some fail
assertAll("User validation",
    () -> assertEquals("Alice", user.getName()),
    () -> assertEquals("alice@example.com", user.getEmail()),
    () -> assertTrue(user.isActive())
);

// Timeout assertions
assertTimeout(Duration.ofSeconds(2), () -> {
    slowService.process();
});
```

### @DisplayName for Readable Test Names

```java
@DisplayName("User Registration Service")
class UserRegistrationTest {

    @Test
    @DisplayName("should create user with valid email")
    void createUserWithValidEmail() { ... }

    @Test
    @DisplayName("should reject duplicate email addresses")
    void rejectDuplicateEmail() { ... }
}
```

### @Nested for Grouping Related Tests

```java
@DisplayName("Shopping Cart")
class ShoppingCartTest {

    @Nested
    @DisplayName("when empty")
    class WhenEmpty {
        @Test
        void totalShouldBeZero() { ... }

        @Test
        void shouldHaveNoItems() { ... }
    }

    @Nested
    @DisplayName("after adding items")
    class AfterAddingItems {
        @BeforeEach
        void addItems() {
            cart.add(new Item("Widget", 9.99));
        }

        @Test
        void shouldContainAddedItem() { ... }

        @Test
        void totalShouldReflectItems() { ... }
    }
}
```

### @ParameterizedTest

Run the same test with different inputs:

```java
// With @ValueSource - simple values
@ParameterizedTest
@ValueSource(strings = {"racecar", "madam", "level"})
void shouldDetectPalindromes(String word) {
    assertTrue(StringUtils.isPalindrome(word));
}

// With @CsvSource - multiple parameters
@ParameterizedTest
@CsvSource({
    "1, 1, 2",
    "2, 3, 5",
    "10, -5, 5"
})
void shouldAddNumbers(int a, int b, int expected) {
    assertEquals(expected, calculator.add(a, b));
}

// With @MethodSource - complex objects
@ParameterizedTest
@MethodSource("providePasswords")
void shouldValidatePasswords(String password, boolean expected) {
    assertEquals(expected, validator.isValid(password));
}

static Stream<Arguments> providePasswords() {
    return Stream.of(
        Arguments.of("short", false),
        Arguments.of("ValidPass123!", true),
        Arguments.of("nouppercase1!", false)
    );
}
```

---

## Arrange-Act-Assert Pattern

Every test should follow this structure:

```java
@Test
void shouldApplyDiscountToTotal() {
    // Arrange - set up the test scenario
    ShoppingCart cart = new ShoppingCart();
    cart.addItem(new Item("Widget", 100.00));
    Discount discount = new PercentageDiscount(10);

    // Act - perform the action being tested
    cart.applyDiscount(discount);

    // Assert - verify the result
    assertEquals(90.00, cart.getTotal(), 0.01);
}
```

**Why this matters:**
- Makes tests predictable and readable
- Separates setup from verification
- Each section has a clear purpose
- Easy to identify what's being tested

---

## Test Naming Conventions

Good test names describe the scenario and expected outcome:

```java
// Pattern: should_ExpectedBehavior_When_Condition
void should_ReturnEmpty_When_ListIsNull() { ... }
void should_ThrowException_When_AmountIsNegative() { ... }
void should_SendEmail_When_OrderIsPlaced() { ... }

// Pattern: methodName_condition_expectedResult
void calculateTotal_withDiscount_returnsReducedPrice() { ... }
void findUser_withInvalidId_throwsNotFoundException() { ... }

// With @DisplayName, use natural language
@DisplayName("returns empty list when no users match the query")
void returnsEmptyListWhenNoMatch() { ... }
```

---

## Mocking with Mockito

Mockito is the most popular mocking framework for Java. It lets you create fake objects that simulate dependencies.

### Dependencies

```xml
<dependency>
    <groupId>org.mockito</groupId>
    <artifactId>mockito-core</artifactId>
    <version>5.11.0</version>
    <scope>test</scope>
</dependency>
<dependency>
    <groupId>org.mockito</groupId>
    <artifactId>mockito-junit-jupiter</artifactId>
    <version>5.11.0</version>
    <scope>test</scope>
</dependency>
```

### Basic Mocking

```java
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private InventoryService inventory;

    @Mock
    private PaymentService payment;

    @InjectMocks
    private OrderService orderService;

    @Test
    void shouldProcessOrder() {
        // Arrange - define mock behavior
        when(inventory.isInStock("WIDGET-1")).thenReturn(true);
        when(payment.charge(anyDouble())).thenReturn(true);

        // Act
        boolean result = orderService.placeOrder("WIDGET-1", 29.99);

        // Assert
        assertTrue(result);
        verify(inventory).isInStock("WIDGET-1");          // Was this called?
        verify(payment).charge(29.99);                     // Was this called with this arg?
        verify(inventory, never()).restock(anyString());    // Was this NOT called?
    }
}
```

### Argument Matchers

```java
// Match any value of a type
when(service.find(anyString())).thenReturn(user);
when(service.calculate(anyInt(), anyDouble())).thenReturn(42.0);

// Match specific value
when(service.find(eq("alice"))).thenReturn(alice);

// Custom matcher
when(service.process(argThat(order -> order.getTotal() > 100)))
    .thenReturn(ProcessResult.APPROVED);

// Verify with matchers
verify(emailService).send(eq("alice@example.com"), anyString(), contains("confirmed"));
```

### Spy vs. Mock

```java
// Mock: completely fake object, all methods return defaults
List<String> mockList = mock(List.class);
mockList.add("hello");              // Does nothing
assertEquals(0, mockList.size());   // Returns 0 (default)

// Spy: real object with selective overrides
List<String> spyList = spy(new ArrayList<>());
spyList.add("hello");              // Actually adds to the list
assertEquals(1, spyList.size());   // Returns 1 (real behavior)
when(spyList.size()).thenReturn(99); // Override just this method
assertEquals(99, spyList.size());   // Returns 99 (overridden)
```

**When to use Spy**: When you want mostly real behavior but need to override specific methods. Less common than mocks -- use sparingly.

---

## What to Test and What Not to Test

### DO Test:
- **Business logic**: The core of your application
- **Edge cases**: Null inputs, empty collections, boundary values
- **Error handling**: Exceptions, error messages, recovery paths
- **Public API**: Methods that other code depends on
- **Complex algorithms**: Sorting, calculations, state machines

### DON'T Test:
- **Getters and setters**: Trivial code with no logic
- **Framework code**: Don't test that Spring or JUnit works
- **Private methods directly**: Test them through public methods
- **Third-party libraries**: Test YOUR code that uses them, not the library itself
- **Constructors that just assign fields**: No logic to verify

---

## Test-Driven Development (TDD)

TDD is a development practice where you write the test BEFORE writing the code.

### The Red-Green-Refactor Cycle

1. **Red**: Write a failing test for the feature you want to add
2. **Green**: Write the minimum code to make the test pass
3. **Refactor**: Clean up the code while keeping tests green

```java
// Step 1: RED - Write the test first
@Test
void shouldConvertIToOne() {
    RomanNumeralConverter converter = new RomanNumeralConverter();
    assertEquals(1, converter.toArabic("I"));
}
// This fails because RomanNumeralConverter doesn't exist yet

// Step 2: GREEN - Write minimum code to pass
public class RomanNumeralConverter {
    public int toArabic(String roman) {
        return 1;  // Simplest thing that works
    }
}

// Step 3: Write next test, repeat
@Test
void shouldConvertIIToTwo() {
    assertEquals(2, converter.toArabic("II"));
}
// Now we need to generalize...
```

### Benefits of TDD:
- Forces you to think about design before implementation
- Produces code with high test coverage by default
- Results in smaller, more focused methods
- Provides a safety net for refactoring
- Creates living documentation of requirements

### TDD is a Skill:
It feels awkward at first. Start with simple problems (like Roman numerals, string calculators) before applying it to complex business logic.

---

## Code Coverage

Code coverage measures what percentage of your code is executed by tests.

### Types of Coverage:
- **Line coverage**: Were all lines executed?
- **Branch coverage**: Were all if/else branches taken?
- **Method coverage**: Were all methods called?
- **Condition coverage**: Were all boolean sub-expressions evaluated both ways?

### What Good Coverage Looks Like:
- **80%+ line coverage** is a reasonable target for most projects
- **100% coverage does NOT mean bug-free code** -- it just means every line ran
- Coverage misses: logical errors, missing test cases, integration issues

### Coverage Limitations:
```java
// 100% coverage but doesn't test the interesting case
@Test
void testDivide() {
    assertEquals(2.0, calculator.divide(4, 2)); // Line covered!
    // But what about divide(1, 0)? Coverage doesn't tell you.
}
```

**Use coverage as a guide, not a goal.** Low coverage indicates under-testing. High coverage doesn't guarantee quality.

---

## Testing Anti-Patterns

### Testing Implementation, Not Behavior
```java
// BAD - tests HOW it works (fragile)
@Test
void testSort() {
    verify(list).swap(0, 1);  // Breaks if algorithm changes
    verify(list).swap(1, 2);
}

// GOOD - tests WHAT it does (resilient)
@Test
void testSort() {
    List<Integer> result = sorter.sort(List.of(3, 1, 2));
    assertEquals(List.of(1, 2, 3), result);
}
```

### Flaky Tests
Tests that sometimes pass and sometimes fail without code changes. Common causes:
- Dependency on system time or random values
- Shared mutable state between tests
- Race conditions in asynchronous code
- Dependency on external services

**Fix**: Isolate tests, inject time/random sources, use deterministic test data.

### Over-Mocking
```java
// BAD - mocking everything, test proves nothing
@Test
void testProcess() {
    when(mock.getData()).thenReturn(data);
    when(mock.validate(data)).thenReturn(true);
    when(mock.transform(data)).thenReturn(result);
    when(mock.save(result)).thenReturn(true);
    // You're just testing that Mockito works
}
```

**Rule of thumb**: Mock dependencies at the boundary (databases, APIs, file systems). Don't mock the class you're testing or simple value objects.

### The Ice Cream Cone (Inverted Pyramid)
Too many slow E2E tests and too few unit tests. Results in slow feedback and brittle test suites.

### Test Interdependence
Tests that depend on each other's execution order. Each test should be completely independent -- it should set up its own data and clean up after itself.

---

## Exercises

| # | Topic | Description |
|---|---|---|
| 1 | First tests | JUnit 5 tests for a StringCalculator |
| 2 | Testing exceptions | Verify correct exceptions with proper messages |
| 3 | Parameterized tests | Test a password validator with multiple inputs |
| 4 | Arrange-Act-Assert | Test a ShoppingCart class thoroughly |
| 5 | Mocking | Test OrderService with Mockito mocks |
| 6 | TDD | Build a RomanNumeralConverter test-first |
| 7 | @Nested tests | Organize UserService tests with nested groups |
| 8 | Integration test | Test a repository with in-memory data store |

---

## Further Reading

- *Test Driven Development: By Example* -- Kent Beck
- *Growing Object-Oriented Software, Guided by Tests* -- Freeman & Pryce
- [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/)
- [Mockito Documentation](https://javadoc.io/doc/org.mockito/mockito-core/latest/org/mockito/Mockito.html)
- *Working Effectively with Legacy Code* -- Michael Feathers
