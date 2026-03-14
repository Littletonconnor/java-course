/**
 * Exercise 04 - @Provides and @Singleton: Configured HttpClient
 *
 * Create a Guice module that provides a configured HttpClient as a singleton.
 * Demonstrate the difference between singleton and non-singleton scoping.
 *
 * Requirements:
 * - Create a module with @Provides methods for:
 *     - HttpClient (singleton, configured with timeout and redirect policy)
 *     - RequestLogger (singleton, logs all requests)
 *     - ApiClient (NOT singleton, gets a new instance each time)
 * - ApiClient depends on HttpClient and RequestLogger
 * - Show that multiple getInstance() calls for HttpClient return the SAME instance
 * - Show that multiple getInstance() calls for ApiClient return DIFFERENT instances
 *
 * Dependencies needed:
 *   com.google.inject:guice:7.0.0
 *
 * NOTE: If Guice is not available, implement this as manual DI that demonstrates
 * the singleton concept using a simple holder pattern.
 */

// import com.google.inject.*;

import java.net.http.HttpClient;
import java.time.Duration;
import java.util.*;

public class Exercise04 {

    // TODO: Create RequestLogger class
    //   - Has a List<String> of logged messages
    //   - void log(String message) - adds to list and prints
    //   - List<String> getLogEntries() - returns logged messages
    //   - Should be a singleton (one shared logger)

    // TODO: Create ApiClient class
    //   - Constructor takes HttpClient and RequestLogger (injected)
    //   - void get(String url) - simulates a GET request, logs it
    //   - void post(String url, String body) - simulates POST, logs it
    //   - Should NOT be singleton (new instance per injection)

    // TODO: Create AppModule extends AbstractModule
    //   - @Provides @Singleton HttpClient provideHttpClient():
    //       Return HttpClient.newBuilder()
    //           .connectTimeout(Duration.ofSeconds(10))
    //           .followRedirects(HttpClient.Redirect.NORMAL)
    //           .build();
    //   - @Provides @Singleton RequestLogger provideRequestLogger():
    //       Return new RequestLogger()
    //   - ApiClient does NOT get @Singleton, so Guice creates a new one each time

    public static void main(String[] args) {
        // TODO: Uncomment after implementing (requires Guice)

        // Injector injector = Guice.createInjector(new AppModule());

        // // Singleton demonstration
        // HttpClient client1 = injector.getInstance(HttpClient.class);
        // HttpClient client2 = injector.getInstance(HttpClient.class);
        // System.out.println("Same HttpClient? " + (client1 == client2)); // true

        // RequestLogger logger1 = injector.getInstance(RequestLogger.class);
        // RequestLogger logger2 = injector.getInstance(RequestLogger.class);
        // System.out.println("Same RequestLogger? " + (logger1 == logger2)); // true

        // // Non-singleton demonstration
        // ApiClient api1 = injector.getInstance(ApiClient.class);
        // ApiClient api2 = injector.getInstance(ApiClient.class);
        // System.out.println("Same ApiClient? " + (api1 == api2)); // false

        // System.out.println();

        // // Use the API clients - they share the same logger
        // api1.get("https://api.example.com/users");
        // api2.post("https://api.example.com/orders", "{\"item\": \"widget\"}");

        // System.out.println("\nAll log entries (shared logger):");
        // logger1.getLogEntries().forEach(entry -> System.out.println("  " + entry));

        // ===== Manual DI version (no Guice needed) =====
        System.out.println("=== Manual DI Singleton Demo ===");
        System.out.println("Implement the classes above, then wire them manually:");
        System.out.println("  HttpClient client = HttpClient.newBuilder()...");
        System.out.println("  RequestLogger logger = new RequestLogger();");
        System.out.println("  ApiClient api1 = new ApiClient(client, logger);");
        System.out.println("  ApiClient api2 = new ApiClient(client, logger);");
        System.out.println("Both api1 and api2 share the same client and logger.");
    }
}
