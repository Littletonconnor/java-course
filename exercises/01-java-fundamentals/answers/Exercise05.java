/**
 * Exercise 05 - ANSWER: String Reversal
 *
 * We reverse a string by building a new string character by character,
 * iterating from the last character to the first. We use StringBuilder
 * for efficiency (though not its reverse() method, as the exercise forbids it).
 *
 * Why StringBuilder? String concatenation in a loop creates a new String object
 * on every iteration, which is wasteful. StringBuilder modifies a buffer in place.
 */
public class Exercise05 {

    /**
     * Reverses the given string by iterating from end to start
     * and appending each character to a StringBuilder.
     */
    public static String reverseString(String input) {
        StringBuilder reversed = new StringBuilder();

        // Walk backwards through the string
        for (int i = input.length() - 1; i >= 0; i--) {
            reversed.append(input.charAt(i));
        }

        return reversed.toString();
    }

    public static void main(String[] args) {
        // Test with various strings
        String[] testCases = {"hello", "Java", "racecar", "", "a"};

        for (String test : testCases) {
            String result = reverseString(test);
            System.out.println("\"" + test + "\" reversed is \"" + result + "\"");
        }

        // Expected output:
        // "hello" reversed is "olleh"
        // "Java" reversed is "avaJ"
        // "racecar" reversed is "racecar"
        // "" reversed is ""
        // "a" reversed is "a"
    }
}
