import java.util.Random;
import java.util.Scanner;

/**
 * Exercise 08 - ANSWER: Number Guessing Game
 *
 * An interactive game that demonstrates:
 * - Random number generation
 * - User input with Scanner
 * - while loops for repeated interaction
 * - if/else for comparison logic
 * - A counter variable to track attempts
 */
public class Exercise08 {

    public static void main(String[] args) {
        // Create a Random object and generate a number between 1 and 100
        Random random = new Random();
        int secretNumber = random.nextInt(100) + 1; // nextInt(100) gives 0-99, +1 gives 1-100

        // Create a Scanner to read user input from the console
        Scanner scanner = new Scanner(System.in);

        int guess = 0;       // The user's current guess
        int attempts = 0;    // How many guesses they have made

        // Welcome message
        System.out.println("=== Number Guessing Game ===");
        System.out.println("I'm thinking of a number between 1 and 100.");
        System.out.println("Can you guess what it is?");
        System.out.println();

        // Keep looping until the user guesses correctly
        while (guess != secretNumber) {
            System.out.print("Enter your guess: ");
            guess = scanner.nextInt();
            attempts++;

            if (guess < secretNumber) {
                System.out.println("Too low! Try again.");
            } else if (guess > secretNumber) {
                System.out.println("Too high! Try again.");
            } else {
                // guess == secretNumber
                System.out.println("Correct! The number was " + secretNumber + ".");
                System.out.println("You got it in " + attempts + " guesses!");
            }
        }

        // Clean up the scanner
        scanner.close();
    }
}
