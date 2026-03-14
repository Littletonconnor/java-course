/**
 * Exercise 04 - ANSWER: Observer Pattern - Weather Station
 */

import java.util.List;
import java.util.ArrayList;

public class Exercise04 {

    interface WeatherObserver {
        void update(double temperature, double humidity, double pressure);
        String getDisplayName();
    }

    static class WeatherStation {
        private final List<WeatherObserver> observers = new ArrayList<>();
        private double temperature;
        private double humidity;
        private double pressure;

        public void addObserver(WeatherObserver observer) {
            observers.add(observer);
        }

        public void removeObserver(WeatherObserver observer) {
            observers.remove(observer);
        }

        public void setMeasurements(double temperature, double humidity, double pressure) {
            this.temperature = temperature;
            this.humidity = humidity;
            this.pressure = pressure;
            notifyObservers();
        }

        private void notifyObservers() {
            for (WeatherObserver observer : observers) {
                observer.update(temperature, humidity, pressure);
            }
        }
    }

    static class CurrentConditionsDisplay implements WeatherObserver {
        private double temperature;
        private double humidity;
        private double pressure;

        @Override
        public void update(double temperature, double humidity, double pressure) {
            this.temperature = temperature;
            this.humidity = humidity;
            this.pressure = pressure;
            display();
        }

        @Override
        public String getDisplayName() { return "Current Conditions"; }

        private void display() {
            System.out.printf("Current Conditions: %.1fF, %.1f%% humidity, %.1f pressure%n",
                temperature, humidity, pressure);
        }
    }

    static class StatisticsDisplay implements WeatherObserver {
        private double minTemp = Double.MAX_VALUE;
        private double maxTemp = Double.MIN_VALUE;
        private double tempSum = 0;
        private int numReadings = 0;

        @Override
        public void update(double temperature, double humidity, double pressure) {
            tempSum += temperature;
            numReadings++;
            if (temperature < minTemp) minTemp = temperature;
            if (temperature > maxTemp) maxTemp = temperature;
            display();
        }

        @Override
        public String getDisplayName() { return "Statistics"; }

        private void display() {
            double avg = tempSum / numReadings;
            System.out.printf("Temperature Stats: Avg/%.1f Max/%.1f Min/%.1f%n",
                avg, maxTemp, minTemp);
        }
    }

    static class ForecastDisplay implements WeatherObserver {
        private double lastPressure = 0;
        private double currentPressure = 0;
        private boolean firstReading = true;

        @Override
        public void update(double temperature, double humidity, double pressure) {
            lastPressure = currentPressure;
            currentPressure = pressure;

            String forecast;
            if (firstReading) {
                forecast = "No forecast available yet";
                firstReading = false;
            } else if (currentPressure > lastPressure) {
                forecast = "Improving weather on the way!";
            } else if (currentPressure < lastPressure) {
                forecast = "Cooler, rainy weather ahead";
            } else {
                forecast = "More of the same";
            }
            System.out.println("Forecast: " + forecast);
        }

        @Override
        public String getDisplayName() { return "Forecast"; }
    }

    public static void main(String[] args) {
        WeatherStation station = new WeatherStation();

        CurrentConditionsDisplay currentDisplay = new CurrentConditionsDisplay();
        StatisticsDisplay statsDisplay = new StatisticsDisplay();
        ForecastDisplay forecastDisplay = new ForecastDisplay();

        station.addObserver(currentDisplay);
        station.addObserver(statsDisplay);
        station.addObserver(forecastDisplay);

        System.out.println("--- Weather Update 1 ---");
        station.setMeasurements(80, 65, 30.4);
        System.out.println();

        System.out.println("--- Weather Update 2 ---");
        station.setMeasurements(82, 70, 29.2);
        System.out.println();

        System.out.println("--- Weather Update 3 ---");
        station.setMeasurements(78, 90, 29.4);
        System.out.println();

        // Remove an observer
        station.removeObserver(forecastDisplay);
        System.out.println("--- Weather Update 4 (forecast removed) ---");
        station.setMeasurements(75, 80, 30.0);
    }
}
