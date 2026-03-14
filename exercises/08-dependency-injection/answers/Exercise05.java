/**
 * Exercise 05 - ANSWER: Named Bindings - Multiple Database Connections
 */

// import com.google.inject.*;
// import com.google.inject.name.*;

import java.util.*;

public class Exercise05 {

    interface DataSource {
        String getUrl();
        String query(String sql);
        void execute(String sql);
    }

    static class SimpleDataSource implements DataSource {
        private final String url;

        public SimpleDataSource(String url) {
            this.url = url;
        }

        @Override
        public String getUrl() { return url; }

        @Override
        public String query(String sql) {
            System.out.println("Querying [" + url + "]: " + sql);
            return "ResultSet from " + url;
        }

        @Override
        public void execute(String sql) {
            System.out.println("Executing [" + url + "]: " + sql);
        }
    }

    static class UserRepository {
        private final DataSource readDs;
        private final DataSource writeDs;

        // In Guice, these would be annotated:
        // @Inject
        // public UserRepository(@Named("read") DataSource readDs, @Named("write") DataSource writeDs)
        public UserRepository(DataSource readDs, DataSource writeDs) {
            this.readDs = readDs;
            this.writeDs = writeDs;
        }

        public String findAll() {
            return readDs.query("SELECT * FROM users");
        }

        public String findById(String id) {
            return readDs.query("SELECT * FROM users WHERE id = " + id);
        }

        public void save(String name) {
            writeDs.execute("INSERT INTO users (name) VALUES ('" + name + "')");
        }

        public void delete(String id) {
            writeDs.execute("DELETE FROM users WHERE id = " + id);
        }
    }

    // Guice Module (uncomment when Guice is available):
    // static class DatabaseModule extends AbstractModule {
    //     @Override
    //     protected void configure() {
    //         bind(DataSource.class)
    //             .annotatedWith(Names.named("read"))
    //             .toInstance(new SimpleDataSource("jdbc:postgresql://read-replica:5432/mydb"));
    //         bind(DataSource.class)
    //             .annotatedWith(Names.named("write"))
    //             .toInstance(new SimpleDataSource("jdbc:postgresql://primary:5432/mydb"));
    //     }
    // }

    public static void main(String[] args) {
        // Manual DI version (equivalent to what Guice would do)
        DataSource readDs = new SimpleDataSource("jdbc:postgresql://read-replica:5432/mydb");
        DataSource writeDs = new SimpleDataSource("jdbc:postgresql://primary:5432/mydb");
        UserRepository repo = new UserRepository(readDs, writeDs);

        System.out.println("=== Read Operations (go to read replica) ===");
        repo.findAll();
        repo.findById("42");
        System.out.println();

        System.out.println("=== Write Operations (go to primary) ===");
        repo.save("Alice");
        repo.delete("7");
        System.out.println();

        System.out.println("Notice how reads go to the read-replica and writes go to primary.");
        System.out.println("With @Named bindings in Guice, this wiring happens automatically.");
    }
}
