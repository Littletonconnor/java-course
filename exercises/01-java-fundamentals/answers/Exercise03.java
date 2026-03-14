/**
 * Exercise 03 - ANSWER: FizzBuzz
 *
 * The key insight is that you must check "divisible by both 3 and 5" BEFORE
 * checking them individually. If you check "divisible by 3" first, the number 15
 * would print "Fizz" instead of "FizzBuzz" because the first condition matches.
 */
public class Exercise03 {

    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {
            // Check divisible by BOTH 3 and 5 first (order matters!)
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("FizzBuzz");
            } else if (i % 3 == 0) {
                // Divisible by 3 only
                System.out.println("Fizz");
            } else if (i % 5 == 0) {
                // Divisible by 5 only
                System.out.println("Buzz");
            } else {
                // Not divisible by 3 or 5
                System.out.println(i);
            }
        }
    }
}
