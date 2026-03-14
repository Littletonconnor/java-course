import java.util.*;
import java.util.stream.Collectors;

/**
 * Exercise 07 - FlatMap (ANSWER)
 */
public class Exercise07 {

    public static List<String> flattenToWords(List<String> sentences) {
        return sentences.stream()
            .flatMap(sentence -> Arrays.stream(sentence.split("\\W+")))
            .filter(word -> !word.isEmpty())
            .map(String::toLowerCase)
            .collect(Collectors.toList());
    }

    public static List<String> uniqueWordsSorted(List<String> sentences) {
        return sentences.stream()
            .flatMap(sentence -> Arrays.stream(sentence.split("\\W+")))
            .filter(word -> !word.isEmpty())
            .map(String::toLowerCase)
            .distinct()
            .sorted()
            .collect(Collectors.toList());
    }

    public static Map<String, Long> wordFrequency(List<String> sentences) {
        return sentences.stream()
            .flatMap(sentence -> Arrays.stream(sentence.split("\\W+")))
            .filter(word -> !word.isEmpty())
            .map(String::toLowerCase)
            .collect(Collectors.groupingBy(
                word -> word,
                TreeMap::new,
                Collectors.counting()
            ));
    }

    public static List<Integer> flattenAndFilterEvens(List<List<Integer>> nestedNumbers) {
        return nestedNumbers.stream()
            .flatMap(Collection::stream)
            .filter(n -> n % 2 == 0)
            .sorted()
            .collect(Collectors.toList());
    }

    public static List<String> allUniqueHobbies(Map<String, List<String>> personHobbies) {
        return personHobbies.values().stream()
            .flatMap(Collection::stream)
            .distinct()
            .sorted()
            .collect(Collectors.toList());
    }

    public static List<String> peopleWithHobby(Map<String, List<String>> personHobbies,
                                                String hobby) {
        return personHobbies.entrySet().stream()
            .filter(entry -> entry.getValue().contains(hobby))
            .map(Map.Entry::getKey)
            .sorted()
            .collect(Collectors.toList());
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
        System.out.println(flattenToWords(sentences));

        System.out.println("\n=== Unique Words (Sorted) ===");
        System.out.println(uniqueWordsSorted(sentences));

        System.out.println("\n=== Word Frequency ===");
        wordFrequency(sentences).forEach((word, count) ->
            System.out.println("  " + word + ": " + count));

        System.out.println("\n=== Flatten & Filter Evens ===");
        List<List<Integer>> nested = List.of(
            List.of(1, 2, 3, 4),
            List.of(5, 6, 7, 8),
            List.of(9, 10, 11, 12)
        );
        System.out.println(flattenAndFilterEvens(nested));

        System.out.println("\n=== Hobbies ===");
        Map<String, List<String>> hobbies = Map.of(
            "Alice", List.of("Reading", "Hiking", "Cooking"),
            "Bob", List.of("Gaming", "Hiking", "Photography"),
            "Charlie", List.of("Cooking", "Gaming", "Reading"),
            "Diana", List.of("Hiking", "Yoga", "Photography")
        );

        System.out.println("All unique hobbies:");
        System.out.println("  " + allUniqueHobbies(hobbies));

        System.out.println("People who hike:");
        System.out.println("  " + peopleWithHobby(hobbies, "Hiking"));

        System.out.println("People who cook:");
        System.out.println("  " + peopleWithHobby(hobbies, "Cooking"));
    }
}
