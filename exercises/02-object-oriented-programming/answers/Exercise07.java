/**
 * Exercise 07 - ANSWER: Abstract Class - Vehicle Hierarchy
 *
 * Demonstrates abstract classes: Vehicle defines the template (both concrete
 * and abstract methods). Car and Bicycle provide implementations for the
 * abstract methods. You cannot create a Vehicle directly -- only its
 * concrete subclasses.
 */
public class Exercise07 {

    static abstract class Vehicle {
        protected String make;
        protected String model;
        protected int year;

        public Vehicle(String make, String model, int year) {
            this.make = make;
            this.model = model;
            this.year = year;
        }

        /** Concrete method -- all vehicles share this implementation */
        public String getDescription() {
            return year + " " + make + " " + model;
        }

        /** Abstract method -- each subclass must define its own fuel type */
        public abstract String fuelType();

        /** Abstract method -- each subclass must define its own max speed */
        public abstract int maxSpeed();

        /** Concrete method that uses both concrete and abstract methods */
        @Override
        public String toString() {
            return getDescription() + " [fuel: " + fuelType()
                    + ", max speed: " + maxSpeed() + " mph]";
        }
    }

    static class Car extends Vehicle {
        private int horsepower;

        public Car(String make, String model, int year, int horsepower) {
            super(make, model, year);
            this.horsepower = horsepower;
        }

        @Override
        public String fuelType() {
            return "Gasoline";
        }

        @Override
        public int maxSpeed() {
            // Simplified calculation: higher horsepower = higher speed
            return (int) (horsepower * 0.8);
        }
    }

    static class Bicycle extends Vehicle {
        private int gears;

        public Bicycle(String make, String model, int year, int gears) {
            super(make, model, year);
            this.gears = gears;
        }

        @Override
        public String fuelType() {
            return "Human Power";
        }

        @Override
        public int maxSpeed() {
            // Simplified: more gears = slightly higher max speed
            return gears * 3;
        }
    }

    public static void main(String[] args) {
        // Create specific vehicles
        Car car = new Car("Toyota", "Camry", 2023, 203);
        Bicycle bike = new Bicycle("Trek", "FX3", 2023, 21);

        // Print each vehicle (uses toString() which calls both concrete and abstract methods)
        System.out.println("=== Individual Vehicles ===");
        System.out.println(car);
        System.out.println(bike);

        // Access specific methods
        System.out.println("\n=== Vehicle Details ===");
        System.out.println(car.getDescription() + " runs on " + car.fuelType()
                + " and goes up to " + car.maxSpeed() + " mph");
        System.out.println(bike.getDescription() + " runs on " + bike.fuelType()
                + " and goes up to " + bike.maxSpeed() + " mph");

        // Polymorphism with abstract class
        System.out.println("\n=== Polymorphism with Vehicle Array ===");
        Vehicle[] vehicles = {
            new Car("Honda", "Civic", 2022, 158),
            new Bicycle("Giant", "Escape", 2023, 24),
            new Car("Ford", "Mustang", 2023, 450),
            new Bicycle("Cannondale", "Quick", 2022, 18)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v);
        }

        // This would be a compile error because Vehicle is abstract:
        // Vehicle v = new Vehicle("Test", "Test", 2023);
        // Error: Cannot instantiate the type Vehicle
    }
}
