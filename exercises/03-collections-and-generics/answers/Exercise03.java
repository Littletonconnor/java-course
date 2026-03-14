import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Exercise 03 - ANSWER: Word Frequency Counter
 *
 * Demonstrates HashMap for counting: the classic "frequency map" pattern.
 * The key technique is getOrDefault() which returns a default value when
 * the key is not yet in the map, avoiding NullPointerException.
 */
public class Exercise03 {

    /**
     * Counts the frequency of each word in the given text.
     * Words are normalized to lowercase with punctuation removed.
     */
    public static Map<String, Integer> countWords(String text) {
        Map<String, Integer> wordCounts = new HashMap<>();

        // Split on whitespace (one or more whitespace characters)
        String[] words = text.split("\\s+");

        for (String word : words) {
            // Normalize: lowercase and remove non-letter characters
            String cleaned = word.toLowerCase().replaceAll("[^a-zA-Z]", "");

            // Skip empty strings (could result from punctuation-only "words")
            if (cleaned.isEmpty()) {
                continue;
            }

            // Increment the count. getOrDefault returns 0 if key is not present.
            wordCounts.put(cleaned, wordCounts.getOrDefault(cleaned, 0) + 1);
        }

        return wordCounts;
    }

    /**
     * Prints all word counts, sorted by frequency (highest first).
     */
    public static void printWordCounts(Map<String, Integer> wordCounts) {
        // Convert to a list of entries so we can sort
        List<Map.Entry<String, Integer>> entries = new ArrayList<>(wordCounts.entrySet());

        // Sort by value (count) descending
        entries.sort((a, b) -> b.getValue() - a.getValue());

        for (Map.Entry<String, Integer> entry : entries) {
            System.out.printf("  %-15s %d%n", entry.getKey(), entry.getValue());
        }
    }

    public static void main(String[] args) {
        String text = "To be or not to be that is the question " +
                       "Whether tis nobler in the mind to suffer " +
                       "The slings and arrows of outrageous fortune " +
                       "Or to take arms against a sea of troubles";

        System.out.println("=== Text ===");
        System.out.println(text);

        // Count word frequencies
        Map<String, Integer> wordCounts = countWords(text);

        // Print results sorted by frequency
        System.out.println("\n=== Word Frequencies (sorted by count) ===");
        printWordCounts(wordCounts);

        // Print summary
        System.out.println("\nTotal unique words: " + wordCounts.size());

        // Look up specific words
        System.out.println("\n=== Specific Lookups ===");
        String[] lookups = {"to", "be", "the", "of", "xyz"};
        for (String word : lookups) {
            int count = wordCounts.getOrDefault(word, 0);
            System.out.println("\"" + word + "\" appears " + count + " time(s)");
        }
    }
}
