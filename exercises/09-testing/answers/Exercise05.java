/**
 * Exercise 05 - ANSWER: Mocking with Mockito - OrderService
 */

// ========== Interfaces ==========

interface InventoryService {
    boolean isInStock(String productId);
    void reserve(String productId, int quantity);
}

interface PaymentService {
    boolean charge(String customerId, double amount);
}

interface EmailService {
    void sendConfirmation(String email, String orderId);
}

// ========== Domain ==========

class Order {
    private final String orderId;
    private final String customerId;
    private final String productId;
    private final int quantity;
    private final double amount;
    private final String email;

    public Order(String orderId, String customerId, String productId,
                 int quantity, double amount, String email) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.productId = productId;
        this.quantity = quantity;
        this.amount = amount;
        this.email = email;
    }

    public String getOrderId() { return orderId; }
    public String getCustomerId() { return customerId; }
    public String getProductId() { return productId; }
    public int getQuantity() { return quantity; }
    public double getAmount() { return amount; }
    public String getEmail() { return email; }
}

enum OrderResult {
    SUCCESS, OUT_OF_STOCK, PAYMENT_FAILED
}

// ========== Service Under Test ==========

class OrderService {
    private final InventoryService inventory;
    private final PaymentService payment;
    private final EmailService emailService;

    public OrderService(InventoryService inventory, PaymentService payment, EmailService emailService) {
        this.inventory = inventory;
        this.payment = payment;
        this.emailService = emailService;
    }

    public OrderResult placeOrder(Order order) {
        // Step 1: Check inventory
        if (!inventory.isInStock(order.getProductId())) {
            return OrderResult.OUT_OF_STOCK;
        }

        // Step 2: Reserve inventory
        inventory.reserve(order.getProductId(), order.getQuantity());

        // Step 3: Process payment
        boolean charged = payment.charge(order.getCustomerId(), order.getAmount());
        if (!charged) {
            return OrderResult.PAYMENT_FAILED;
        }

        // Step 4: Send confirmation
        emailService.sendConfirmation(order.getEmail(), order.getOrderId());

        return OrderResult.SUCCESS;
    }
}

// ========== Tests (JUnit 5 + Mockito) ==========

/*
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("OrderService")
class OrderServiceTest {

    @Mock private InventoryService inventory;
    @Mock private PaymentService payment;
    @Mock private EmailService emailService;

    @InjectMocks private OrderService orderService;

    private Order testOrder;

    @BeforeEach
    void setUp() {
        testOrder = new Order("ORD-001", "CUST-1", "PROD-1", 1, 29.99, "test@example.com");
    }

    @Test
    @DisplayName("should return SUCCESS when in stock and payment succeeds")
    void shouldReturnSuccess_whenInStockAndPaymentSucceeds() {
        // Arrange
        when(inventory.isInStock("PROD-1")).thenReturn(true);
        when(payment.charge("CUST-1", 29.99)).thenReturn(true);

        // Act
        OrderResult result = orderService.placeOrder(testOrder);

        // Assert
        assertEquals(OrderResult.SUCCESS, result);
        verify(inventory).isInStock("PROD-1");
        verify(inventory).reserve("PROD-1", 1);
        verify(payment).charge("CUST-1", 29.99);
        verify(emailService).sendConfirmation("test@example.com", "ORD-001");
    }

    @Test
    @DisplayName("should return OUT_OF_STOCK when product not available")
    void shouldReturnOutOfStock_whenNotInStock() {
        // Arrange
        when(inventory.isInStock("PROD-1")).thenReturn(false);

        // Act
        OrderResult result = orderService.placeOrder(testOrder);

        // Assert
        assertEquals(OrderResult.OUT_OF_STOCK, result);
        verify(inventory).isInStock("PROD-1");
        verify(inventory, never()).reserve(anyString(), anyInt());
        verify(payment, never()).charge(anyString(), anyDouble());
        verify(emailService, never()).sendConfirmation(anyString(), anyString());
    }

    @Test
    @DisplayName("should return PAYMENT_FAILED when charge is declined")
    void shouldReturnPaymentFailed_whenChargeDeclined() {
        // Arrange
        when(inventory.isInStock("PROD-1")).thenReturn(true);
        when(payment.charge("CUST-1", 29.99)).thenReturn(false);

        // Act
        OrderResult result = orderService.placeOrder(testOrder);

        // Assert
        assertEquals(OrderResult.PAYMENT_FAILED, result);
        verify(inventory).reserve("PROD-1", 1);
        verify(payment).charge("CUST-1", 29.99);
        verify(emailService, never()).sendConfirmation(anyString(), anyString());
    }

    @Test
    @DisplayName("should reserve before charging")
    void shouldReserveBeforeCharging() {
        // Arrange
        when(inventory.isInStock("PROD-1")).thenReturn(true);
        when(payment.charge("CUST-1", 29.99)).thenReturn(true);

        // Act
        orderService.placeOrder(testOrder);

        // Assert - verify order of operations
        InOrder inOrder = inOrder(inventory, payment, emailService);
        inOrder.verify(inventory).isInStock("PROD-1");
        inOrder.verify(inventory).reserve("PROD-1", 1);
        inOrder.verify(payment).charge("CUST-1", 29.99);
        inOrder.verify(emailService).sendConfirmation("test@example.com", "ORD-001");
    }

    @Test
    @DisplayName("should pass correct arguments to each service")
    void shouldPassCorrectArguments() {
        // Arrange
        Order specificOrder = new Order("ORD-999", "CUST-42", "WIDGET-X", 3, 149.97, "alice@example.com");
        when(inventory.isInStock("WIDGET-X")).thenReturn(true);
        when(payment.charge("CUST-42", 149.97)).thenReturn(true);

        // Act
        orderService.placeOrder(specificOrder);

        // Assert
        verify(inventory).isInStock("WIDGET-X");
        verify(inventory).reserve("WIDGET-X", 3);
        verify(payment).charge("CUST-42", 149.97);
        verify(emailService).sendConfirmation("alice@example.com", "ORD-999");
    }
}
*/

// Runnable demo without Mockito
public class Exercise05 {
    public static void main(String[] args) {
        // Simple fake implementations for demo
        InventoryService fakeInventory = new InventoryService() {
            public boolean isInStock(String productId) {
                System.out.println("  Checking stock for: " + productId);
                return true;
            }
            public void reserve(String productId, int qty) {
                System.out.println("  Reserved: " + qty + "x " + productId);
            }
        };

        PaymentService fakePayment = customerId -> {
            System.out.println("  Charging customer: " + customerId);
            return true;
        };

        EmailService fakeEmail = (email, orderId) -> {
            System.out.println("  Sent confirmation to " + email + " for order " + orderId);
        };

        OrderService service = new OrderService(fakeInventory, fakePayment, fakeEmail);
        Order order = new Order("ORD-001", "CUST-1", "PROD-1", 1, 29.99, "test@example.com");

        System.out.println("Placing order...");
        OrderResult result = service.placeOrder(order);
        System.out.println("Result: " + result);

        System.out.println("\nFor real tests with mocking, use JUnit 5 + Mockito.");
    }
}
