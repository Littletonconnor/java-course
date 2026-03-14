import java.util.*;

/**
 * Exercise 06 - Optional (ANSWER)
 */
public class Exercise06 {

    static class ZipCode {
        private final String code;
        public ZipCode(String code) { this.code = code; }
        public String getCode() { return code; }
        @Override public String toString() { return code; }
    }

    static class Address {
        private final String street;
        private final String city;
        private final ZipCode zipCode;

        public Address(String street, String city, ZipCode zipCode) {
            this.street = street;
            this.city = city;
            this.zipCode = zipCode;
        }

        public String getStreet() { return street; }
        public String getCity() { return city; }
        public Optional<ZipCode> getZipCode() { return Optional.ofNullable(zipCode); }

        @Override
        public String toString() {
            return street + ", " + city + " " + (zipCode != null ? zipCode : "N/A");
        }
    }

    static class User {
        private final String name;
        private final String email;
        private final Address address;

        public User(String name, String email, Address address) {
            this.name = name;
            this.email = email;
            this.address = address;
        }

        public String getName() { return name; }
        public String getEmail() { return email; }
        public Optional<Address> getAddress() { return Optional.ofNullable(address); }

        @Override
        public String toString() { return name + " (" + email + ")"; }
    }

    static class UserRepository {
        private final Map<String, User> users = new HashMap<>();

        public UserRepository() {
            users.put("alice", new User("Alice", "alice@example.com",
                new Address("123 Main St", "Springfield", new ZipCode("62704"))));
            users.put("bob", new User("Bob", "bob@example.com",
                new Address("456 Oak Ave", "Shelbyville", null)));
            users.put("charlie", new User("Charlie", "charlie@example.com", null));
            users.put("diana", new User("Diana", "diana@example.com",
                new Address("789 Pine Rd", "Capital City", new ZipCode("90210"))));
        }

        public Optional<User> findById(String id) {
            return Optional.ofNullable(users.get(id));
        }
    }

    public static String getUserZipCode(UserRepository repo, String userId) {
        return repo.findById(userId)
            .flatMap(User::getAddress)
            .flatMap(Address::getZipCode)
            .map(ZipCode::getCode)
            .orElse("UNKNOWN");
    }

    public static String getUserCityOrThrow(UserRepository repo, String userId) {
        return repo.findById(userId)
            .map(user -> user.getAddress()
                .map(Address::getCity)
                .orElseThrow(() -> new IllegalStateException(
                    "User " + user.getName() + " has no address on file")))
            .orElse("User not found");
    }

    public static String getFormattedAddress(UserRepository repo, String userId) {
        return repo.findById(userId)
            .flatMap(User::getAddress)
            .map(Address::toString)
            .orElse("No address on file for " + userId);
    }

    public static Optional<User> findFirstWithCompleteAddress(UserRepository repo,
                                                               List<String> userIds) {
        return userIds.stream()
            .flatMap(id -> repo.findById(id).stream())
            .filter(user -> user.getAddress()
                .flatMap(Address::getZipCode)
                .isPresent())
            .findFirst();
    }

    public static void main(String[] args) {
        UserRepository repo = new UserRepository();

        System.out.println("=== Get User Zip Code ===");
        for (String id : List.of("alice", "bob", "charlie", "unknown")) {
            System.out.println("  " + id + " -> " + getUserZipCode(repo, id));
        }

        System.out.println("\n=== Get User City (or throw) ===");
        for (String id : List.of("alice", "bob", "unknown")) {
            try {
                System.out.println("  " + id + " -> " + getUserCityOrThrow(repo, id));
            } catch (IllegalStateException e) {
                System.out.println("  " + id + " -> ERROR: " + e.getMessage());
            }
        }
        System.out.println("  Testing charlie (should throw):");
        try {
            System.out.println("    " + getUserCityOrThrow(repo, "charlie"));
        } catch (IllegalStateException e) {
            System.out.println("    Caught expected error: " + e.getMessage());
        }

        System.out.println("\n=== Get Formatted Address ===");
        for (String id : List.of("alice", "charlie", "unknown")) {
            System.out.println("  " + id + " -> " + getFormattedAddress(repo, id));
        }

        System.out.println("\n=== First User With Complete Address ===");
        Optional<User> complete = findFirstWithCompleteAddress(repo,
            List.of("charlie", "bob", "alice", "diana"));
        System.out.println("  " + complete.map(User::toString).orElse("None found"));
    }
}
