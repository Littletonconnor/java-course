/**
 * Exercise 05 - ANSWER: Polymorphism - Animal Hierarchy
 *
 * Demonstrates polymorphism: we store Dog, Cat, and Cow objects in an Animal[]
 * array and call speak() on each. Even though the variable type is Animal,
 * Java calls the correct overridden version of speak() for each actual type.
 * This is called "dynamic dispatch" or "runtime polymorphism."
 */
public class Exercise05 {

    static class Animal {
        protected String name;

        public Animal(String name) {
            this.name = name;
        }

        /** Default speak -- subclasses override this */
        public String speak() {
            return "...";
        }

        public String getName() {
            return name;
        }
    }

    static class Dog extends Animal {
        public Dog(String name) {
            super(name);
        }

        @Override
        public String speak() {
            return "Woof! Woof!";
        }
    }

    static class Cat extends Animal {
        public Cat(String name) {
            super(name);
        }

        @Override
        public String speak() {
            return "Meow!";
        }
    }

    static class Cow extends Animal {
        public Cow(String name) {
            super(name);
        }

        @Override
        public String speak() {
            return "Moo!";
        }
    }

    // Bonus: adding a new animal type is easy and requires no changes to existing code
    static class Duck extends Animal {
        public Duck(String name) {
            super(name);
        }

        @Override
        public String speak() {
            return "Quack!";
        }
    }

    public static void main(String[] args) {
        // Create an array of Animal references containing different animal types
        // This is polymorphism: different types stored through a common superclass
        Animal[] animals = {
            new Dog("Buddy"),
            new Cat("Whiskers"),
            new Cow("Bessie"),
            new Duck("Donald"),
            new Dog("Rex")
        };

        // Loop through and call speak() on each
        // Java determines which speak() to call at RUNTIME based on the actual type
        System.out.println("=== Animal Roll Call ===");
        for (Animal animal : animals) {
            System.out.println(animal.getName() + " says: " + animal.speak());
        }

        // Demonstrate that the variable type is Animal, but behavior is specific
        System.out.println("\n=== Demonstrating Dynamic Dispatch ===");
        Animal myPet = new Dog("Spot");      // Variable type is Animal
        System.out.println(myPet.speak());    // But Dog's speak() is called: "Woof! Woof!"

        myPet = new Cat("Mittens");           // Now it refers to a Cat
        System.out.println(myPet.speak());    // Cat's speak() is called: "Meow!"
    }
}
