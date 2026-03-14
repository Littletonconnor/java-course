/**
 * Exercise 02 - ANSWER: Manual DI - Wire Up an Application by Hand
 */

import java.util.*;

public class Exercise02 {

    // ========== Domain ==========

    static class User {
        private final String id;
        private final String name;
        private final String email;

        public User(String id, String name, String email) {
            this.id = id;
            this.name = name;
            this.email = email;
        }

        public String getId() { return id; }
        public String getName() { return name; }
        public String getEmail() { return email; }

        @Override
        public String toString() {
            return String.format("User{id='%s', name='%s', email='%s'}", id, name, email);
        }
    }

    // ========== Data Layer ==========

    interface Database {
        void connect();
        void disconnect();
        void execute(String query);
    }

    static class InMemoryDatabase implements Database {
        private boolean connected = false;

        @Override
        public void connect() {
            connected = true;
            System.out.println("Connected to in-memory database");
        }

        @Override
        public void disconnect() {
            connected = false;
            System.out.println("Disconnected from in-memory database");
        }

        @Override
        public void execute(String query) {
            if (!connected) {
                throw new IllegalStateException("Database not connected");
            }
            System.out.println("  DB Execute: " + query);
        }
    }

    // ========== Repository Layer ==========

    interface UserRepository {
        void save(User user);
        User findById(String id);
        List<User> findAll();
    }

    static class DatabaseUserRepository implements UserRepository {
        private final Database database;
        private final Map<String, User> users = new LinkedHashMap<>();

        // Dependency injected via constructor
        public DatabaseUserRepository(Database database) {
            this.database = database;
        }

        @Override
        public void save(User user) {
            users.put(user.getId(), user);
            database.execute("INSERT INTO users VALUES ('" + user.getId() + "', '" +
                user.getName() + "', '" + user.getEmail() + "')");
        }

        @Override
        public User findById(String id) {
            database.execute("SELECT * FROM users WHERE id = '" + id + "'");
            return users.get(id);
        }

        @Override
        public List<User> findAll() {
            database.execute("SELECT * FROM users");
            return new ArrayList<>(users.values());
        }
    }

    // ========== Service Layer ==========

    static class UserService {
        private final UserRepository repository;

        // Dependency injected via constructor
        public UserService(UserRepository repository) {
            this.repository = repository;
        }

        public User register(String name, String email) {
            String id = UUID.randomUUID().toString().substring(0, 8);
            User user = new User(id, name, email);
            repository.save(user);
            return user;
        }

        public User getUser(String id) {
            return repository.findById(id);
        }

        public List<User> listUsers() {
            return repository.findAll();
        }
    }

    // ========== Controller Layer ==========

    static class UserController {
        private final UserService service;

        // Dependency injected via constructor
        public UserController(UserService service) {
            this.service = service;
        }

        public void handleRegister(String name, String email) {
            User user = service.register(name, email);
            System.out.println("Registered: " + user);
        }

        public void handleGetUser(String id) {
            User user = service.getUser(id);
            if (user != null) {
                System.out.println("Found: " + user);
            } else {
                System.out.println("User not found: " + id);
            }
        }

        public void handleListUsers() {
            List<User> users = service.listUsers();
            System.out.println("All users (" + users.size() + "):");
            users.forEach(u -> System.out.println("  " + u));
        }
    }

    // ========== Composition Root ==========

    public static void main(String[] args) {
        // Manual DI: wire everything together in one place
        Database db = new InMemoryDatabase();
        db.connect();

        UserRepository repo = new DatabaseUserRepository(db);
        UserService service = new UserService(repo);
        UserController controller = new UserController(service);

        System.out.println("=== Registering Users ===");
        controller.handleRegister("Alice", "alice@example.com");
        controller.handleRegister("Bob", "bob@example.com");
        controller.handleRegister("Charlie", "charlie@example.com");

        System.out.println("\n=== Listing All Users ===");
        controller.handleListUsers();

        db.disconnect();
    }
}
