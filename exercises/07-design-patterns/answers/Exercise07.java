/**
 * Exercise 07 - ANSWER: Adapter Pattern - Temperature Sensor Adapter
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

    interface ModernTemperatureSensor {
        double readCelsius();
        double readKelvin();
        String getSensorInfo();
    }

    static class ThermometerAdapter implements ModernTemperatureSensor {
        private final LegacyThermometer legacyThermometer;

        public ThermometerAdapter(LegacyThermometer legacyThermometer) {
            this.legacyThermometer = legacyThermometer;
        }

        @Override
        public double readCelsius() {
            return (legacyThermometer.readFahrenheit() - 32) * 5.0 / 9.0;
        }

        @Override
        public double readKelvin() {
            return readCelsius() + 273.15;
        }

        @Override
        public String getSensorInfo() {
            return "Adapted: " + legacyThermometer.getModelName();
        }
    }

    static class WeatherSystem {
        public void displayTemperature(ModernTemperatureSensor sensor) {
            System.out.println("Sensor: " + sensor.getSensorInfo());
            System.out.printf("Temperature: %.1fC / %.1fK%n",
                sensor.readCelsius(), sensor.readKelvin());
        }
    }

    public static void main(String[] args) {
        LegacyThermometer oldSensor1 = new LegacyThermometer("ThermoMax 3000", 98.6);
        LegacyThermometer oldSensor2 = new LegacyThermometer("TempReader v1", 32.0);
        LegacyThermometer oldSensor3 = new LegacyThermometer("HeatSense Pro", 212.0);

        WeatherSystem system = new WeatherSystem();

        // Adapt legacy sensors to work with modern system
        ModernTemperatureSensor adapted1 = new ThermometerAdapter(oldSensor1);
        ModernTemperatureSensor adapted2 = new ThermometerAdapter(oldSensor2);
        ModernTemperatureSensor adapted3 = new ThermometerAdapter(oldSensor3);

        system.displayTemperature(adapted1); // 98.6F = 37.0C
        System.out.println();
        system.displayTemperature(adapted2); // 32.0F = 0.0C
        System.out.println();
        system.displayTemperature(adapted3); // 212.0F = 100.0C
    }
}
