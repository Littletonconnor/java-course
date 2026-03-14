/**
 * Exercise 04 - ANSWER: @Provides and @Singleton
 */

// import com.google.inject.*;

import java.net.http.HttpClient;
import java.time.Duration;
import java.util.*;

public class Exercise04 {

    static class RequestLogger {
        private final List<String> logEntries = new ArrayList<>();

        public void log(String message) {
            String entry = "[" + java.time.LocalTime.now() + "] " + message;
            logEntries.add(entry);
            System.out.println("LOG: " + entry);
        }

        public List<String> getLogEntries() {
            return Collections.unmodifiableList(logEntries);
        }
    }

    static class ApiClient {
        private final HttpClient httpClient;
        private final RequestLogger logger;
        private final int instanceId;
        private static int nextId = 1;

        // @Inject
        public ApiClient(HttpClient httpClient, RequestLogger logger) {
            this.httpClient = httpClient;
            this.logger = logger;
            this.instanceId = nextId++;
        }

        public void get(String url) {
            logger.log("ApiClient#" + instanceId + " GET " + url);
            System.out.println("  -> Simulated GET to " + url +
                " (timeout: " + httpClient.connectTimeout().orElse(Duration.ZERO) + ")");
        }

        public void post(String url, String body) {
            logger.log("ApiClient#" + instanceId + " POST " + url + " body=" + body);
            System.out.println("  -> Simulated POST to " + url + " with body: " + body);
        }

        public int getInstanceId() { return instanceId; }
    }

    // Guice Module (uncomment when Guice is available):
    // static class AppModule extends AbstractModule {
    //     @Override
    //     protected void configure() {
    //         // ApiClient is NOT bound as singleton - new instance each time
    //     }
    //
    //     @Provides
    //     @Singleton
    //     HttpClient provideHttpClient() {
    //         return HttpClient.newBuilder()
    //             .connectTimeout(Duration.ofSeconds(10))
    //             .followRedirects(HttpClient.Redirect.NORMAL)
    //             .build();
    //     }
    //
    //     @Provides
    //     @Singleton
    //     RequestLogger provideRequestLogger() {
    //         return new RequestLogger();
    //     }
    // }

    public static void main(String[] args) {
        // Manual DI version demonstrating singleton vs non-singleton

        // Singletons - created once, shared everywhere
        HttpClient sharedClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .followRedirects(HttpClient.Redirect.NORMAL)
            .build();
        RequestLogger sharedLogger = new RequestLogger();

        // Non-singletons - new instance each time
        ApiClient api1 = new ApiClient(sharedClient, sharedLogger);
        ApiClient api2 = new ApiClient(sharedClient, sharedLogger);

        // Demonstrate singleton behavior
        System.out.println("=== Singleton Verification ===");
        System.out.println("api1 and api2 share same HttpClient? " + (api1.httpClient == api2.httpClient));
        System.out.println("api1 and api2 share same Logger? " + (api1.logger == api2.logger));
        System.out.println("api1 and api2 are same instance? " + (api1 == api2));
        System.out.println("api1 instance ID: " + api1.getInstanceId());
        System.out.println("api2 instance ID: " + api2.getInstanceId());
        System.out.println();

        // Use the API clients
        System.out.println("=== Making API Calls ===");
        api1.get("https://api.example.com/users");
        api2.post("https://api.example.com/orders", "{\"item\": \"widget\"}");
        api1.get("https://api.example.com/products");
        System.out.println();

        // All calls were logged to the SAME logger instance
        System.out.println("=== All Log Entries (shared logger) ===");
        sharedLogger.getLogEntries().forEach(entry -> System.out.println("  " + entry));
    }
}
