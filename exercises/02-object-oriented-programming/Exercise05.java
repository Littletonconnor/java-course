/**
 * Exercise 05: Polymorphism - Animal Hierarchy
 *
 * Create an Animal hierarchy with a speak() method and demonstrate
 * polymorphic behavior.
 *
 * Requirements:
 * 1. Animal base class:
 *    - Field: name (String)
 *    - Constructor that takes name
 *    - Method: speak() that returns "..."
 *    - Method: getName()
 *
 * 2. Create at least 3 subclasses that override speak():
 *    - Dog: speak() returns "Woof! Woof!"
 *    - Cat: speak() returns "Meow!"
 *    - Cow: speak() returns "Moo!"
 *
 * 3. In main():
 *    - Create an array of type Animal[] containing different animal types
 *    - Loop through the array and call speak() on each -- polymorphism in action!
 *    - Show that the correct speak() method is called for each type
 */
public class Exercise05 {

    // TODO: Define Animal base class
    static class Animal {
        // TODO: name field, constructor, speak(), getName()
    }

    // TODO: Define Dog extending Animal
    static class Dog extends Animal {
        // TODO: Constructor, override speak()
    }

    // TODO: Define Cat extending Animal
    static class Cat extends Animal {
        // TODO: Constructor, override speak()
    }

    // TODO: Define Cow extending Animal
    static class Cow extends Animal {
        // TODO: Constructor, override speak()
    }

    public static void main(String[] args) {
        // TODO: Create an Animal array with different animal types
        // Animal[] animals = { new Dog("Buddy"), new Cat("Whiskers"), ... };

        // TODO: Loop through the array and print each animal's name and speak()
        // This demonstrates polymorphism: the same method call (speak())
        // produces different results depending on the actual type

        // Expected output:
        // Buddy says: Woof! Woof!
        // Whiskers says: Meow!
        // Bessie says: Moo!
    }
}
