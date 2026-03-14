/**
 * Exercise 05 - Mocking: OrderService with Mockito
 *
 * Test an OrderService that depends on InventoryService and PaymentService
 * using Mockito mocks.
 *
 * Interfaces:
 * - InventoryService: boolean isInStock(String productId), void reserve(String productId, int qty)
 * - PaymentService: boolean charge(String customerId, double amount)
 * - EmailService: void sendConfirmation(String email, String orderId)
 *
 * OrderService.placeOrder(Order order) should:
 * 1. Check if product is in stock via InventoryService
 * 2. If in stock, reserve the quantity
 * 3. Charge the customer via PaymentService
 * 4. If payment succeeds, send confirmation email
 * 5. Return an OrderResult (SUCCESS, OUT_OF_STOCK, PAYMENT_FAILED)
 *
 * Write mock-based tests:
 * - Happy path: everything succeeds
 * - Out of stock: InventoryService returns false, payment is never called
 * - Payment failed: charge returns false, email is never sent
 * - Verify correct arguments passed to each service
 * - Verify order of operations (reserve before charge)
 */

// TODO: Define interfaces: InventoryService, PaymentService, EmailService

// TODO: Create Order class: orderId, customerId, productId, quantity, amount, email

// TODO: Create OrderResult enum: SUCCESS, OUT_OF_STOCK, PAYMENT_FAILED

// TODO: Implement OrderService with constructor injection

// TODO: Write OrderServiceTest using Mockito:
//
// @ExtendWith(MockitoExtension.class)
// class OrderServiceTest {
//
//     @Mock private InventoryService inventory;
//     @Mock private PaymentService payment;
//     @Mock private EmailService email;
//     @InjectMocks private OrderService orderService;
//
//     @Test
//     void shouldReturnSuccess_whenInStockAndPaymentSucceeds() {
//         // Arrange
//         when(inventory.isInStock("PROD-1")).thenReturn(true);
//         when(payment.charge("CUST-1", 29.99)).thenReturn(true);
//
//         // Act
//         OrderResult result = orderService.placeOrder(testOrder);
//
//         // Assert
//         assertEquals(OrderResult.SUCCESS, result);
//         verify(inventory).reserve("PROD-1", 1);
//         verify(payment).charge("CUST-1", 29.99);
//         verify(email).sendConfirmation(eq("test@example.com"), anyString());
//     }
//
//     @Test
//     void shouldReturnOutOfStock_whenNotInStock() {
//         // Arrange, Act, Assert
//         // verify payment is never called
//     }
//
//     @Test
//     void shouldReturnPaymentFailed_whenChargeDeclined() {
//         // verify email is never sent
//     }
// }

public class Exercise05 {
    public static void main(String[] args) {
        System.out.println("This exercise requires JUnit 5 and Mockito on the classpath.");
        System.out.println("Implement OrderService and test with mocks.");
    }
}
