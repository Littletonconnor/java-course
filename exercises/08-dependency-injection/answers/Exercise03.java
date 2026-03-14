/**
 * Exercise 03 - ANSWER: Guice Basics
 *
 * This answer shows the Guice-based version. The Guice imports are commented
 * out since Guice may not be on the classpath. Uncomment them when you have
 * the dependency available.
 *
 * Add to pom.xml:
 *   <dependency>
 *     <groupId>com.google.inject</groupId>
 *     <artifactId>guice</artifactId>
 *     <version>7.0.0</version>
 *   </dependency>
 */

// import com.google.inject.*;

import java.util.*;

public class Exercise03 {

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

    // ========== Interfaces ==========

    interface Database {
        void connect();
        void disconnect();
        void execute(String query);
    }

    interface UserRepository {
        void save(User user);
        User findById(String id);
        List<User> findAll();
    }

    // ========== Implementations (with @Inject) ==========

    static class InMemoryDatabase implements Database {
        private boolean connected = false;

        // @Inject  <-- Guice will use this constructor
        public InMemoryDatabase() {}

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
            System.out.println("  DB Execute: " + query);
        }
    }

    static class DatabaseUserRepository implements UserRepository {
        private final Database database;
        private final Map<String, User> users = new LinkedHashMap<>();

        // @Inject  <-- Guice injects Database here
        public DatabaseUserRepository(Database database) {
            this.database = database;
        }

        @Override
        public void save(User user) {
            users.put(user.getId(), user);
            database.execute("INSERT INTO users VALUES ('" + user.getId() + "')");
        }

        @Override
        public User findById(String id) {
            return users.get(id);
        }

        @Override
        public List<User> findAll() {
            return new ArrayList<>(users.values());
        }
    }

    static class UserService {
        private final UserRepository repository;

        // @Inject  <-- Guice injects UserRepository here
        public UserService(UserRepository repository) {
            this.repository = repository;
        }

        public User register(String name, String email) {
            String id = UUID.randomUUID().toString().substring(0, 8);
            User user = new User(id, name, email);
            repository.save(user);
            return user;
        }

        public List<User> listUsers() {
            return repository.findAll();
        }
    }

    static class UserController {
        private final UserService service;

        // @Inject  <-- Guice injects UserService here
        public UserController(UserService service) {
            this.service = service;
        }

        public void handleRegister(String name, String email) {
            User user = service.register(name, email);
            System.out.println("Registered: " + user);
        }

        public void handleListUsers() {
            List<User> users = service.listUsers();
            System.out.println("All users (" + users.size() + "):");
            users.forEach(u -> System.out.println("  " + u));
        }
    }

    // ========== Guice Module ==========

    // Uncomment when Guice is available:
    // static class AppModule extends AbstractModule {
    //     @Override
    //     protected void configure() {
    //         // Tell Guice which implementations to use for interfaces
    //         bind(Database.class).to(InMemoryDatabase.class).in(Singleton.class);
    //         bind(UserRepository.class).to(DatabaseUserRepository.class);
    //         // UserService and UserController are concrete classes,
    //         // so Guice can create them automatically - no binding needed!
    //     }
    // }

    public static void main(String[] args) {
        // ===== With Guice (uncomment when dependency is available) =====
        // Injector injector = Guice.createInjector(new AppModule());
        //
        // // Guice handles ALL the wiring automatically!
        // UserController controller = injector.getInstance(UserController.class);
        //
        // System.out.println("=== Guice-Wired Application ===");
        // controller.handleRegister("Alice", "alice@example.com");
        // controller.handleRegister("Bob", "bob@example.com");
        // controller.handleListUsers();

        // ===== Without Guice (manual wiring for demonstration) =====
        System.out.println("=== Manual DI (same result as Guice would produce) ===");
        Database db = new InMemoryDatabase();
        UserRepository repo = new DatabaseUserRepository(db);
        UserService service = new UserService(repo);
        UserController controller = new UserController(service);

        controller.handleRegister("Alice", "alice@example.com");
        controller.handleRegister("Bob", "bob@example.com");
        controller.handleListUsers();

        System.out.println("\nNote: With Guice, the wiring above happens automatically.");
        System.out.println("You only define the module bindings, and Guice builds the object graph.");
    }
}
