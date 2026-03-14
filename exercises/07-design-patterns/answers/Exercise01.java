/**
 * Exercise 01 - ANSWER: Builder Pattern - Pizza Builder
 */

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class Exercise01 {

    static class Pizza {
        private final String size;
        private final String crust;
        private final String sauce;
        private final String cheese;
        private final List<String> toppings;

        private Pizza(Builder builder) {
            this.size = builder.size;
            this.crust = builder.crust;
            this.sauce = builder.sauce;
            this.cheese = builder.cheese;
            this.toppings = Collections.unmodifiableList(new ArrayList<>(builder.toppings));
        }

        public String getSize() { return size; }
        public String getCrust() { return crust; }
        public String getSauce() { return sauce; }
        public String getCheese() { return cheese; }
        public List<String> getToppings() { return toppings; }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(size).append(" pizza");
            if (crust != null) sb.append(" with ").append(crust).append(" crust");
            if (sauce != null) sb.append(", ").append(sauce).append(" sauce");
            if (cheese != null) sb.append(", ").append(cheese).append(" cheese");
            if (!toppings.isEmpty()) sb.append(", toppings: ").append(toppings);
            return sb.toString();
        }

        static class Builder {
            // Required
            private final String size;

            // Optional with defaults
            private String crust = null;
            private String sauce = null;
            private String cheese = null;
            private List<String> toppings = new ArrayList<>();

            public Builder(String size) {
                if (size == null || size.trim().isEmpty()) {
                    throw new IllegalArgumentException("Size is required and cannot be null or empty");
                }
                this.size = size;
            }

            public Builder crust(String crust) {
                this.crust = crust;
                return this;
            }

            public Builder sauce(String sauce) {
                this.sauce = sauce;
                return this;
            }

            public Builder cheese(String cheese) {
                this.cheese = cheese;
                return this;
            }

            public Builder addTopping(String topping) {
                this.toppings.add(topping);
                return this;
            }

            public Pizza build() {
                return new Pizza(this);
            }
        }
    }

    public static void main(String[] args) {
        Pizza pizza1 = new Pizza.Builder("Large")
            .crust("Thin")
            .sauce("Marinara")
            .cheese("Mozzarella")
            .addTopping("Mushrooms")
            .addTopping("Olives")
            .addTopping("Peppers")
            .build();
        System.out.println("Order 1: " + pizza1);

        Pizza pizza2 = new Pizza.Builder("Medium")
            .crust("Stuffed")
            .sauce("BBQ")
            .cheese("Cheddar")
            .addTopping("Chicken")
            .addTopping("Bacon")
            .build();
        System.out.println("Order 2: " + pizza2);

        // Minimal pizza - only required fields
        Pizza pizza3 = new Pizza.Builder("Small").build();
        System.out.println("Order 3: " + pizza3);

        // Should throw IllegalArgumentException
        try {
            Pizza bad = new Pizza.Builder(null).build();
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }
    }
}
