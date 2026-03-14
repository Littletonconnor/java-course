/**
 * Exercise 07 - Adapter Pattern: Temperature Sensor Adapter
 *
 * Adapt a legacy TemperatureSensor that returns Fahrenheit to work with a
 * modern WeatherSystem that expects Celsius.
 *
 * Requirements:
 * - LegacyThermometer class (provided, do not modify):
 *     - double readFahrenheit() - returns temperature in Fahrenheit
 *     - String getModelName() - returns the sensor model name
 * - Define a ModernTemperatureSensor interface:
 *     - double readCelsius()
 *     - double readKelvin()
 *     - String getSensorInfo()
 * - Create a ThermometerAdapter that:
 *     - Implements ModernTemperatureSensor
 *     - Wraps a LegacyThermometer
 *     - Converts Fahrenheit to Celsius: (F - 32) * 5/9
 *     - Converts Fahrenheit to Kelvin: (F - 32) * 5/9 + 273.15
 *     - getSensorInfo() returns "Adapted: <model name>"
 * - Create a WeatherSystem class that works with ModernTemperatureSensor:
 *     - displayTemperature(ModernTemperatureSensor sensor) - prints all readings
 *
 * Example usage:
 *   LegacyThermometer oldSensor = new LegacyThermometer("ThermoMax 3000", 98.6);
 *   ModernTemperatureSensor adapted = new ThermometerAdapter(oldSensor);
 *   WeatherSystem system = new WeatherSystem();
 *   system.displayTemperature(adapted);
 */

public class Exercise07 {

    // Provided - DO NOT MODIFY
    static class LegacyThermometer {
        private final String modelName;
        private final double temperatureF;

        public LegacyThermometer(String modelName, double temperatureF) {
            this.modelName = modelName;
            this.temperatureF = temperatureF;
        }

        public double readFahrenheit() {
            return temperatureF;
        }

        public String getModelName() {
            return modelName;
        }
    }

    // TODO: Define the ModernTemperatureSensor interface
    //   - double readCelsius()
    //   - double readKelvin()
    //   - String getSensorInfo()

    // TODO: Create ThermometerAdapter
    //   - Implements ModernTemperatureSensor
    //   - Wraps a LegacyThermometer
    //   - readCelsius(): convert F to C using (F - 32) * 5.0 / 9.0
    //   - readKelvin(): convert F to K using (F - 32) * 5.0 / 9.0 + 273.15
    //   - getSensorInfo(): return "Adapted: " + model name

    // TODO: Create WeatherSystem class
    //   - void displayTemperature(ModernTemperatureSensor sensor)
    //       Prints:
    //       "Sensor: <sensorInfo>"
    //       "Temperature: <celsius>C / <fahrenheit>F / <kelvin>K"
    //       (round to 1 decimal place)

    public static void main(String[] args) {
        // TODO: Uncomment and test after implementing

        // LegacyThermometer oldSensor1 = new LegacyThermometer("ThermoMax 3000", 98.6);
        // LegacyThermometer oldSensor2 = new LegacyThermometer("TempReader v1", 32.0);
        // LegacyThermometer oldSensor3 = new LegacyThermometer("HeatSense Pro", 212.0);

        // WeatherSystem system = new WeatherSystem();

        // // Adapt legacy sensors to work with modern system
        // ModernTemperatureSensor adapted1 = new ThermometerAdapter(oldSensor1);
        // ModernTemperatureSensor adapted2 = new ThermometerAdapter(oldSensor2);
        // ModernTemperatureSensor adapted3 = new ThermometerAdapter(oldSensor3);

        // system.displayTemperature(adapted1); // 98.6F = 37.0C
        // System.out.println();
        // system.displayTemperature(adapted2); // 32.0F = 0.0C
        // System.out.println();
        // system.displayTemperature(adapted3); // 212.0F = 100.0C
    }
}
