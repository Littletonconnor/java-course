/**
 * Exercise 03 - Guice Basics: Configure with Guice Modules and @Inject
 *
 * Take the application from Exercise 02 and configure it using Google Guice.
 * Replace manual wiring with a Guice module and @Inject annotations.
 *
 * Requirements:
 * - Create an AppModule extending AbstractModule
 * - Bind Database -> InMemoryDatabase
 * - Bind UserRepository -> DatabaseUserRepository
 * - Add @Inject to constructors that need injection
 * - Use Guice.createInjector() to bootstrap the application
 *
 * Dependencies needed (add to pom.xml or build.gradle):
 *   com.google.inject:guice:7.0.0
 *
 * Example:
 *   Injector injector = Guice.createInjector(new AppModule());
 *   UserController controller = injector.getInstance(UserController.class);
 *   controller.handleRegister("Alice", "alice@example.com");
 */

// NOTE: This exercise requires Google Guice on the classpath.
// If you don't have Guice available, study the code structure and
// understand how bindings work conceptually.

// import com.google.inject.*;

import java.util.*;

public class Exercise03 {

    // TODO: Create User class (same as Exercise02)

    // TODO: Define Database interface

    // TODO: Implement InMemoryDatabase
    //   (same as Exercise02)

    // TODO: Define UserRepository interface

    // TODO: Implement DatabaseUserRepository
    //   - Add @Inject annotation to the constructor
    //   - Guice will automatically provide the Database dependency

    // TODO: Create UserService
    //   - Add @Inject annotation to the constructor

    // TODO: Create UserController
    //   - Add @Inject annotation to the constructor

    // TODO: Create AppModule extends AbstractModule
    //   - Override configure()
    //   - bind(Database.class).to(InMemoryDatabase.class);
    //   - bind(UserRepository.class).to(DatabaseUserRepository.class);
    //   Note: UserService and UserController don't need explicit bindings
    //   because Guice can create concrete classes automatically if their
    //   dependencies are bound.

    public static void main(String[] args) {
        // TODO: Uncomment after implementing (requires Guice dependency)

        // Injector injector = Guice.createInjector(new AppModule());
        // UserController controller = injector.getInstance(UserController.class);

        // System.out.println("=== Guice-Wired Application ===");
        // controller.handleRegister("Alice", "alice@example.com");
        // controller.handleRegister("Bob", "bob@example.com");
        // controller.handleListUsers();

        System.out.println("This exercise requires Google Guice on the classpath.");
        System.out.println("Add com.google.inject:guice:7.0.0 to your build file.");
    }
}
