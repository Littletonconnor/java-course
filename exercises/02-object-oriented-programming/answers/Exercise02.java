/**
 * Exercise 02 - ANSWER: Inheritance Hierarchy - Shapes
 *
 * Demonstrates inheritance: Circle and Rectangle extend Shape, each providing
 * their own implementations of area() and perimeter(). The describe() method
 * in Shape calls area() and perimeter(), which are resolved at runtime to
 * the subclass versions -- this is polymorphism at work.
 */
public class Exercise02 {

    static class Shape {
        protected String color;

        public Shape(String color) {
            this.color = color;
        }

        /** Base implementation -- subclasses override this */
        public double area() {
            return 0.0;
        }

        /** Base implementation -- subclasses override this */
        public double perimeter() {
            return 0.0;
        }

        /** Describes the shape using area() and perimeter() -- polymorphism! */
        public void describe() {
            System.out.printf("%s shape: area = %.2f, perimeter = %.2f%n",
                    color, area(), perimeter());
        }
    }

    static class Circle extends Shape {
        private double radius;

        public Circle(String color, double radius) {
            super(color); // Call Shape's constructor to set color
            this.radius = radius;
        }

        @Override
        public double area() {
            return Math.PI * radius * radius;
        }

        @Override
        public double perimeter() {
            return 2 * Math.PI * radius;
        }

        @Override
        public void describe() {
            System.out.printf("%s circle (radius=%.1f): area = %.2f, perimeter = %.2f%n",
                    color, radius, area(), perimeter());
        }
    }

    static class Rectangle extends Shape {
        private double width;
        private double height;

        public Rectangle(String color, double width, double height) {
            super(color);
            this.width = width;
            this.height = height;
        }

        @Override
        public double area() {
            return width * height;
        }

        @Override
        public double perimeter() {
            return 2 * (width + height);
        }

        @Override
        public void describe() {
            System.out.printf("%s rectangle (%.1f x %.1f): area = %.2f, perimeter = %.2f%n",
                    color, width, height, area(), perimeter());
        }
    }

    public static void main(String[] args) {
        // Create individual shapes
        Circle circle = new Circle("Red", 5.0);
        Rectangle rectangle = new Rectangle("Blue", 4.0, 6.0);

        System.out.println("=== Individual Shapes ===");
        circle.describe();
        rectangle.describe();

        // Demonstrate polymorphism: store different shapes in a Shape array
        System.out.println("\n=== Polymorphism with Shape Array ===");
        Shape[] shapes = {
            new Circle("Green", 3.0),
            new Rectangle("Yellow", 10.0, 2.5),
            new Circle("Purple", 7.0),
            new Rectangle("Orange", 5.0, 5.0)
        };

        // The same method call (describe()) produces different output
        // depending on the actual type of each shape
        for (Shape shape : shapes) {
            shape.describe();
        }
    }
}
