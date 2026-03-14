import java.util.*;

/**
 * Exercise 06 - Optional
 *
 * Build a user lookup chain: findUser -> getAddress -> getZipCode,
 * handling missing values gracefully with Optional.
 *
 * Learning objectives:
 * - Creating Optionals with of(), ofNullable(), empty()
 * - Transforming with map() and flatMap()
 * - Providing defaults with orElse() and orElseGet()
 * - Throwing on absence with orElseThrow()
 * - Chaining Optional operations
 */
public class Exercise06 {

    // Domain classes -- notice that some fields might be null

    static class ZipCode {
        private final String code;

        public ZipCode(String code) {
            this.code = code;
        }

        public String getCode() { return code; }

        @Override
        public String toString() { return code; }
    }

    static class Address {
        private final String street;
        private final String city;
        private final ZipCode zipCode; // might be null

        public Address(String street, String city, ZipCode zipCode) {
            this.street = street;
            this.city = city;
            this.zipCode = zipCode;
        }

        public String getStreet() { return street; }
        public String getCity() { return city; }

        // TODO: Return Optional<ZipCode> instead of nullable ZipCode
        public Optional<ZipCode> getZipCode() {
            return Optional.ofNullable(zipCode);
        }

        @Override
        public String toString() {
            return street + ", " + city + " " + (zipCode != null ? zipCode : "N/A");
        }
    }

    static class User {
        private final String name;
        private final String email;
        private final Address address; // might be null

        public User(String name, String email, Address address) {
            this.name = name;
            this.email = email;
            this.address = address;
        }

        public String getName() { return name; }
        public String getEmail() { return email; }

        // TODO: Return Optional<Address> instead of nullable Address
        public Optional<Address> getAddress() {
            return Optional.ofNullable(address);
        }

        @Override
        public String toString() {
            return name + " (" + email + ")";
        }
    }

    // Simulated user database
    static class UserRepository {
        private final Map<String, User> users = new HashMap<>();

        public UserRepository() {
            users.put("alice", new User("Alice", "alice@example.com",
                new Address("123 Main St", "Springfield", new ZipCode("62704"))));
            users.put("bob", new User("Bob", "bob@example.com",
                new Address("456 Oak Ave", "Shelbyville", null))); // No zip code
            users.put("charlie", new User("Charlie", "charlie@example.com",
                null)); // No address at all
            users.put("diana", new User("Diana", "diana@example.com",
                new Address("789 Pine Rd", "Capital City", new ZipCode("90210"))));
        }

        /**
         * Find a user by their ID. Returns Optional.empty() if not found.
         */
        public Optional<User> findById(String id) {
            return Optional.ofNullable(users.get(id));
        }
    }

    /**
     * Get a user's zip code as a string, returning "UNKNOWN" if any part
     * of the chain is missing (user not found, no address, no zip code).
     *
     * Use Optional chaining: findUser -> getAddress -> getZipCode -> getCode
     */
    public static String getUserZipCode(UserRepository repo, String userId) {
        // TODO: Use repo.findById(userId)
        //   .flatMap(User::getAddress)       // Optional<Address>
        //   .flatMap(Address::getZipCode)     // Optional<ZipCode>
        //   .map(ZipCode::getCode)            // Optional<String>
        //   .orElse("UNKNOWN")
        return null;
    }

    /**
     * Get a user's city, or throw an exception if the user has no address.
     *
     * If the user doesn't exist, return "User not found".
     * If the user exists but has no address, throw IllegalStateException.
     * If the user has an address, return the city.
     */
    public static String getUserCityOrThrow(UserRepository repo, String userId) {
        // TODO: Use Optional methods to implement this logic
        // Hint: Use findById, then on the Optional<User>:
        //   .map(user -> user.getAddress()
        //       .map(Address::getCity)
        //       .orElseThrow(() -> new IllegalStateException(...)))
        //   .orElse("User not found")
        return null;
    }

    /**
     * Get a formatted address for the user, or a default message.
     *
     * If user exists and has an address, return the address toString().
     * Otherwise return "No address on file for <userId>".
     */
    public static String getFormattedAddress(UserRepository repo, String userId) {
        // TODO: Use Optional chaining with map() and orElse()
        return null;
    }

    /**
     * Find the first user (by the given IDs) who has a complete address
     * (including zip code). Return Optional.empty() if none found.
     */
    public static Optional<User> findFirstWithCompleteAddress(UserRepository repo,
                                                               List<String> userIds) {
        // TODO: Stream through userIds, use flatMap with repo.findById(),
        // filter for users that have both an address and a zip code,
        // return findFirst()
        return Optional.empty();
    }

    public static void main(String[] args) {
        UserRepository repo = new UserRepository();

        System.out.println("=== Get User Zip Code ===");
        for (String id : List.of("alice", "bob", "charlie", "unknown")) {
            String zip = getUserZipCode(repo, id);
            System.out.println("  " + id + " -> " + (zip != null ? zip : "Not yet implemented"));
        }

        System.out.println("\n=== Get User City (or throw) ===");
        for (String id : List.of("alice", "bob", "unknown")) {
            try {
                String city = getUserCityOrThrow(repo, id);
                System.out.println("  " + id + " -> " + (city != null ? city : "Not yet implemented"));
            } catch (IllegalStateException e) {
                System.out.println("  " + id + " -> ERROR: " + e.getMessage());
            }
        }
        // Charlie should throw
        System.out.println("  Testing charlie (should throw):");
        try {
            String city = getUserCityOrThrow(repo, "charlie");
            System.out.println("    " + (city != null ? city : "Not yet implemented"));
        } catch (IllegalStateException e) {
            System.out.println("    Caught expected error: " + e.getMessage());
        }

        System.out.println("\n=== Get Formatted Address ===");
        for (String id : List.of("alice", "charlie", "unknown")) {
            String addr = getFormattedAddress(repo, id);
            System.out.println("  " + id + " -> " + (addr != null ? addr : "Not yet implemented"));
        }

        System.out.println("\n=== First User With Complete Address ===");
        Optional<User> complete = findFirstWithCompleteAddress(repo,
            List.of("charlie", "bob", "alice", "diana"));
        System.out.println("  " + complete.map(User::toString).orElse("None found / Not yet implemented"));
    }
}
