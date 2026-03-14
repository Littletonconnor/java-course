/**
 * Exercise 07 - ANSWER: Palindrome Checker
 *
 * A palindrome reads the same forwards and backwards. We make the check
 * case-insensitive by converting to lowercase first, then compare characters
 * from both ends moving toward the center.
 *
 * This approach is efficient: we only need to check half the string, and
 * we can stop early if we find a mismatch.
 */
public class Exercise07 {

    /**
     * Checks if a string is a palindrome (case-insensitive).
     * Compares characters from the outside in: first vs last, second vs second-to-last, etc.
     * If all pairs match, it is a palindrome.
     */
    public static boolean isPalindrome(String input) {
        // Convert to lowercase for case-insensitive comparison
        String lower = input.toLowerCase();

        int left = 0;
        int right = lower.length() - 1;

        // Compare characters from both ends, moving inward
        while (left < right) {
            if (lower.charAt(left) != lower.charAt(right)) {
                return false; // Mismatch found, not a palindrome
            }
            left++;
            right--;
        }

        // All characters matched
        return true;
    }

    public static void main(String[] args) {
        // Test with various strings
        String[] testCases = {"racecar", "Racecar", "hello", "madam", "a", ""};

        for (String test : testCases) {
            boolean result = isPalindrome(test);
            System.out.println("\"" + test + "\" -> palindrome: " + result);
        }

        // Expected output:
        // "racecar" -> palindrome: true
        // "Racecar" -> palindrome: true
        // "hello" -> palindrome: false
        // "madam" -> palindrome: true
        // "a" -> palindrome: true
        // "" -> palindrome: true
    }
}
