import java.util.HashSet;
import java.util.Set;

/**
 * Exercise 02 - ANSWER: Set Operations
 *
 * Demonstrates the three fundamental set operations using HashSet.
 * Each method creates a new set so the originals are never modified.
 *
 * Key insight: HashSet provides addAll (union), retainAll (intersection),
 * and removeAll (difference) -- but these modify the set in place, so we
 * always copy first.
 */
public class Exercise02 {

    /**
     * Returns the union of two sets (all elements from both).
     * We create a new set from 'a', then add all elements from 'b'.
     */
    public static <T> Set<T> union(Set<T> a, Set<T> b) {
        Set<T> result = new HashSet<>(a); // Copy all elements from a
        result.addAll(b);                  // Add all elements from b (duplicates ignored)
        return result;
    }

    /**
     * Returns the intersection of two sets (elements in both).
     * We create a new set from 'a', then retain only elements also in 'b'.
     */
    public static <T> Set<T> intersection(Set<T> a, Set<T> b) {
        Set<T> result = new HashSet<>(a); // Copy all elements from a
        result.retainAll(b);               // Keep only elements that are also in b
        return result;
    }

    /**
     * Returns the difference a - b (elements in a but not in b).
     * We create a new set from 'a', then remove all elements found in 'b'.
     */
    public static <T> Set<T> difference(Set<T> a, Set<T> b) {
        Set<T> result = new HashSet<>(a); // Copy all elements from a
        result.removeAll(b);               // Remove all elements that are also in b
        return result;
    }

    public static void main(String[] args) {
        // Create two sets
        Set<Integer> setA = new HashSet<>();
        for (int i = 1; i <= 5; i++) {
            setA.add(i);
        }

        Set<Integer> setB = new HashSet<>();
        for (int i = 4; i <= 8; i++) {
            setB.add(i);
        }

        System.out.println("Set A: " + setA);  // [1, 2, 3, 4, 5]
        System.out.println("Set B: " + setB);  // [4, 5, 6, 7, 8]

        // Perform set operations
        System.out.println("\nUnion (A | B): " + union(setA, setB));
        // [1, 2, 3, 4, 5, 6, 7, 8]

        System.out.println("Intersection (A & B): " + intersection(setA, setB));
        // [4, 5]

        System.out.println("Difference (A - B): " + difference(setA, setB));
        // [1, 2, 3]

        System.out.println("Difference (B - A): " + difference(setB, setA));
        // [6, 7, 8]

        // Verify originals are unchanged
        System.out.println("\nOriginal Set A (unchanged): " + setA);
        System.out.println("Original Set B (unchanged): " + setB);

        // Bonus: Test with Strings
        System.out.println("\n=== String Sets ===");
        Set<String> fruits1 = new HashSet<>(Set.of("apple", "banana", "cherry"));
        Set<String> fruits2 = new HashSet<>(Set.of("banana", "cherry", "date", "elderberry"));

        System.out.println("Fruits 1: " + fruits1);
        System.out.println("Fruits 2: " + fruits2);
        System.out.println("Union: " + union(fruits1, fruits2));
        System.out.println("Intersection: " + intersection(fruits1, fruits2));
        System.out.println("Difference (1-2): " + difference(fruits1, fruits2));
    }
}
