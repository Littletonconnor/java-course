import java.util.*;
import java.util.stream.Collectors;

/**
 * Exercise 01 - Lambda Basics (ANSWER)
 */
public class Exercise01 {

    public static Comparator<String> getStringLengthComparator() {
        return (a, b) -> Integer.compare(a.length(), b.length());
    }

    public static Comparator<String> getStringLengthComparatorWithMethodRef() {
        return Comparator.comparing(String::length);
    }

    public static Runnable createPrinter(String message) {
        return () -> System.out.println(message);
    }

    public static Comparator<String> getReverseAlphabeticalComparator() {
        return (a, b) -> b.compareTo(a);
        // Alternative: Comparator.reverseOrder()
    }

    public static Comparator<Integer> getAbsoluteValueComparator() {
        return Comparator.comparingInt(Math::abs);
        // Alternative: (a, b) -> Integer.compare(Math.abs(a), Math.abs(b))
    }

    public static List<String> multiSort(List<String> strings) {
        return strings.stream()
            .sorted(Comparator.comparingInt(String::length)
                .thenComparing(Comparator.naturalOrder()))
            .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<String> words = Arrays.asList(
            "banana", "apple", "cherry", "date", "elderberry", "fig", "grape"
        );

        System.out.println("=== Sort by Length (lambda) ===");
        List<String> sorted = new ArrayList<>(words);
        sorted.sort(getStringLengthComparator());
        System.out.println(sorted);

        System.out.println("\n=== Sort by Length (method reference) ===");
        sorted = new ArrayList<>(words);
        sorted.sort(getStringLengthComparatorWithMethodRef());
        System.out.println(sorted);

        System.out.println("\n=== Runnable ===");
        createPrinter("Hello from a lambda!").run();

        System.out.println("\n=== Reverse Alphabetical ===");
        sorted = new ArrayList<>(words);
        sorted.sort(getReverseAlphabeticalComparator());
        System.out.println(sorted);

        System.out.println("\n=== Sort by Absolute Value ===");
        List<Integer> numbers = Arrays.asList(-5, 3, -1, 4, -2, 0);
        numbers.sort(getAbsoluteValueComparator());
        System.out.println(numbers);

        System.out.println("\n=== Multi-Sort (length, then alphabetical) ===");
        System.out.println(multiSort(words));
    }
}
