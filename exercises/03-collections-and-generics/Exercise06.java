import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * Exercise 06: Map Grouping
 *
 * Group a list of strings by their first letter into a Map<Character, List<String>>.
 *
 * Requirements:
 * 1. Complete the groupByFirstLetter(List<String> words) method:
 *    - Create a TreeMap<Character, List<String>> (TreeMap so keys are sorted)
 *    - For each word, get its first letter (uppercase)
 *    - If the map does not have a list for that letter yet, create one
 *    - Add the word to the appropriate list
 *    - Return the map
 *
 * 2. Complete the printGroups(Map<Character, List<String>> groups) method:
 *    - Print each letter and its words in a readable format
 *
 * Test with a list of animal names.
 *
 * Hint: Use map.computeIfAbsent(key, k -> new ArrayList<>()) to simplify
 *       creating lists on demand.
 */
public class Exercise06 {

    /**
     * Groups words by their first letter.
     *
     * @param words the list of words to group
     * @return a map from first letter to list of words
     */
    public static Map<Character, List<String>> groupByFirstLetter(List<String> words) {
        // TODO: Create a TreeMap
        // TODO: For each word, get first letter, add word to appropriate list
        // HINT: map.computeIfAbsent(firstLetter, k -> new ArrayList<>()).add(word);
        return new TreeMap<>(); // Replace this
    }

    /**
     * Prints the grouped words in a readable format.
     */
    public static void printGroups(Map<Character, List<String>> groups) {
        // TODO: Iterate over entries and print each group
        // Example output:
        // A: [Ant, Alligator, Armadillo]
        // B: [Bear, Buffalo]
    }

    public static void main(String[] args) {
        // TODO: Create a list of animal names
        List<String> animals = new ArrayList<>();
        // Add: "Cat", "Dog", "Elephant", "Ant", "Bear", "Dolphin", "Eagle",
        //      "Alligator", "Buffalo", "Cobra", "Deer", "Eel"

        // TODO: Group by first letter
        // TODO: Print the groups
        // TODO: Print how many groups there are
    }
}
