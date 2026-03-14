import java.util.HashSet;
import java.util.Set;

/**
 * Exercise 02: Set Operations
 *
 * Implement union, intersection, and difference of two sets.
 *
 * Requirements:
 * 1. union(Set<T> a, Set<T> b) -- returns all elements in either set
 * 2. intersection(Set<T> a, Set<T> b) -- returns only elements in BOTH sets
 * 3. difference(Set<T> a, Set<T> b) -- returns elements in a but NOT in b
 *
 * Important: Do NOT modify the original sets! Create new sets for results.
 *
 * Test with two sets of integers:
 *   Set A = {1, 2, 3, 4, 5}
 *   Set B = {4, 5, 6, 7, 8}
 *
 * Expected results:
 *   Union: {1, 2, 3, 4, 5, 6, 7, 8}
 *   Intersection: {4, 5}
 *   Difference (A - B): {1, 2, 3}
 *   Difference (B - A): {6, 7, 8}
 */
public class Exercise02 {

    /**
     * Returns the union of two sets (all elements from both).
     */
    public static <T> Set<T> union(Set<T> a, Set<T> b) {
        // TODO: Create a new set containing all elements from both a and b
        return new HashSet<>(); // Replace this
    }

    /**
     * Returns the intersection of two sets (elements in both).
     */
    public static <T> Set<T> intersection(Set<T> a, Set<T> b) {
        // TODO: Create a new set containing only elements present in both a and b
        return new HashSet<>(); // Replace this
    }

    /**
     * Returns the difference a - b (elements in a but not in b).
     */
    public static <T> Set<T> difference(Set<T> a, Set<T> b) {
        // TODO: Create a new set containing elements in a that are not in b
        return new HashSet<>(); // Replace this
    }

    public static void main(String[] args) {
        // TODO: Create Set A = {1, 2, 3, 4, 5}
        // TODO: Create Set B = {4, 5, 6, 7, 8}
        // TODO: Print both sets
        // TODO: Print union, intersection, difference(A,B), difference(B,A)
    }
}
