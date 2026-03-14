/**
 * Exercise 04 - Arrange-Act-Assert: ShoppingCart Tests
 *
 * Create a ShoppingCart class and test it thoroughly using the AAA pattern.
 *
 * ShoppingCart features:
 * - addItem(String name, double price, int quantity)
 * - removeItem(String name)
 * - getTotal(): sum of (price * quantity) for all items
 * - getItemCount(): total number of distinct items
 * - applyDiscount(double percentage): applies a percentage discount to total
 * - clear(): removes all items
 * - isEmpty(): returns true if no items
 *
 * Write tests following Arrange-Act-Assert:
 * - Test adding single item
 * - Test adding multiple items
 * - Test removing an item
 * - Test removing non-existent item (should not throw)
 * - Test total calculation with quantities
 * - Test applying discount
 * - Test applying invalid discount (negative or > 100)
 * - Test clearing cart
 * - Test empty cart behavior
 */

// TODO: Create Item record/class: name, price, quantity

// TODO: Create ShoppingCart class with methods listed above

// TODO: Write ShoppingCartTest:
//
// class ShoppingCartTest {
//     private ShoppingCart cart;
//
//     @BeforeEach
//     void setUp() {
//         cart = new ShoppingCart();
//     }
//
//     @Test
//     @DisplayName("new cart should be empty")
//     void newCartShouldBeEmpty() {
//         // Arrange - done in setUp
//         // Act - nothing to do
//         // Assert
//         assertTrue(cart.isEmpty());
//         assertEquals(0, cart.getItemCount());
//         assertEquals(0.0, cart.getTotal(), 0.01);
//     }
//
//     @Test
//     @DisplayName("should calculate total for single item")
//     void shouldCalculateTotalForSingleItem() {
//         // Arrange & Act
//         // Assert
//     }
//
//     ... more tests following AAA pattern
// }

public class Exercise04 {
    public static void main(String[] args) {
        System.out.println("This exercise requires JUnit 5 on the classpath.");
        System.out.println("Implement ShoppingCart and tests using Arrange-Act-Assert.");
    }
}
