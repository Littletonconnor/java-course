/**
 * Exercise 02: Inheritance Hierarchy - Shapes
 *
 * Create a Shape base class with Circle and Rectangle subclasses.
 *
 * Requirements:
 * 1. Shape base class:
 *    - Field: color (String)
 *    - Constructor that takes color
 *    - Methods: area() and perimeter() that return 0.0 (to be overridden)
 *    - Method: describe() that prints color, area, and perimeter
 *
 * 2. Circle subclass:
 *    - Additional field: radius (double)
 *    - Constructor that takes color and radius
 *    - Override area(): PI * r^2
 *    - Override perimeter(): 2 * PI * r
 *
 * 3. Rectangle subclass:
 *    - Additional fields: width and height (double)
 *    - Constructor that takes color, width, and height
 *    - Override area(): width * height
 *    - Override perimeter(): 2 * (width + height)
 *
 * Test in main() by creating shapes and calling describe().
 */
public class Exercise02 {

    // TODO: Define the Shape class
    static class Shape {
        // TODO: color field, constructor, area(), perimeter(), describe()
    }

    // TODO: Define Circle extending Shape
    static class Circle extends Shape {
        // TODO: radius field, constructor, override area() and perimeter()
    }

    // TODO: Define Rectangle extending Shape
    static class Rectangle extends Shape {
        // TODO: width and height fields, constructor, override area() and perimeter()
    }

    public static void main(String[] args) {
        // TODO: Create a Circle with color "red" and radius 5.0
        // TODO: Create a Rectangle with color "blue", width 4.0, height 6.0
        // TODO: Call describe() on each
        // TODO: Store both in a Shape array and iterate, calling describe()

        // Expected output (approximately):
        // Red circle: area = 78.54, perimeter = 31.42
        // Blue rectangle: area = 24.0, perimeter = 20.0
    }
}
