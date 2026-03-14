/**
 * Exercise 02 - Manual DI: Wire Up an Application by Hand
 *
 * Create a small application with a layered architecture and wire it using
 * manual constructor injection (no framework).
 *
 * Architecture:
 *   UserController -> UserService -> UserRepository -> Database
 *
 * Requirements:
 * - Database interface: connect(), disconnect(), execute(String query)
 * - InMemoryDatabase implements Database (stores data in a Map)
 * - UserRepository interface: save(User), findById(String id), findAll()
 * - DatabaseUserRepository implements UserRepository (uses Database)
 * - UserService: register(String name, String email), getUser(String id), listUsers()
 * - UserController: handleRegister(String name, String email), handleGetUser(String id)
 * - User class: id, name, email
 *
 * Wire everything in main() - the "composition root"
 *
 * Example:
 *   Database db = new InMemoryDatabase();
 *   UserRepository repo = new DatabaseUserRepository(db);
 *   UserService service = new UserService(repo);
 *   UserController controller = new UserController(service);
 *   controller.handleRegister("Alice", "alice@example.com");
 */

import java.util.*;

public class Exercise02 {

    // TODO: Create a simple User class with: id, name, email, and a toString()

    // TODO: Define Database interface
    //   - void connect()
    //   - void disconnect()
    //   - void execute(String query)  // just prints the query for simulation

    // TODO: Implement InMemoryDatabase
    //   - Uses a Map<String, Object> for storage internally
    //   - connect() prints "Connected to in-memory database"
    //   - disconnect() prints "Disconnected from in-memory database"

    // TODO: Define UserRepository interface
    //   - void save(User user)
    //   - User findById(String id)
    //   - List<User> findAll()

    // TODO: Implement DatabaseUserRepository
    //   - Constructor takes Database (injected!)
    //   - Stores users in a Map<String, User>
    //   - save() stores user and calls database.execute() to simulate persistence
    //   - findById() retrieves user from map
    //   - findAll() returns all users

    // TODO: Create UserService
    //   - Constructor takes UserRepository (injected!)
    //   - register(String name, String email): creates User with UUID id, saves it, returns User
    //   - getUser(String id): returns user from repository
    //   - listUsers(): returns all users

    // TODO: Create UserController
    //   - Constructor takes UserService (injected!)
    //   - handleRegister(String name, String email): calls service, prints result
    //   - handleGetUser(String id): calls service, prints result
    //   - handleListUsers(): calls service, prints all users

    public static void main(String[] args) {
        // TODO: Wire everything together manually (composition root)
        // Then uncomment the test code:

        // Database db = new InMemoryDatabase();
        // db.connect();

        // UserRepository repo = new DatabaseUserRepository(db);
        // UserService service = new UserService(repo);
        // UserController controller = new UserController(service);

        // System.out.println("=== Registering Users ===");
        // controller.handleRegister("Alice", "alice@example.com");
        // controller.handleRegister("Bob", "bob@example.com");
        // controller.handleRegister("Charlie", "charlie@example.com");

        // System.out.println("\n=== Listing All Users ===");
        // controller.handleListUsers();

        // db.disconnect();
    }
}
