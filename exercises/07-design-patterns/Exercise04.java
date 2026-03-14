/**
 * Exercise 04 - Observer Pattern: Weather Station
 *
 * Build a weather station that notifies multiple display units when weather
 * data changes. Displays include current conditions, statistics, and forecast.
 *
 * Requirements:
 * - Define a WeatherObserver interface with: update(double temp, double humidity, double pressure)
 * - Create a WeatherStation (subject) that:
 *     - Maintains a list of observers
 *     - Has addObserver(), removeObserver() methods
 *     - Has setMeasurements() that updates data and notifies all observers
 * - Implement three observers:
 *     - CurrentConditionsDisplay: shows current temp, humidity, pressure
 *     - StatisticsDisplay: tracks and shows min/max/average temperature
 *     - ForecastDisplay: predicts weather based on pressure changes
 *
 * Example usage:
 *   WeatherStation station = new WeatherStation();
 *   station.addObserver(new CurrentConditionsDisplay());
 *   station.addObserver(new StatisticsDisplay());
 *   station.setMeasurements(80, 65, 30.4);
 */

import java.util.List;
import java.util.ArrayList;

public class Exercise04 {

    // TODO: Define WeatherObserver interface
    //   - void update(double temperature, double humidity, double pressure)
    //   - String getDisplayName()

    // TODO: Create WeatherStation class
    //   - Private list of observers
    //   - addObserver(WeatherObserver observer)
    //   - removeObserver(WeatherObserver observer)
    //   - setMeasurements(double temperature, double humidity, double pressure)
    //       -> stores the values and calls notifyObservers()
    //   - Private notifyObservers() that calls update() on each observer

    // TODO: Implement CurrentConditionsDisplay
    //   - Stores most recent temperature, humidity, pressure
    //   - update() stores the values and prints current conditions
    //   - Output: "Current Conditions: 80.0F, 65.0% humidity, 30.4 pressure"

    // TODO: Implement StatisticsDisplay
    //   - Tracks min, max, and running average temperature
    //   - update() updates statistics and prints them
    //   - Output: "Temperature Stats: Avg/72.5 Max/80.0 Min/65.0"

    // TODO: Implement ForecastDisplay
    //   - Tracks last pressure reading and current pressure
    //   - Predicts: pressure rising = "Improving weather",
    //               pressure falling = "Cooler, rainy weather",
    //               same = "More of the same"
    //   - Output: "Forecast: <prediction>"

    public static void main(String[] args) {
        // TODO: Uncomment and test after implementing

        // WeatherStation station = new WeatherStation();

        // CurrentConditionsDisplay currentDisplay = new CurrentConditionsDisplay();
        // StatisticsDisplay statsDisplay = new StatisticsDisplay();
        // ForecastDisplay forecastDisplay = new ForecastDisplay();

        // station.addObserver(currentDisplay);
        // station.addObserver(statsDisplay);
        // station.addObserver(forecastDisplay);

        // System.out.println("--- Weather Update 1 ---");
        // station.setMeasurements(80, 65, 30.4);
        // System.out.println();

        // System.out.println("--- Weather Update 2 ---");
        // station.setMeasurements(82, 70, 29.2);
        // System.out.println();

        // System.out.println("--- Weather Update 3 ---");
        // station.setMeasurements(78, 90, 29.4);
        // System.out.println();

        // // Remove an observer
        // station.removeObserver(forecastDisplay);
        // System.out.println("--- Weather Update 4 (forecast removed) ---");
        // station.setMeasurements(75, 80, 30.0);
    }
}
