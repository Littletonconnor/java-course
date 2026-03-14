/**
 * Exercise 04 - ANSWER: Array Statistics
 *
 * Demonstrates iterating over arrays and computing aggregate values.
 * A common pattern: start with an initial assumption (e.g., first element
 * is the min), then update as you scan through the array.
 */
public class Exercise04 {

    /**
     * Finds the minimum value in an array.
     * Strategy: Assume the first element is the smallest, then compare
     * every other element. If we find something smaller, update our answer.
     */
    public static int findMin(int[] numbers) {
        int min = numbers[0]; // Start with the first element
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < min) {
                min = numbers[i];
            }
        }
        return min;
    }

    /**
     * Finds the maximum value in an array.
     * Same strategy as findMin, but looking for larger values.
     */
    public static int findMax(int[] numbers) {
        int max = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
        return max;
    }

    /**
     * Calculates the average of all values in an array.
     * We use a long for the sum to avoid overflow with large arrays,
     * and cast to double before dividing to get a decimal result.
     */
    public static double findAverage(int[] numbers) {
        long sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        // Cast sum to double so we get decimal division, not integer division
        return (double) sum / numbers.length;
    }

    public static void main(String[] args) {
        int[] data = {23, 7, 42, 15, 8, 31, 19, 4, 50, 11};

        System.out.println("Array: {23, 7, 42, 15, 8, 31, 19, 4, 50, 11}");
        System.out.println("Min: " + findMin(data));         // 4
        System.out.println("Max: " + findMax(data));         // 50
        System.out.println("Average: " + findAverage(data)); // 21.0

        // Test with another array
        int[] data2 = {-5, 0, 5, 10, -10};
        System.out.println("\nArray: {-5, 0, 5, 10, -10}");
        System.out.println("Min: " + findMin(data2));         // -10
        System.out.println("Max: " + findMax(data2));         // 10
        System.out.println("Average: " + findAverage(data2)); // 0.0
    }
}
