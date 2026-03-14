import java.util.*;

/**
 * Exercise 01 - Lambda Basics
 *
 * Rewrite anonymous inner classes as lambda expressions. This exercise
 * helps you build fluency with lambda syntax by converting familiar
 * patterns into their more concise lambda equivalents.
 *
 * Learning objectives:
 * - Lambda expression syntax
 * - Replacing anonymous inner classes with lambdas
 * - Method references as an even shorter alternative
 */
public class Exercise01 {

    /**
     * Returns a Comparator that compares strings by their length.
     * Rewrite the anonymous inner class as a lambda.
     */
    public static Comparator<String> getStringLengthComparator() {
        // TODO: Replace this anonymous inner class with a lambda expression
        return new Comparator<String>() {
            @Override
            public int compare(String a, String b) {
                return Integer.compare(a.length(), b.length());
            }
        };
    }

    /**
     * Returns a Comparator that compares strings by length,
     * using a method reference where possible.
     */
    public static Comparator<String> getStringLengthComparatorWithMethodRef() {
        // TODO: Use Comparator.comparing() with a method reference
        // Hint: Comparator.comparing(keyExtractor) creates a comparator
        //       based on the key extracted from each element

        return null; // Replace this
    }

    /**
     * Returns a Runnable that prints the given message.
     * Rewrite the anonymous inner class as a lambda.
     */
    public static Runnable createPrinter(String message) {
        // TODO: Replace this anonymous inner class with a lambda expression
        return new Runnable() {
            @Override
            public void run() {
                System.out.println(message);
            }
        };
    }

    /**
     * Returns a Comparator that sorts strings in reverse alphabetical order.
     */
    public static Comparator<String> getReverseAlphabeticalComparator() {
        // TODO: Create a lambda that compares strings in reverse order
        // Hint: You can use String::compareTo or the compareTo method,
        //       but reverse the comparison

        return null; // Replace this
    }

    /**
     * Returns a Comparator that sorts integers by their absolute value.
     */
    public static Comparator<Integer> getAbsoluteValueComparator() {
        // TODO: Create a lambda that compares integers by their absolute value
        // Hint: Use Math.abs()

        return null; // Replace this
    }

    /**
     * Sorts a list of strings by multiple criteria:
     * 1. First by length (shorter first)
     * 2. Then alphabetically for strings of the same length
     *
     * Use Comparator chaining (thenComparing).
     */
    public static List<String> multiSort(List<String> strings) {
        // TODO: Create a compound comparator using thenComparing
        // Sort by length first, then alphabetically
        // Return a NEW sorted list (don't modify the original)

        return null; // Replace this
    }

    public static void main(String[] args) {
        List<String> words = Arrays.asList(
            "banana", "apple", "cherry", "date", "elderberry", "fig", "grape"
        );

        // Test length comparator
        System.out.println("=== Sort by Length (lambda) ===");
        List<String> sorted = new ArrayList<>(words);
        sorted.sort(getStringLengthComparator());
        System.out.println(sorted);

        // Test method reference comparator
        System.out.println("\n=== Sort by Length (method reference) ===");
        Comparator<String> comp = getStringLengthComparatorWithMethodRef();
        if (comp != null) {
            sorted = new ArrayList<>(words);
            sorted.sort(comp);
            System.out.println(sorted);
        } else {
            System.out.println("  Not yet implemented");
        }

        // Test runnable
        System.out.println("\n=== Runnable ===");
        Runnable printer = createPrinter("Hello from a lambda!");
        printer.run();

        // Test reverse alphabetical
        System.out.println("\n=== Reverse Alphabetical ===");
        Comparator<String> reverseComp = getReverseAlphabeticalComparator();
        if (reverseComp != null) {
            sorted = new ArrayList<>(words);
            sorted.sort(reverseComp);
            System.out.println(sorted);
        } else {
            System.out.println("  Not yet implemented");
        }

        // Test absolute value comparator
        System.out.println("\n=== Sort by Absolute Value ===");
        Comparator<Integer> absComp = getAbsoluteValueComparator();
        if (absComp != null) {
            List<Integer> numbers = Arrays.asList(-5, 3, -1, 4, -2, 0);
            numbers.sort(absComp);
            System.out.println(numbers);
        } else {
            System.out.println("  Not yet implemented");
        }

        // Test multi-sort
        System.out.println("\n=== Multi-Sort (length, then alphabetical) ===");
        List<String> multiSorted = multiSort(words);
        if (multiSorted != null) {
            System.out.println(multiSorted);
        } else {
            System.out.println("  Not yet implemented");
        }
    }
}
