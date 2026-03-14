import java.util.HashMap;
import java.util.Map;

/**
 * Exercise 03: Word Frequency Counter
 *
 * Count the occurrences of each word in a text using HashMap.
 *
 * Requirements:
 * 1. Complete the countWords(String text) method:
 *    - Split the text into words (split on whitespace)
 *    - Convert each word to lowercase
 *    - Remove punctuation from each word (keep only letters)
 *    - Count occurrences in a HashMap<String, Integer>
 *    - Ignore empty strings after cleaning
 *
 * 2. Complete the printTopWords(Map<String, Integer> wordCounts, int n) method:
 *    - Print the n most frequent words and their counts
 *    - (Hint: you can convert to a list of entries and sort)
 *
 * Test with a sample paragraph of text.
 */
public class Exercise03 {

    /**
     * Counts the frequency of each word in the given text.
     * Words are normalized to lowercase with punctuation removed.
     *
     * @param text the input text
     * @return a map of word -> count
     */
    public static Map<String, Integer> countWords(String text) {
        Map<String, Integer> wordCounts = new HashMap<>();

        // TODO: Split text into words by whitespace
        // TODO: For each word:
        //       - Convert to lowercase
        //       - Remove non-letter characters (hint: word.replaceAll("[^a-zA-Z]", ""))
        //       - Skip empty strings
        //       - Add to map or increment existing count
        // HINT: Use map.getOrDefault(key, 0) to simplify counting

        return wordCounts;
    }

    /**
     * Prints all word counts in the map.
     */
    public static void printWordCounts(Map<String, Integer> wordCounts) {
        // TODO: Iterate over the map entries and print each word and its count
        // Format: "word: count"
    }

    public static void main(String[] args) {
        String text = "To be or not to be that is the question " +
                       "Whether tis nobler in the mind to suffer " +
                       "The slings and arrows of outrageous fortune " +
                       "Or to take arms against a sea of troubles";

        // TODO: Count words in the text
        // TODO: Print all word counts
        // TODO: Print the total number of unique words
    }
}
