/**
 * Exercise 04 - ANSWER: Arrange-Act-Assert - ShoppingCart Tests
 */

import java.util.*;

// ========== Implementation ==========

class ShoppingCart {

    static class Item {
        final String name;
        final double price;
        final int quantity;

        Item(String name, double price, int quantity) {
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }

        double subtotal() { return price * quantity; }

        @Override
        public String toString() {
            return String.format("%s x%d @ $%.2f = $%.2f", name, quantity, price, subtotal());
        }
    }

    private final Map<String, Item> items = new LinkedHashMap<>();
    private double discountPercentage = 0;

    public void addItem(String name, double price, int quantity) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Item name cannot be null or empty");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        items.put(name, new Item(name, price, quantity));
    }

    public void removeItem(String name) {
        items.remove(name); // No exception if not found
    }

    public double getTotal() {
        double subtotal = items.values().stream()
            .mapToDouble(Item::subtotal)
            .sum();
        return subtotal * (1 - discountPercentage / 100.0);
    }

    public int getItemCount() {
        return items.size();
    }

    public void applyDiscount(double percentage) {
        if (percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException(
                "Discount must be between 0 and 100, got: " + percentage);
        }
        this.discountPercentage = percentage;
    }

    public void clear() {
        items.clear();
        discountPercentage = 0;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}

// ========== Tests (JUnit 5) ==========

/*
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("ShoppingCart")
class ShoppingCartTest {

    private ShoppingCart cart;

    @BeforeEach
    void setUp() {
        cart = new ShoppingCart();
    }

    @Test
    @DisplayName("new cart should be empty")
    void newCartShouldBeEmpty() {
        // Arrange - done in setUp
        // Act - nothing to do
        // Assert
        assertTrue(cart.isEmpty());
        assertEquals(0, cart.getItemCount());
        assertEquals(0.0, cart.getTotal(), 0.01);
    }

    @Test
    @DisplayName("should calculate total for single item")
    void shouldCalculateTotalForSingleItem() {
        // Arrange & Act
        cart.addItem("Widget", 9.99, 1);

        // Assert
        assertEquals(9.99, cart.getTotal(), 0.01);
        assertEquals(1, cart.getItemCount());
        assertFalse(cart.isEmpty());
    }

    @Test
    @DisplayName("should calculate total for multiple items")
    void shouldCalculateTotalForMultipleItems() {
        // Arrange
        cart.addItem("Widget", 9.99, 2);     // 19.98
        cart.addItem("Gadget", 24.99, 1);    // 24.99

        // Act
        double total = cart.getTotal();

        // Assert
        assertEquals(44.97, total, 0.01);
        assertEquals(2, cart.getItemCount());
    }

    @Test
    @DisplayName("should handle quantities correctly")
    void shouldHandleQuantities() {
        // Arrange
        cart.addItem("Widget", 10.00, 5);

        // Act
        double total = cart.getTotal();

        // Assert
        assertEquals(50.00, total, 0.01);
    }

    @Test
    @DisplayName("should remove an existing item")
    void shouldRemoveExistingItem() {
        // Arrange
        cart.addItem("Widget", 10.00, 1);
        cart.addItem("Gadget", 20.00, 1);

        // Act
        cart.removeItem("Widget");

        // Assert
        assertEquals(1, cart.getItemCount());
        assertEquals(20.00, cart.getTotal(), 0.01);
    }

    @Test
    @DisplayName("removing non-existent item should not throw")
    void removingNonExistentItemShouldNotThrow() {
        // Arrange
        cart.addItem("Widget", 10.00, 1);

        // Act & Assert
        assertDoesNotThrow(() -> cart.removeItem("NonExistent"));
        assertEquals(1, cart.getItemCount());
    }

    @Test
    @DisplayName("should apply percentage discount")
    void shouldApplyDiscount() {
        // Arrange
        cart.addItem("Widget", 100.00, 1);

        // Act
        cart.applyDiscount(10); // 10% off

        // Assert
        assertEquals(90.00, cart.getTotal(), 0.01);
    }

    @Test
    @DisplayName("should apply 100% discount")
    void shouldApplyFullDiscount() {
        // Arrange
        cart.addItem("Widget", 100.00, 1);

        // Act
        cart.applyDiscount(100);

        // Assert
        assertEquals(0.00, cart.getTotal(), 0.01);
    }

    @Test
    @DisplayName("should reject negative discount")
    void shouldRejectNegativeDiscount() {
        assertThrows(IllegalArgumentException.class, () -> cart.applyDiscount(-10));
    }

    @Test
    @DisplayName("should reject discount over 100%")
    void shouldRejectOverHundredDiscount() {
        assertThrows(IllegalArgumentException.class, () -> cart.applyDiscount(101));
    }

    @Test
    @DisplayName("clear should remove all items and reset discount")
    void clearShouldResetEverything() {
        // Arrange
        cart.addItem("Widget", 10.00, 1);
        cart.addItem("Gadget", 20.00, 1);
        cart.applyDiscount(10);

        // Act
        cart.clear();

        // Assert
        assertTrue(cart.isEmpty());
        assertEquals(0, cart.getItemCount());
        assertEquals(0.0, cart.getTotal(), 0.01);
    }

    @Test
    @DisplayName("should reject null item name")
    void shouldRejectNullName() {
        assertThrows(IllegalArgumentException.class, () -> cart.addItem(null, 10.00, 1));
    }

    @Test
    @DisplayName("should reject negative price")
    void shouldRejectNegativePrice() {
        assertThrows(IllegalArgumentException.class, () -> cart.addItem("Widget", -5.00, 1));
    }

    @Test
    @DisplayName("should reject zero quantity")
    void shouldRejectZeroQuantity() {
        assertThrows(IllegalArgumentException.class, () -> cart.addItem("Widget", 10.00, 0));
    }

    @Test
    @DisplayName("adding same item name should replace previous entry")
    void addingSameNameShouldReplace() {
        // Arrange
        cart.addItem("Widget", 10.00, 1);

        // Act
        cart.addItem("Widget", 15.00, 2);

        // Assert
        assertEquals(1, cart.getItemCount());
        assertEquals(30.00, cart.getTotal(), 0.01);
    }
}
*/

// Runnable demo without JUnit
public class Exercise04 {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();

        System.out.println("Empty cart total: $" + cart.getTotal());
        System.out.println("Empty: " + cart.isEmpty());

        cart.addItem("Widget", 9.99, 2);
        cart.addItem("Gadget", 24.99, 1);
        System.out.println("\nAfter adding items:");
        System.out.println("Total: $" + String.format("%.2f", cart.getTotal()));
        System.out.println("Items: " + cart.getItemCount());

        cart.applyDiscount(10);
        System.out.println("\nAfter 10% discount:");
        System.out.println("Total: $" + String.format("%.2f", cart.getTotal()));

        cart.removeItem("Widget");
        System.out.println("\nAfter removing Widget:");
        System.out.println("Total: $" + String.format("%.2f", cart.getTotal()));
        System.out.println("Items: " + cart.getItemCount());

        cart.clear();
        System.out.println("\nAfter clear:");
        System.out.println("Empty: " + cart.isEmpty());
    }
}
