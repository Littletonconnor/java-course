/**
 * Exercise 02 - Testing Exceptions
 *
 * Write tests that verify correct exceptions are thrown with proper messages.
 *
 * Create a BankAccount class with:
 * - deposit(double amount): adds to balance, throws if amount <= 0
 * - withdraw(double amount): subtracts from balance
 *     - throws IllegalArgumentException if amount <= 0
 *     - throws InsufficientFundsException (custom) if amount > balance
 * - transfer(BankAccount target, double amount): withdraws and deposits
 *     - throws IllegalArgumentException if target is null
 *
 * Write tests for:
 * - Depositing negative amount throws IllegalArgumentException
 * - Withdrawing more than balance throws InsufficientFundsException
 * - Exception messages contain useful information (amount, balance)
 * - Transferring to null account throws IllegalArgumentException
 * - Successful operations don't throw
 */

// TODO: Create InsufficientFundsException (extends RuntimeException)
//   - Constructor takes double requested, double available
//   - getMessage() returns: "Insufficient funds: requested $<amount>, available $<balance>"

// TODO: Create BankAccount class
//   - Constructor takes String accountId, double initialBalance
//   - deposit(double amount)
//   - withdraw(double amount)
//   - transfer(BankAccount target, double amount)
//   - getBalance(), getAccountId()

// TODO: Create BankAccountTest
//   @Test void deposit_withNegativeAmount_throwsException()
//   @Test void deposit_withZero_throwsException()
//   @Test void withdraw_moreThanBalance_throwsInsufficientFunds()
//   @Test void withdraw_negativeAmount_throwsException()
//   @Test void transfer_toNullAccount_throwsException()
//   @Test void exceptionMessage_containsAmountAndBalance()
//   @Test void successfulDeposit_doesNotThrow()
//   @Test void successfulWithdraw_doesNotThrow()

public class Exercise02 {
    public static void main(String[] args) {
        System.out.println("This exercise requires JUnit 5 on the classpath.");
        System.out.println("Implement BankAccount and its exception tests.");
    }
}
