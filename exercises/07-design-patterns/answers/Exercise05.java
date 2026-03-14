/**
 * Exercise 05 - ANSWER: Decorator Pattern - Coffee Ordering System
 */

public class Exercise05 {

    interface Coffee {
        String getDescription();
        double getCost();
    }

    // Base coffees

    static class Espresso implements Coffee {
        @Override
        public String getDescription() { return "Espresso"; }
        @Override
        public double getCost() { return 1.99; }
    }

    static class HouseBlend implements Coffee {
        @Override
        public String getDescription() { return "House Blend"; }
        @Override
        public double getCost() { return 0.89; }
    }

    static class DarkRoast implements Coffee {
        @Override
        public String getDescription() { return "Dark Roast"; }
        @Override
        public double getCost() { return 1.49; }
    }

    // Abstract decorator

    static abstract class CoffeeDecorator implements Coffee {
        protected final Coffee coffee;

        public CoffeeDecorator(Coffee coffee) {
            this.coffee = coffee;
        }
    }

    // Concrete decorators

    static class Milk extends CoffeeDecorator {
        public Milk(Coffee coffee) { super(coffee); }

        @Override
        public String getDescription() { return coffee.getDescription() + ", Milk"; }
        @Override
        public double getCost() { return coffee.getCost() + 0.50; }
    }

    static class Sugar extends CoffeeDecorator {
        public Sugar(Coffee coffee) { super(coffee); }

        @Override
        public String getDescription() { return coffee.getDescription() + ", Sugar"; }
        @Override
        public double getCost() { return coffee.getCost() + 0.25; }
    }

    static class WhippedCream extends CoffeeDecorator {
        public WhippedCream(Coffee coffee) { super(coffee); }

        @Override
        public String getDescription() { return coffee.getDescription() + ", Whipped Cream"; }
        @Override
        public double getCost() { return coffee.getCost() + 0.75; }
    }

    static class Caramel extends CoffeeDecorator {
        public Caramel(Coffee coffee) { super(coffee); }

        @Override
        public String getDescription() { return coffee.getDescription() + ", Caramel"; }
        @Override
        public double getCost() { return coffee.getCost() + 0.60; }
    }

    public static void main(String[] args) {
        // Simple espresso
        Coffee order1 = new Espresso();
        System.out.println(order1.getDescription() + " $" + String.format("%.2f", order1.getCost()));

        // Espresso with milk and sugar
        Coffee order2 = new Sugar(new Milk(new Espresso()));
        System.out.println(order2.getDescription() + " $" + String.format("%.2f", order2.getCost()));

        // Dark roast with double milk and whipped cream
        Coffee order3 = new WhippedCream(new Milk(new Milk(new DarkRoast())));
        System.out.println(order3.getDescription() + " $" + String.format("%.2f", order3.getCost()));

        // House blend fully loaded
        Coffee order4 = new Caramel(new WhippedCream(new Sugar(new Milk(new HouseBlend()))));
        System.out.println(order4.getDescription() + " $" + String.format("%.2f", order4.getCost()));
    }
}
