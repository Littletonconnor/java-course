/**
 * Exercise 02 - ANSWER: Temperature Converter
 *
 * Demonstrates method definition, parameters, return values, and calling
 * methods from main(). Uses the standard Fahrenheit/Celsius conversion formulas.
 */
public class Exercise02 {

    /**
     * Converts a temperature from Fahrenheit to Celsius.
     * Formula: C = (F - 32) * 5 / 9
     *
     * We use 5.0 / 9.0 (not 5 / 9) to avoid integer division, which would
     * give 0 instead of 0.5556.
     */
    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5.0 / 9.0;
    }

    /**
     * Converts a temperature from Celsius to Fahrenheit.
     * Formula: F = C * 9 / 5 + 32
     */
    public static double celsiusToFahrenheit(double celsius) {
        return celsius * 9.0 / 5.0 + 32;
    }

    public static void main(String[] args) {
        // Test Fahrenheit to Celsius conversions
        System.out.println("=== Fahrenheit to Celsius ===");
        System.out.println("32.0 F = " + fahrenheitToCelsius(32) + " C");     // 0.0
        System.out.println("212.0 F = " + fahrenheitToCelsius(212) + " C");   // 100.0
        System.out.println("98.6 F = " + fahrenheitToCelsius(98.6) + " C");   // 37.0

        System.out.println();

        // Test Celsius to Fahrenheit conversions
        System.out.println("=== Celsius to Fahrenheit ===");
        System.out.println("0.0 C = " + celsiusToFahrenheit(0) + " F");      // 32.0
        System.out.println("100.0 C = " + celsiusToFahrenheit(100) + " F");  // 212.0
        System.out.println("37.0 C = " + celsiusToFahrenheit(37) + " F");    // 98.6

        System.out.println();

        // Verify round-trip conversion: F -> C -> F should give back the original
        double original = 72.0;
        double celsius = fahrenheitToCelsius(original);
        double backToF = celsiusToFahrenheit(celsius);
        System.out.println("=== Round-trip Test ===");
        System.out.println(original + " F -> " + celsius + " C -> " + backToF + " F");
    }
}
