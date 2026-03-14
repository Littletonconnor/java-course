/**
 * Exercise 01 - Tight Coupling: Identify and Refactor
 *
 * Part A: The code below is tightly coupled. Identify why it's problematic.
 * Part B: Refactor it to use interfaces and constructor injection.
 *
 * The tightly coupled version creates its own dependencies internally.
 * The refactored version should:
 * - Define interfaces for WeatherApi and NotificationSender
 * - Accept dependencies through the constructor
 * - Be testable with fake/mock implementations
 *
 * Example of the refactored usage:
 *   WeatherApi api = new OpenWeatherApi();
 *   NotificationSender sender = new EmailSender();
 *   WeatherAlertService service = new WeatherAlertService(api, sender);
 *   service.checkAndAlert("New York");
 */

public class Exercise01 {

    // =====================================================
    // PART A: Tightly Coupled Version (DO NOT USE IN PRODUCTION)
    // =====================================================

    // This class is tightly coupled - it creates its own dependencies.
    // What problems do you see?
    static class TightlyCoupledWeatherService {
        public void checkAndAlert(String city) {
            // Problem: Hardcoded dependency - can't swap for testing or different provider
            // OpenWeatherApiClient api = new OpenWeatherApiClient("hardcoded-api-key");
            // double temp = api.getTemperature(city);

            // Problem: Hardcoded dependency - can't test without sending real emails
            // SmtpEmailClient emailer = new SmtpEmailClient("smtp.example.com", 587);
            // if (temp > 100) {
            //     emailer.send("admin@example.com", "Heat alert in " + city);
            // }

            System.out.println("This class has hidden, hardcoded dependencies.");
            System.out.println("It's hard to test, hard to change, and fragile.");
        }
    }

    // =====================================================
    // PART B: Refactor to use interfaces and constructor injection
    // =====================================================

    // TODO: Define the WeatherApi interface
    //   - double getTemperature(String city)
    //   - String getProviderName()

    // TODO: Define the NotificationSender interface
    //   - void send(String recipient, String message)
    //   - String getSenderType()

    // TODO: Implement OpenWeatherApi (implements WeatherApi)
    //   - Constructor takes apiKey
    //   - getTemperature() prints "Fetching temp from OpenWeather for <city>"
    //     and returns a simulated temperature (e.g., 85.0)
    //   - getProviderName() returns "OpenWeather"

    // TODO: Implement EmailSender (implements NotificationSender)
    //   - Constructor takes smtpHost
    //   - send() prints "[EMAIL via <host>] To: <recipient> - <message>"
    //   - getSenderType() returns "Email"

    // TODO: Implement SmsSender (implements NotificationSender)
    //   - Constructor takes phoneNumber
    //   - send() prints "[SMS to <phoneNumber>] <message>"
    //   - getSenderType() returns "SMS"

    // TODO: Create WeatherAlertService (refactored, loosely coupled)
    //   - Constructor takes WeatherApi and NotificationSender (injection!)
    //   - checkAndAlert(String city, String recipient, double threshold):
    //       Gets temperature from API
    //       If temp > threshold, sends notification
    //       Returns whether an alert was sent

    public static void main(String[] args) {
        // TODO: Uncomment after implementing

        // // Wire up with email notifications
        // WeatherApi api = new OpenWeatherApi("my-api-key");
        // NotificationSender emailSender = new EmailSender("smtp.example.com");
        // WeatherAlertService service1 = new WeatherAlertService(api, emailSender);
        // service1.checkAndAlert("Phoenix", "admin@example.com", 80.0);

        // System.out.println();

        // // Swap to SMS notifications - no changes to WeatherAlertService needed!
        // NotificationSender smsSender = new SmsSender("+1-555-0123");
        // WeatherAlertService service2 = new WeatherAlertService(api, smsSender);
        // service2.checkAndAlert("Phoenix", "on-call-engineer", 80.0);
    }
}
