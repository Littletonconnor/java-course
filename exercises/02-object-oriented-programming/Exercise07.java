/**
 * Exercise 07: Abstract Class - Vehicle Hierarchy
 *
 * Create an abstract Vehicle class with concrete and abstract methods,
 * then implement Car and Bicycle subclasses.
 *
 * Requirements:
 * 1. Abstract Vehicle class:
 *    - Fields: make (String), model (String), year (int)
 *    - Constructor that takes make, model, year
 *    - Concrete method: getDescription() returns "year make model"
 *    - Abstract method: fuelType() returns String (e.g., "Gasoline", "None")
 *    - Abstract method: maxSpeed() returns int (in mph)
 *    - Concrete method: toString() that uses getDescription() and fuelType()
 *
 * 2. Car extends Vehicle:
 *    - Additional field: horsepower (int)
 *    - Implements fuelType() returning "Gasoline"
 *    - Implements maxSpeed() returning horsepower * 0.8 (simplified)
 *
 * 3. Bicycle extends Vehicle:
 *    - Additional field: gears (int)
 *    - Implements fuelType() returning "Human Power"
 *    - Implements maxSpeed() returning gears * 3 (simplified)
 *
 * Test in main() by creating vehicles and calling their methods.
 * Show that you cannot instantiate Vehicle directly.
 */
public class Exercise07 {

    // TODO: Define abstract Vehicle class
    static abstract class Vehicle {
        // TODO: Fields, constructor, getDescription(), abstract fuelType(),
        //       abstract maxSpeed(), toString()
    }

    // TODO: Define Car extending Vehicle
    static class Car extends Vehicle {
        // TODO: horsepower field, constructor, implement fuelType() and maxSpeed()
    }

    // TODO: Define Bicycle extending Vehicle
    static class Bicycle extends Vehicle {
        // TODO: gears field, constructor, implement fuelType() and maxSpeed()
    }

    public static void main(String[] args) {
        // TODO: Create a Car (e.g., "Toyota", "Camry", 2023, 203)
        // TODO: Create a Bicycle (e.g., "Trek", "FX3", 2023, 21)

        // TODO: Print each vehicle (uses toString())
        // TODO: Print fuel type and max speed for each

        // TODO: Create a Vehicle array and iterate, printing each one
        //       This demonstrates polymorphism with abstract classes

        // Note: Trying to do "new Vehicle(...)" would be a compile error!
    }
}
