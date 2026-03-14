import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * Exercise 06 - ANSWER: Map Grouping
 *
 * Demonstrates the "group by" pattern using a Map<Key, List<Value>>.
 * We use TreeMap so the keys (first letters) are automatically sorted.
 *
 * The key technique is computeIfAbsent(), which creates the list on demand
 * if the key is not yet present, avoiding manual null checks.
 */
public class Exercise06 {

    /**
     * Groups words by their first letter (uppercase).
     * Uses TreeMap for sorted output.
     */
    public static Map<Character, List<String>> groupByFirstLetter(List<String> words) {
        Map<Character, List<String>> groups = new TreeMap<>();

        for (String word : words) {
            if (word == null || word.isEmpty()) {
                continue; // Skip null or empty strings
            }

            // Get the first letter, uppercase for consistency
            char firstLetter = Character.toUpperCase(word.charAt(0));

            // computeIfAbsent: if the key does not exist, create a new ArrayList.
            // Then add the word to the list (whether it was just created or already existed).
            groups.computeIfAbsent(firstLetter, k -> new ArrayList<>()).add(word);
        }

        return groups;
    }

    /**
     * Prints grouped words in a readable format.
     */
    public static void printGroups(Map<Character, List<String>> groups) {
        for (Map.Entry<Character, List<String>> entry : groups.entrySet()) {
            System.out.println("  " + entry.getKey() + ": " + entry.getValue());
        }
    }

    public static void main(String[] args) {
        // Create a list of animal names
        List<String> animals = new ArrayList<>();
        animals.add("Cat");
        animals.add("Dog");
        animals.add("Elephant");
        animals.add("Ant");
        animals.add("Bear");
        animals.add("Dolphin");
        animals.add("Eagle");
        animals.add("Alligator");
        animals.add("Buffalo");
        animals.add("Cobra");
        animals.add("Deer");
        animals.add("Eel");

        System.out.println("=== Animals ===");
        System.out.println(animals);

        // Group by first letter
        Map<Character, List<String>> groups = groupByFirstLetter(animals);

        // Print the groups
        System.out.println("\n=== Grouped by First Letter ===");
        printGroups(groups);

        // Print summary
        System.out.println("\nNumber of groups: " + groups.size());

        // Show count per group
        System.out.println("\n=== Count Per Letter ===");
        for (Map.Entry<Character, List<String>> entry : groups.entrySet()) {
            System.out.println("  " + entry.getKey() + ": " + entry.getValue().size() + " animals");
        }
    }
}
