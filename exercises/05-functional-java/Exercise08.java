import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Exercise 08 - Custom Functional Interface: Transformation Pipeline
 *
 * Define a Transformer<T, R> interface and implement a pipeline that
 * chains multiple transformations together.
 *
 * Learning objectives:
 * - Defining custom functional interfaces with @FunctionalInterface
 * - Implementing default methods on functional interfaces
 * - Building a fluent pipeline API
 * - Composing transformations
 */
public class Exercise08 {

    // ========================================================================
    // TODO: Define a Transformer<T, R> functional interface
    //
    // It should:
    // - Be annotated with @FunctionalInterface
    // - Have an abstract method: R transform(T input)
    // - Have a default method: <V> Transformer<T, V> andThen(Transformer<R, V> after)
    //   that returns a new Transformer which applies this transformer first,
    //   then the "after" transformer to the result
    // - Have a static method: <T> Transformer<T, T> identity()
    //   that returns a transformer which returns its input unchanged
    // ========================================================================


    // ========================================================================
    // TODO: Create a Pipeline<T> class that chains transformations
    //
    // The pipeline should:
    // - Store a list of Transformer<Object, Object> steps (use raw types internally)
    // - Have a static factory: <T> Pipeline<T> of(Class<T> inputType)
    //   (the inputType parameter is just for type safety at the call site)
    // - Have a method: <R> Pipeline<R> addStep(Transformer<T, R> step)
    //   that adds a transformation step and returns a new Pipeline
    //   (this is tricky with generics -- a simpler approach is fine)
    // - Have a method: Object execute(T input)
    //   that runs all steps in sequence and returns the final result
    //
    // A simpler alternative: just implement a static method that takes
    // an input and a list of Functions and chains them together.
    // ========================================================================


    /**
     * Simpler alternative to the Pipeline class: chain a list of functions.
     *
     * Apply each function in sequence to the input.
     * The output of one function becomes the input of the next.
     */
    @SuppressWarnings("unchecked")
    public static <T> T chainTransformations(T input, List<Function<Object, Object>> steps) {
        // TODO: Use a loop or reduce to chain the transformations
        // Start with the input, apply each step in order
        return null;
    }

    // ========================================================================
    // String transformation examples to use with the pipeline
    // ========================================================================

    /** Trims whitespace from a string */
    public static final Function<String, String> TRIM = String::trim;

    /** Converts a string to uppercase */
    public static final Function<String, String> TO_UPPER = String::toUpperCase;

    /** Converts a string to lowercase */
    public static final Function<String, String> TO_LOWER = String::toLowerCase;

    /** Reverses a string */
    public static final Function<String, String> REVERSE = s -> new StringBuilder(s).reverse().toString();

    /** Removes all vowels from a string */
    public static final Function<String, String> REMOVE_VOWELS = s -> s.replaceAll("[aeiouAEIOU]", "");

    /** Adds exclamation marks */
    public static final Function<String, String> EXCLAIM = s -> s + "!!!";

    /**
     * Create a composed function that applies multiple string transformations
     * in sequence. Use Function.andThen() to chain them.
     */
    @SafeVarargs
    public static Function<String, String> compose(Function<String, String>... functions) {
        // TODO: Use Arrays.stream and reduce to compose all functions
        // Hint: Start with Function.identity() and use andThen()
        //   Arrays.stream(functions).reduce(Function.identity(), Function::andThen)
        return null;
    }

    /**
     * Apply a transformation to each element in a list and collect results.
     */
    public static <T, R> List<R> transformList(List<T> items, Function<T, R> transformer) {
        // TODO: Use stream().map().collect()
        return null;
    }

    /**
     * Create a function that transforms a list of strings by applying
     * a string transformation to each element.
     *
     * This is a higher-order function: it takes a function and returns a function.
     */
    public static Function<List<String>, List<String>> liftToList(
            Function<String, String> stringTransform) {
        // TODO: Return a function that applies stringTransform to each element
        // Hint: return list -> list.stream().map(stringTransform).collect(...)
        return null;
    }

    public static void main(String[] args) {
        System.out.println("=== Function Composition ===");

        // Test compose
        Function<String, String> shoutReversed = compose(TRIM, TO_UPPER, REVERSE, EXCLAIM);
        if (shoutReversed != null) {
            System.out.println("compose(TRIM, TO_UPPER, REVERSE, EXCLAIM):");
            System.out.println("  \"  Hello World  \" -> \"" + shoutReversed.apply("  Hello World  ") + "\"");
        } else {
            System.out.println("  compose() not yet implemented");
        }

        System.out.println();

        // Test individual transformations
        System.out.println("=== Individual Transformations ===");
        String input = "  Hello, World!  ";
        System.out.println("Input: \"" + input + "\"");
        System.out.println("TRIM:          \"" + TRIM.apply(input) + "\"");
        System.out.println("TO_UPPER:      \"" + TO_UPPER.apply(input) + "\"");
        System.out.println("REVERSE:       \"" + REVERSE.apply(input) + "\"");
        System.out.println("REMOVE_VOWELS: \"" + REMOVE_VOWELS.apply(input) + "\"");

        System.out.println();

        // Test transformList
        System.out.println("=== Transform List ===");
        List<String> names = List.of("  alice  ", "  BOB  ", "  Charlie  ");
        var cleaned = transformList(names, TRIM.andThen(TO_LOWER));
        System.out.println("Input:  " + names);
        System.out.println("Output: " + (cleaned != null ? cleaned : "Not yet implemented"));

        System.out.println();

        // Test liftToList
        System.out.println("=== Lift to List ===");
        Function<List<String>, List<String>> upperAll = liftToList(TO_UPPER);
        if (upperAll != null) {
            List<String> words = List.of("hello", "functional", "java");
            System.out.println("Input:  " + words);
            System.out.println("Output: " + upperAll.apply(words));
        } else {
            System.out.println("  liftToList() not yet implemented");
        }

        System.out.println();

        // Test chainTransformations
        System.out.println("=== Chain Transformations ===");
        @SuppressWarnings("unchecked")
        List<Function<Object, Object>> steps = List.of(
            o -> ((String) o).trim(),
            o -> ((String) o).toUpperCase(),
            o -> ((String) o).length()
        );
        Object result = chainTransformations("  hello world  ", steps);
        System.out.println("\"  hello world  \" -> trim -> toUpper -> length = "
            + (result != null ? result : "Not yet implemented"));
    }
}
