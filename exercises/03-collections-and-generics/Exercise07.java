import java.util.Arrays;
import java.util.List;

/**
 * Exercise 07: Generic Pair
 *
 * Create a generic Pair<A, B> class, then write a method that finds the min
 * and max of a list, returning Pair<T, T>.
 *
 * Requirements:
 * 1. Create a generic Pair<A, B> class with:
 *    - Fields: first (A), second (B)
 *    - Constructor, getters
 *    - toString() returning "(first, second)"
 *
 * 2. Write a generic method:
 *    static <T extends Comparable<T>> Pair<T, T> findMinMax(List<T> list)
 *    - Returns a Pair where first is the minimum and second is the maximum
 *    - Throw IllegalArgumentException if the list is empty
 *
 * 3. Test with List<Integer>, List<Double>, and List<String>
 */
public class Exercise07 {

    static class Pair<A, B> {
        // TODO: Fields: first, second

        // TODO: Constructor

        // TODO: getFirst(), getSecond()

        // TODO: toString() returning "(first, second)"
    }

    /**
     * Finds the minimum and maximum elements in a list.
     *
     * @param list the list to search (must not be empty)
     * @return a Pair containing (min, max)
     * @throws IllegalArgumentException if the list is empty
     */
    public static <T extends Comparable<T>> Pair<T, T> findMinMax(List<T> list) {
        // TODO: Check for empty list and throw exception
        // TODO: Find min and max by iterating through the list
        // TODO: Return new Pair<>(min, max)
        return null; // Replace this
    }

    public static void main(String[] args) {
        // TODO: Test with a list of integers
        List<Integer> numbers = Arrays.asList(5, 2, 8, 1, 9, 3, 7);
        // Find and print min/max

        // TODO: Test with a list of doubles
        List<Double> doubles = Arrays.asList(3.14, 2.71, 1.41, 1.73);
        // Find and print min/max

        // TODO: Test with a list of strings
        List<String> words = Arrays.asList("banana", "apple", "cherry", "date");
        // Find and print min/max (alphabetical order)

        // TODO: Demonstrate Pair with different types
        // Pair<String, Integer> nameAge = new Pair<>("Alice", 30);
    }
}
