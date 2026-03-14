import java.util.*;
import java.util.stream.Collectors;

/**
 * Exercise 07 - FlatMap
 *
 * Given a list of sentences, produce a list of unique words sorted
 * alphabetically. Practice using flatMap to "flatten" nested structures.
 *
 * Learning objectives:
 * - flatMap() to transform one element into multiple elements
 * - Combining flatMap with other stream operations
 * - Understanding the difference between map() and flatMap()
 */
public class Exercise07 {

    /**
     * Split each sentence into words and return all words as a flat list.
     * Words should be lowercase and stripped of punctuation.
     *
     * Example input:  ["Hello, world!", "Java is great."]
     * Example output: ["hello", "world", "java", "is", "great"]
     */
    public static List<String> flattenToWords(List<String> sentences) {
        // TODO: Use flatMap to split each sentence into words
        // Hints:
        // - Split on non-word characters: sentence.split("\\W+")
        // - Arrays.stream() converts an array to a stream
        // - Convert each word to lowercase
        // - Filter out empty strings
        return null;
    }

    /**
     * Get all unique words from the sentences, sorted alphabetically.
     */
    public static List<String> uniqueWordsSorted(List<String> sentences) {
        // TODO: Build on flattenToWords logic, add distinct() and sorted()
        return null;
    }

    /**
     * Count the occurrences of each word across all sentences.
     * Return a Map<String, Long> sorted by word.
     */
    public static Map<String, Long> wordFrequency(List<String> sentences) {
        // TODO: Flatten to words, then use Collectors.groupingBy with counting()
        // For sorted output, use a TreeMap:
        //   Collectors.groupingBy(word -> word, TreeMap::new, Collectors.counting())
        return null;
    }

    /**
     * Given a list of lists of integers, flatten them into a single list
     * containing only the even numbers, sorted in ascending order.
     */
    public static List<Integer> flattenAndFilterEvens(List<List<Integer>> nestedNumbers) {
        // TODO: Use flatMap to flatten, filter for even numbers, sort, collect
        return null;
    }

    /**
     * Given a map of person -> list of hobbies, find all unique hobbies
     * sorted alphabetically.
     */
    public static List<String> allUniqueHobbies(Map<String, List<String>> personHobbies) {
        // TODO: Stream the map values, flatMap to individual hobbies,
        // get distinct values, sort, collect
        return null;
    }

    /**
     * Find people who share a specific hobby.
     * Return a list of names of people who have the given hobby.
     */
    public static List<String> peopleWithHobby(Map<String, List<String>> personHobbies,
                                                String hobby) {
        // TODO: Stream the map entries, filter by those whose hobby list
        // contains the target hobby, map to the person's name, collect
        return null;
    }

    public static void main(String[] args) {
        List<String> sentences = List.of(
            "The quick brown fox jumps over the lazy dog",
            "The dog barked at the fox",
            "Quick brown foxes are quick and clever",
            "A lazy dog sleeps all day"
        );

        System.out.println("=== Sentences ===");
        sentences.forEach(s -> System.out.println("  \"" + s + "\""));

        System.out.println("\n=== Flattened Words ===");
        var words = flattenToWords(sentences);
        System.out.println(words != null ? words : "Not yet implemented");

        System.out.println("\n=== Unique Words (Sorted) ===");
        var unique = uniqueWordsSorted(sentences);
        System.out.println(unique != null ? unique : "Not yet implemented");

        System.out.println("\n=== Word Frequency ===");
        var freq = wordFrequency(sentences);
        if (freq != null) freq.forEach((word, count) ->
            System.out.println("  " + word + ": " + count));
        else System.out.println("Not yet implemented");

        System.out.println("\n=== Flatten & Filter Evens ===");
        List<List<Integer>> nested = List.of(
            List.of(1, 2, 3, 4),
            List.of(5, 6, 7, 8),
            List.of(9, 10, 11, 12)
        );
        var evens = flattenAndFilterEvens(nested);
        System.out.println(evens != null ? evens : "Not yet implemented");

        System.out.println("\n=== Hobbies ===");
        Map<String, List<String>> hobbies = Map.of(
            "Alice", List.of("Reading", "Hiking", "Cooking"),
            "Bob", List.of("Gaming", "Hiking", "Photography"),
            "Charlie", List.of("Cooking", "Gaming", "Reading"),
            "Diana", List.of("Hiking", "Yoga", "Photography")
        );

        System.out.println("All unique hobbies:");
        var allHobbies = allUniqueHobbies(hobbies);
        System.out.println(allHobbies != null ? "  " + allHobbies : "  Not yet implemented");

        System.out.println("People who hike:");
        var hikers = peopleWithHobby(hobbies, "Hiking");
        System.out.println(hikers != null ? "  " + hikers : "  Not yet implemented");

        System.out.println("People who cook:");
        var cooks = peopleWithHobby(hobbies, "Cooking");
        System.out.println(cooks != null ? "  " + cooks : "  Not yet implemented");
    }
}
