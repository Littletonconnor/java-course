import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Exercise 08 - Custom Functional Interface: Transformation Pipeline (ANSWER)
 */
public class Exercise08 {

    // Custom functional interface
    @FunctionalInterface
    interface Transformer<T, R> {
        R transform(T input);

        default <V> Transformer<T, V> andThen(Transformer<R, V> after) {
            return input -> after.transform(this.transform(input));
        }

        static <T> Transformer<T, T> identity() {
            return input -> input;
        }
    }

    /**
     * Chain a list of Object->Object functions on an input.
     */
    @SuppressWarnings("unchecked")
    public static <T> T chainTransformations(T input, List<Function<Object, Object>> steps) {
        Object result = input;
        for (Function<Object, Object> step : steps) {
            result = step.apply(result);
        }
        return (T) result;
    }

    // String transformation constants
    public static final Function<String, String> TRIM = String::trim;
    public static final Function<String, String> TO_UPPER = String::toUpperCase;
    public static final Function<String, String> TO_LOWER = String::toLowerCase;
    public static final Function<String, String> REVERSE =
        s -> new StringBuilder(s).reverse().toString();
    public static final Function<String, String> REMOVE_VOWELS =
        s -> s.replaceAll("[aeiouAEIOU]", "");
    public static final Function<String, String> EXCLAIM = s -> s + "!!!";

    /**
     * Compose multiple string functions into one using andThen.
     */
    @SafeVarargs
    public static Function<String, String> compose(Function<String, String>... functions) {
        return Arrays.stream(functions)
            .reduce(Function.identity(), Function::andThen);
    }

    /**
     * Apply a transformation to each element in a list.
     */
    public static <T, R> List<R> transformList(List<T> items, Function<T, R> transformer) {
        return items.stream()
            .map(transformer)
            .collect(Collectors.toList());
    }

    /**
     * Lift a string transformation to work on lists of strings.
     */
    public static Function<List<String>, List<String>> liftToList(
            Function<String, String> stringTransform) {
        return list -> list.stream()
            .map(stringTransform)
            .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        System.out.println("=== Custom Transformer Interface ===");
        Transformer<String, Integer> length = String::length;
        Transformer<Integer, String> toHex = Integer::toHexString;
        Transformer<String, String> lengthAsHex = length.andThen(toHex);
        System.out.println("\"Hello\" -> length -> hex = " + lengthAsHex.transform("Hello"));

        Transformer<String, String> identity = Transformer.identity();
        System.out.println("identity(\"test\") = " + identity.transform("test"));

        System.out.println("\n=== Function Composition ===");
        Function<String, String> shoutReversed = compose(TRIM, TO_UPPER, REVERSE, EXCLAIM);
        System.out.println("compose(TRIM, TO_UPPER, REVERSE, EXCLAIM):");
        System.out.println("  \"  Hello World  \" -> \"" + shoutReversed.apply("  Hello World  ") + "\"");

        System.out.println("\n=== Individual Transformations ===");
        String input = "  Hello, World!  ";
        System.out.println("Input: \"" + input + "\"");
        System.out.println("TRIM:          \"" + TRIM.apply(input) + "\"");
        System.out.println("TO_UPPER:      \"" + TO_UPPER.apply(input) + "\"");
        System.out.println("REVERSE:       \"" + REVERSE.apply(input) + "\"");
        System.out.println("REMOVE_VOWELS: \"" + REMOVE_VOWELS.apply(input) + "\"");

        System.out.println("\n=== Transform List ===");
        List<String> names = List.of("  alice  ", "  BOB  ", "  Charlie  ");
        System.out.println("Input:  " + names);
        System.out.println("Output: " + transformList(names, TRIM.andThen(TO_LOWER)));

        System.out.println("\n=== Lift to List ===");
        Function<List<String>, List<String>> upperAll = liftToList(TO_UPPER);
        List<String> words = List.of("hello", "functional", "java");
        System.out.println("Input:  " + words);
        System.out.println("Output: " + upperAll.apply(words));

        System.out.println("\n=== Chain Transformations ===");
        @SuppressWarnings("unchecked")
        List<Function<Object, Object>> steps = List.of(
            o -> ((String) o).trim(),
            o -> ((String) o).toUpperCase(),
            o -> ((String) o).length()
        );
        Object result = chainTransformations("  hello world  ", steps);
        System.out.println("\"  hello world  \" -> trim -> toUpper -> length = " + result);
    }
}
