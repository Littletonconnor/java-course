import java.util.*;
import java.util.stream.Collectors;

/**
 * Exercise 03 - Stream Transformations
 *
 * Transform a list of strings using stream operations: uppercase, filter
 * by length, sort, and collect. Practice chaining stream operations.
 *
 * Learning objectives:
 * - Stream map() for transformations
 * - Stream filter() for selection
 * - Stream sorted() for ordering
 * - Stream collect() for gathering results
 * - Chaining operations into pipelines
 */
public class Exercise03 {

    /**
     * Convert all strings to uppercase and collect to a list.
     */
    public static List<String> toUpperCase(List<String> strings) {
        // TODO: Use stream().map().collect()
        return null;
    }

    /**
     * Filter strings that have length greater than the given minimum.
     */
    public static List<String> filterByMinLength(List<String> strings, int minLength) {
        // TODO: Use stream().filter().collect()
        return null;
    }

    /**
     * Sort strings alphabetically (case-insensitive).
     */
    public static List<String> sortCaseInsensitive(List<String> strings) {
        // TODO: Use stream().sorted() with String.CASE_INSENSITIVE_ORDER
        return null;
    }

    /**
     * Full pipeline: filter strings longer than minLength, convert to uppercase,
     * sort alphabetically, and collect to a list.
     */
    public static List<String> transformPipeline(List<String> strings, int minLength) {
        // TODO: Chain filter -> map -> sorted -> collect
        return null;
    }

    /**
     * Remove duplicates (case-insensitive) and return sorted unique values
     * in their original case (keep the first occurrence).
     *
     * For example: ["Hello", "world", "HELLO", "World"] -> ["Hello", "world"]
     *
     * Hint: Use a Set to track which lowercase versions you've seen,
     * and filter based on whether the lowercase version is new.
     */
    public static List<String> uniqueCaseInsensitive(List<String> strings) {
        // TODO: Use a stream with a stateful filter to remove case-insensitive duplicates
        // Hint: You can use a Set<String> and the filter operation:
        //   Set<String> seen = new HashSet<>();
        //   .filter(s -> seen.add(s.toLowerCase()))
        // Note: This uses a side-effect in the filter, which is generally
        // discouraged but is a useful technique to know about.
        return null;
    }

    /**
     * Given a list of strings, return a single string that:
     * 1. Filters out blank/empty strings
     * 2. Trims whitespace from each string
     * 3. Capitalizes the first letter of each string
     * 4. Joins them with ", "
     *
     * Example: ["  hello ", "", "world  ", " java "] -> "Hello, World, Java"
     */
    public static String cleanAndJoin(List<String> strings) {
        // TODO: Use a stream pipeline with filter, map, and Collectors.joining()
        return null;
    }

    /**
     * Extract all unique characters from a list of strings, sorted alphabetically.
     * Return them as a list of single-character strings.
     *
     * Example: ["hello", "world"] -> ["d", "e", "h", "l", "o", "r", "w"]
     */
    public static List<String> uniqueCharactersSorted(List<String> strings) {
        // TODO: Use flatMap to break strings into characters
        // Hint: "hello".chars() gives an IntStream
        //       or use: s -> s.split("") to split into individual character strings
        return null;
    }

    public static void main(String[] args) {
        List<String> words = List.of(
            "banana", "Apple", "cherry", "Date", "elderberry", "FIG", "grape"
        );

        System.out.println("Original: " + words);

        System.out.println("\n=== To Uppercase ===");
        var upper = toUpperCase(words);
        System.out.println(upper != null ? upper : "Not yet implemented");

        System.out.println("\n=== Filter by Min Length (5) ===");
        var filtered = filterByMinLength(words, 5);
        System.out.println(filtered != null ? filtered : "Not yet implemented");

        System.out.println("\n=== Sort Case-Insensitive ===");
        var sorted = sortCaseInsensitive(words);
        System.out.println(sorted != null ? sorted : "Not yet implemented");

        System.out.println("\n=== Full Pipeline (length > 4, uppercase, sorted) ===");
        var pipeline = transformPipeline(words, 4);
        System.out.println(pipeline != null ? pipeline : "Not yet implemented");

        System.out.println("\n=== Unique Case-Insensitive ===");
        List<String> dupes = List.of("Hello", "world", "HELLO", "World", "java", "JAVA");
        var unique = uniqueCaseInsensitive(dupes);
        System.out.println("Input:  " + dupes);
        System.out.println("Output: " + (unique != null ? unique : "Not yet implemented"));

        System.out.println("\n=== Clean and Join ===");
        List<String> messy = List.of("  hello ", "", "  ", "world  ", " java ");
        var joined = cleanAndJoin(messy);
        System.out.println("Input:  " + messy);
        System.out.println("Output: " + (joined != null ? "\"" + joined + "\"" : "Not yet implemented"));

        System.out.println("\n=== Unique Characters Sorted ===");
        List<String> chars = List.of("hello", "world");
        var uniqueChars = uniqueCharactersSorted(chars);
        System.out.println("Input:  " + chars);
        System.out.println("Output: " + (uniqueChars != null ? uniqueChars : "Not yet implemented"));
    }
}
