package com.example;

import java.math.BigDecimal;
import java.util.Objects;

public class Exercise05 {

    // Type-safe ID wrappers using records
    public record UserId(long value) {}
    public record AccountId(long value) {}

    // User class using UserId
    static class User {
        private final UserId id;
        private final String name;

        User(UserId id, String name) {
            this.id = Objects.requireNonNull(id);
            this.name = Objects.requireNonNull(name);
        }

        UserId getId() { return id; }
        String getName() { return name; }

        @Override
        public String toString() {
            return "User{id=" + id.value() + ", name='" + name + "'}";
        }
    }

    // Account class using AccountId and referencing UserId for owner
    static class Account {
        private final AccountId id;
        private final UserId ownerId;
        private BigDecimal balance;

        Account(AccountId id, UserId ownerId, BigDecimal balance) {
            this.id = Objects.requireNonNull(id);
            this.ownerId = Objects.requireNonNull(ownerId);
            this.balance = Objects.requireNonNull(balance);
        }

        AccountId getId() { return id; }
        UserId getOwnerId() { return ownerId; }
        BigDecimal getBalance() { return balance; }

        @Override
        public String toString() {
            return "Account{id=" + id.value() + ", owner=" + ownerId.value()
                    + ", balance=$" + balance + "}";
        }
    }

    // TransferService using AccountId -- impossible to pass UserId by accident
    static class TransferService {
        void transfer(AccountId from, AccountId to, BigDecimal amount) {
            System.out.println("Transferring $" + amount
                    + " from account " + from.value()
                    + " to account " + to.value());
        }
    }

    // BONUS: Generic type-safe ID
    public record Id<T>(long value) {}

    // Usage example with generic ID
    static class Order {
        private final Id<Order> id;
        private final String description;

        Order(Id<Order> id, String description) {
            this.id = id;
            this.description = description;
        }

        Id<Order> getId() { return id; }

        @Override
        public String toString() {
            return "Order{id=" + id.value() + ", desc='" + description + "'}";
        }
    }

    public static void main(String[] args) {
        UserId userId = new UserId(1);
        AccountId acct1 = new AccountId(100);
        AccountId acct2 = new AccountId(200);

        User user = new User(userId, "Alice");
        Account account1 = new Account(acct1, userId, new BigDecimal("1000.00"));
        Account account2 = new Account(acct2, userId, new BigDecimal("500.00"));

        System.out.println(user);
        System.out.println(account1);
        System.out.println(account2);

        TransferService service = new TransferService();
        service.transfer(acct1, acct2, new BigDecimal("100.00"));

        // This would NOT compile -- type safety!
        // service.transfer(userId, acct2, new BigDecimal("100.00"));
        // Error: incompatible types: UserId cannot be converted to AccountId

        // Bonus: generic IDs
        Id<User> genericUserId = new Id<>(1);
        Id<Order> orderId = new Id<>(1);
        // Even though both have value 1, they're different types:
        // genericUserId and orderId are Id<User> and Id<Order> respectively

        System.out.println("\nGeneric ID demo:");
        Order order = new Order(orderId, "Widget order");
        System.out.println(order);
    }
}
