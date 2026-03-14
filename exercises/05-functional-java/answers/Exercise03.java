import java.util.*;
import java.util.stream.Collectors;

/**
 * Exercise 03 - Stream Transformations (ANSWER)
 */
public class Exercise03 {

    public static List<String> toUpperCase(List<String> strings) {
        return strings.stream()
            .map(String::toUpperCase)
            .collect(Collectors.toList());
    }

    public static List<String> filterByMinLength(List<String> strings, int minLength) {
        return strings.stream()
            .filter(s -> s.length() > minLength)
            .collect(Collectors.toList());
    }

    public static List<String> sortCaseInsensitive(List<String> strings) {
        return strings.stream()
            .sorted(String.CASE_INSENSITIVE_ORDER)
            .collect(Collectors.toList());
    }

    public static List<String> transformPipeline(List<String> strings, int minLength) {
        return strings.stream()
            .filter(s -> s.length() > minLength)
            .map(String::toUpperCase)
            .sorted()
            .collect(Collectors.toList());
    }

    public static List<String> uniqueCaseInsensitive(List<String> strings) {
        Set<String> seen = new HashSet<>();
        return strings.stream()
            .filter(s -> seen.add(s.toLowerCase()))
            .collect(Collectors.toList());
    }

    public static String cleanAndJoin(List<String> strings) {
        return strings.stream()
            .filter(s -> s != null && !s.isBlank())
            .map(String::trim)
            .map(s -> s.substring(0, 1).toUpperCase() + s.substring(1).toLowerCase())
            .collect(Collectors.joining(", "));
    }

    public static List<String> uniqueCharactersSorted(List<String> strings) {
        return strings.stream()
            .flatMap(s -> Arrays.stream(s.split("")))
            .filter(c -> !c.isEmpty())
            .map(String::toLowerCase)
            .distinct()
            .sorted()
            .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<String> words = List.of(
            "banana", "Apple", "cherry", "Date", "elderberry", "FIG", "grape"
        );

        System.out.println("Original: " + words);

        System.out.println("\n=== To Uppercase ===");
        System.out.println(toUpperCase(words));

        System.out.println("\n=== Filter by Min Length (5) ===");
        System.out.println(filterByMinLength(words, 5));

        System.out.println("\n=== Sort Case-Insensitive ===");
        System.out.println(sortCaseInsensitive(words));

        System.out.println("\n=== Full Pipeline (length > 4, uppercase, sorted) ===");
        System.out.println(transformPipeline(words, 4));

        System.out.println("\n=== Unique Case-Insensitive ===");
        List<String> dupes = List.of("Hello", "world", "HELLO", "World", "java", "JAVA");
        System.out.println("Input:  " + dupes);
        System.out.println("Output: " + uniqueCaseInsensitive(dupes));

        System.out.println("\n=== Clean and Join ===");
        List<String> messy = List.of("  hello ", "", "  ", "world  ", " java ");
        System.out.println("Input:  " + messy);
        System.out.println("Output: \"" + cleanAndJoin(messy) + "\"");

        System.out.println("\n=== Unique Characters Sorted ===");
        List<String> chars = List.of("hello", "world");
        System.out.println("Input:  " + chars);
        System.out.println("Output: " + uniqueCharactersSorted(chars));
    }
}
