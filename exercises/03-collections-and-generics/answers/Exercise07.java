import java.util.Arrays;
import java.util.List;

/**
 * Exercise 07 - ANSWER: Generic Pair
 *
 * Demonstrates a multi-type-parameter generic class (Pair<A, B>) and a
 * bounded generic method (findMinMax requires T extends Comparable<T>).
 *
 * The Pair class can hold any two types, while findMinMax constrains T
 * to types that are comparable (so we can call compareTo).
 */
public class Exercise07 {

    /**
     * A generic pair that can hold two values of potentially different types.
     */
    static class Pair<A, B> {
        private A first;
        private B second;

        public Pair(A first, B second) {
            this.first = first;
            this.second = second;
        }

        public A getFirst() {
            return first;
        }

        public B getSecond() {
            return second;
        }

        @Override
        public String toString() {
            return "(" + first + ", " + second + ")";
        }
    }

    /**
     * Finds the minimum and maximum elements in a list.
     * T must implement Comparable so we can compare elements.
     *
     * @param list the list to search (must not be empty)
     * @return a Pair where first is min and second is max
     * @throws IllegalArgumentException if the list is empty
     */
    public static <T extends Comparable<T>> Pair<T, T> findMinMax(List<T> list) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("List must not be empty");
        }

        T min = list.get(0);
        T max = list.get(0);

        for (T item : list) {
            // compareTo returns negative if item < min
            if (item.compareTo(min) < 0) {
                min = item;
            }
            // compareTo returns positive if item > max
            if (item.compareTo(max) > 0) {
                max = item;
            }
        }

        return new Pair<>(min, max);
    }

    public static void main(String[] args) {
        // Test with integers
        List<Integer> numbers = Arrays.asList(5, 2, 8, 1, 9, 3, 7);
        Pair<Integer, Integer> intResult = findMinMax(numbers);
        System.out.println("Numbers: " + numbers);
        System.out.println("Min/Max: " + intResult);
        System.out.println("Min = " + intResult.getFirst() + ", Max = " + intResult.getSecond());

        // Test with doubles
        System.out.println();
        List<Double> doubles = Arrays.asList(3.14, 2.71, 1.41, 1.73);
        Pair<Double, Double> doubleResult = findMinMax(doubles);
        System.out.println("Doubles: " + doubles);
        System.out.println("Min/Max: " + doubleResult);

        // Test with strings (alphabetical order)
        System.out.println();
        List<String> words = Arrays.asList("banana", "apple", "cherry", "date");
        Pair<String, String> stringResult = findMinMax(words);
        System.out.println("Words: " + words);
        System.out.println("Min/Max: " + stringResult);
        System.out.println("First alphabetically: " + stringResult.getFirst());
        System.out.println("Last alphabetically: " + stringResult.getSecond());

        // Demonstrate Pair with different types
        System.out.println("\n=== Pair with Different Types ===");
        Pair<String, Integer> nameAge = new Pair<>("Alice", 30);
        System.out.println("Name/Age: " + nameAge);
        System.out.println("Name: " + nameAge.getFirst());
        System.out.println("Age: " + nameAge.getSecond());

        Pair<String, List<String>> personHobbies = new Pair<>(
            "Bob", Arrays.asList("reading", "hiking", "coding")
        );
        System.out.println("Person/Hobbies: " + personHobbies);

        // Test empty list exception
        System.out.println("\n=== Empty List Test ===");
        try {
            List<Integer> emptyList = Arrays.asList();
            findMinMax(emptyList);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }
    }
}
