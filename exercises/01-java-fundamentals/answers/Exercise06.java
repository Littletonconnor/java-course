/**
 * Exercise 06 - ANSWER: Grade Calculator
 *
 * Uses if/else to map numeric scores to letter grades. Note that we check
 * for invalid input first (defensive programming), then check from the
 * highest grade downward.
 */
public class Exercise06 {

    /**
     * Converts a numeric score to a letter grade.
     * Returns "Invalid" for scores outside 0-100 range.
     */
    public static String getLetterGrade(int score) {
        // Check for invalid input first
        if (score < 0 || score > 100) {
            return "Invalid";
        }

        // Check from highest grade down
        // Since we already handled > 100, we just need >= thresholds
        if (score >= 90) {
            return "A";
        } else if (score >= 80) {
            return "B";
        } else if (score >= 70) {
            return "C";
        } else if (score >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    public static void main(String[] args) {
        // Test with various scores
        int[] testScores = {95, 85, 73, 65, 42, 100, 0, -5, 105};

        for (int score : testScores) {
            String grade = getLetterGrade(score);
            System.out.println("Score " + score + " = Grade " + grade);
        }

        // Expected output:
        // Score 95 = Grade A
        // Score 85 = Grade B
        // Score 73 = Grade C
        // Score 65 = Grade D
        // Score 42 = Grade F
        // Score 100 = Grade A
        // Score 0 = Grade F
        // Score -5 = Grade Invalid
        // Score 105 = Grade Invalid
    }
}
