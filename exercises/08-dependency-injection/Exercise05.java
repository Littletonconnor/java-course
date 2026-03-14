/**
 * Exercise 05 - Named Bindings: Multiple Database Connections
 *
 * Inject different database connections into a service using @Named annotations.
 * A read replica handles queries while a primary handles writes.
 *
 * Requirements:
 * - Define a DataSource interface: getUrl(), query(String sql), execute(String sql)
 * - Implement SimpleDataSource (takes url in constructor)
 * - Create a UserRepository that receives two DataSources:
 *     - @Named("read") for queries (SELECT)
 *     - @Named("write") for mutations (INSERT, UPDATE, DELETE)
 * - Create a Guice module that binds both named DataSources
 *
 * NOTE: If Guice is not available, implement this using manual DI to
 * demonstrate the concept of named/qualified dependencies.
 */

// import com.google.inject.*;
// import com.google.inject.name.*;

import java.util.*;

public class Exercise05 {

    // TODO: Define DataSource interface
    //   - String getUrl()
    //   - String query(String sql)  - returns a simulated result string
    //   - void execute(String sql)  - prints the SQL being executed

    // TODO: Implement SimpleDataSource
    //   - Constructor takes String url
    //   - query() prints "Querying [<url>]: <sql>" and returns "ResultSet from <url>"
    //   - execute() prints "Executing [<url>]: <sql>"

    // TODO: Create UserRepository
    //   - Constructor takes TWO DataSource parameters:
    //       @Named("read") DataSource readDs
    //       @Named("write") DataSource writeDs
    //   - findAll(): uses readDs.query("SELECT * FROM users")
    //   - findById(String id): uses readDs.query("SELECT * FROM users WHERE id = " + id)
    //   - save(String name): uses writeDs.execute("INSERT INTO users (name) VALUES ('" + name + "')")
    //   - delete(String id): uses writeDs.execute("DELETE FROM users WHERE id = " + id)

    // TODO: Create DatabaseModule extends AbstractModule
    //   - Bind @Named("read") DataSource to new SimpleDataSource("jdbc:postgresql://read-replica:5432/mydb")
    //   - Bind @Named("write") DataSource to new SimpleDataSource("jdbc:postgresql://primary:5432/mydb")
    //   Hint: bind(DataSource.class).annotatedWith(Names.named("read")).toInstance(...)

    public static void main(String[] args) {
        // TODO: Uncomment after implementing

        // With Guice:
        // Injector injector = Guice.createInjector(new DatabaseModule());
        // UserRepository repo = injector.getInstance(UserRepository.class);

        // Manual DI version:
        // DataSource readDs = new SimpleDataSource("jdbc:postgresql://read-replica:5432/mydb");
        // DataSource writeDs = new SimpleDataSource("jdbc:postgresql://primary:5432/mydb");
        // UserRepository repo = new UserRepository(readDs, writeDs);

        // System.out.println("=== Read Operations (go to read replica) ===");
        // repo.findAll();
        // repo.findById("42");
        // System.out.println();

        // System.out.println("=== Write Operations (go to primary) ===");
        // repo.save("Alice");
        // repo.delete("7");
    }
}
