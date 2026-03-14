/**
 * Exercise 01 - ANSWER: Tight Coupling Refactored
 */

public class Exercise01 {

    // ========== Interfaces ==========

    interface WeatherApi {
        double getTemperature(String city);
        String getProviderName();
    }

    interface NotificationSender {
        void send(String recipient, String message);
        String getSenderType();
    }

    // ========== Implementations ==========

    static class OpenWeatherApi implements WeatherApi {
        private final String apiKey;

        public OpenWeatherApi(String apiKey) {
            this.apiKey = apiKey;
        }

        @Override
        public double getTemperature(String city) {
            System.out.println("Fetching temp from OpenWeather for " + city + " (key: " + apiKey + ")");
            // Simulated temperature
            return 85.0;
        }

        @Override
        public String getProviderName() { return "OpenWeather"; }
    }

    static class EmailSender implements NotificationSender {
        private final String smtpHost;

        public EmailSender(String smtpHost) {
            this.smtpHost = smtpHost;
        }

        @Override
        public void send(String recipient, String message) {
            System.out.println("[EMAIL via " + smtpHost + "] To: " + recipient + " - " + message);
        }

        @Override
        public String getSenderType() { return "Email"; }
    }

    static class SmsSender implements NotificationSender {
        private final String phoneNumber;

        public SmsSender(String phoneNumber) {
            this.phoneNumber = phoneNumber;
        }

        @Override
        public void send(String recipient, String message) {
            System.out.println("[SMS to " + phoneNumber + "] " + message);
        }

        @Override
        public String getSenderType() { return "SMS"; }
    }

    // ========== Loosely Coupled Service ==========

    static class WeatherAlertService {
        private final WeatherApi api;
        private final NotificationSender sender;

        // Dependencies injected through constructor
        public WeatherAlertService(WeatherApi api, NotificationSender sender) {
            this.api = api;
            this.sender = sender;
        }

        public boolean checkAndAlert(String city, String recipient, double threshold) {
            double temp = api.getTemperature(city);
            System.out.printf("Temperature in %s: %.1f (threshold: %.1f)%n", city, temp, threshold);

            if (temp > threshold) {
                String message = String.format("ALERT: Temperature in %s is %.1fF, exceeding threshold of %.1fF",
                    city, temp, threshold);
                sender.send(recipient, message);
                return true;
            } else {
                System.out.println("Temperature is within normal range. No alert sent.");
                return false;
            }
        }
    }

    public static void main(String[] args) {
        // Wire up with email notifications
        WeatherApi api = new OpenWeatherApi("my-api-key");
        NotificationSender emailSender = new EmailSender("smtp.example.com");
        WeatherAlertService service1 = new WeatherAlertService(api, emailSender);
        service1.checkAndAlert("Phoenix", "admin@example.com", 80.0);

        System.out.println();

        // Swap to SMS notifications - no changes to WeatherAlertService needed!
        NotificationSender smsSender = new SmsSender("+1-555-0123");
        WeatherAlertService service2 = new WeatherAlertService(api, smsSender);
        service2.checkAndAlert("Phoenix", "on-call-engineer", 80.0);
    }
}
