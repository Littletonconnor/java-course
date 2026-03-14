package com.example;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Exercise 5: Type-Safe IDs
 *
 * Create wrapper types for IDs to prevent accidentally mixing them up.
 * Without type-safe IDs, you can pass a UserId where an AccountId is expected,
 * and the compiler won't catch it.
 *
 * TODO:
 * 1. Create a UserId record (or class) that wraps a long
 * 2. Create an AccountId record (or class) that wraps a long
 * 3. Create User and Account classes that use these ID types
 * 4. Create a TransferService that uses AccountId -- try passing a UserId and see the compile error
 * 5. Bonus: Create a generic Id<T> type that is parameterized by the entity type
 */
public class Exercise05 {

    // TODO: Create UserId as a record
    // public record UserId(long value) {}

    // TODO: Create AccountId as a record
    // public record AccountId(long value) {}

    // TODO: Create a User class that uses UserId instead of long for its ID
    // static class User {
    //     private final UserId id;
    //     private final String name;
    //     ...
    // }

    // TODO: Create an Account class that uses AccountId instead of long
    // static class Account {
    //     private final AccountId id;
    //     private final UserId ownerId;  // References the owner User
    //     private BigDecimal balance;
    //     ...
    // }

    // TODO: Create a TransferService
    // static class TransferService {
    //     /** Transfer money between accounts. Uses AccountId, not long. */
    //     void transfer(AccountId from, AccountId to, BigDecimal amount) {
    //         System.out.println("Transferring $" + amount + " from account " + from.value()
    //             + " to account " + to.value());
    //     }
    // }

    // BONUS: Generic type-safe ID
    // public record Id<T>(long value) {}
    // Usage: Id<User> userId = new Id<>(1);
    //        Id<Account> accountId = new Id<>(2);
    // These are different types! Id<User> != Id<Account>

    public static void main(String[] args) {
        // TODO: Uncomment after implementing the types above

        // UserId userId = new UserId(1);
        // AccountId acct1 = new AccountId(100);
        // AccountId acct2 = new AccountId(200);

        // User user = new User(userId, "Alice");
        // Account account1 = new Account(acct1, userId, new BigDecimal("1000.00"));
        // Account account2 = new Account(acct2, userId, new BigDecimal("500.00"));

        // TransferService service = new TransferService();
        // service.transfer(acct1, acct2, new BigDecimal("100.00"));  // Works

        // This should NOT compile:
        // service.transfer(userId, acct2, new BigDecimal("100.00"));
        // Error: UserId cannot be converted to AccountId

        System.out.println("Exercise 5 - implement the type-safe ID types above!");
    }
}
