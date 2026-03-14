/**
 * Exercise 05 - Decorator Pattern: Coffee Ordering System
 *
 * Create a coffee ordering system where decorators add extras (milk, sugar,
 * whipped cream, etc.) to a base coffee. Each decorator modifies the
 * description and cost.
 *
 * Requirements:
 * - Define a Coffee interface with: getDescription(), getCost()
 * - Implement base coffees: Espresso ($1.99), HouseBlend ($0.89), DarkRoast ($1.49)
 * - Create an abstract CoffeeDecorator that implements Coffee and wraps another Coffee
 * - Implement decorators:
 *     - Milk: +$0.50, adds ", Milk"
 *     - Sugar: +$0.25, adds ", Sugar"
 *     - WhippedCream: +$0.75, adds ", Whipped Cream"
 *     - Caramel: +$0.60, adds ", Caramel"
 * - Decorators should be stackable (you can add multiple extras)
 *
 * Example usage:
 *   Coffee order = new WhippedCream(new Caramel(new Milk(new Espresso())));
 *   System.out.println(order.getDescription()); // "Espresso, Milk, Caramel, Whipped Cream"
 *   System.out.println(order.getCost());         // 3.84
 */

public class Exercise05 {

    // TODO: Define the Coffee interface
    //   - String getDescription()
    //   - double getCost()

    // TODO: Implement Espresso (base coffee)
    //   - getDescription() returns "Espresso"
    //   - getCost() returns 1.99

    // TODO: Implement HouseBlend (base coffee)
    //   - getDescription() returns "House Blend"
    //   - getCost() returns 0.89

    // TODO: Implement DarkRoast (base coffee)
    //   - getDescription() returns "Dark Roast"
    //   - getCost() returns 1.49

    // TODO: Create abstract CoffeeDecorator class
    //   - Implements Coffee
    //   - Has a protected Coffee field (the wrapped coffee)
    //   - Constructor takes a Coffee to wrap

    // TODO: Implement Milk decorator (+$0.50, adds ", Milk")

    // TODO: Implement Sugar decorator (+$0.25, adds ", Sugar")

    // TODO: Implement WhippedCream decorator (+$0.75, adds ", Whipped Cream")

    // TODO: Implement Caramel decorator (+$0.60, adds ", Caramel")

    public static void main(String[] args) {
        // TODO: Uncomment and test after implementing

        // // Simple espresso
        // Coffee order1 = new Espresso();
        // System.out.println(order1.getDescription() + " $" + String.format("%.2f", order1.getCost()));

        // // Espresso with milk and sugar
        // Coffee order2 = new Sugar(new Milk(new Espresso()));
        // System.out.println(order2.getDescription() + " $" + String.format("%.2f", order2.getCost()));

        // // Dark roast with double milk and whipped cream
        // Coffee order3 = new WhippedCream(new Milk(new Milk(new DarkRoast())));
        // System.out.println(order3.getDescription() + " $" + String.format("%.2f", order3.getCost()));

        // // House blend fully loaded
        // Coffee order4 = new Caramel(new WhippedCream(new Sugar(new Milk(new HouseBlend()))));
        // System.out.println(order4.getDescription() + " $" + String.format("%.2f", order4.getCost()));
    }
}
