import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Exercise 02 - File Reader with try-with-resources
 *
 * Read a file line by line using try-with-resources, handling
 * FileNotFoundException and IOException properly.
 *
 * Learning objectives:
 * - try-with-resources syntax
 * - AutoCloseable and resource management
 * - Handling FileNotFoundException vs IOException
 * - Writing results to files
 */
public class Exercise02 {

    /**
     * Reads all lines from a file and returns them as a List.
     *
     * Uses try-with-resources to ensure the reader is properly closed.
     * If the file is not found, prints an error message and returns an empty list.
     * If an I/O error occurs while reading, prints an error and returns whatever
     * lines were successfully read.
     *
     * @param filePath the path to the file to read
     * @return a list of lines from the file, or an empty list on error
     */
    public static List<String> readAllLines(String filePath) {
        // TODO: Implement using try-with-resources
        // Hints:
        // - Use BufferedReader wrapped around FileReader
        // - Read lines in a loop using reader.readLine() (returns null at end of file)
        // - Catch FileNotFoundException separately from IOException
        // - FileNotFoundException is a subclass of IOException, so catch it FIRST
        // - Return an empty list if file not found
        // - Return partial results if an IOException occurs mid-read

        return new ArrayList<>(); // Replace this
    }

    /**
     * Counts the number of lines, words, and characters in a file.
     *
     * @param filePath the path to the file
     * @return an array of [lineCount, wordCount, charCount], or null if file cannot be read
     */
    public static int[] countFileStats(String filePath) {
        // TODO: Implement using try-with-resources
        // Hints:
        // - Use BufferedReader to read line by line
        // - Split each line by whitespace to count words: line.split("\\s+")
        // - Characters = sum of each line's length (excluding newlines)
        // - Handle the case where a line is empty (split on empty string gives [""])

        return null; // Replace this
    }

    /**
     * Copies the contents of one file to another, converting to uppercase.
     *
     * Uses try-with-resources with MULTIPLE resources (reader and writer).
     *
     * @param sourcePath      the file to read from
     * @param destinationPath the file to write to
     * @return true if the copy succeeded, false otherwise
     */
    public static boolean copyFileUppercase(String sourcePath, String destinationPath) {
        // TODO: Implement using try-with-resources with multiple resources
        // Hints:
        // - Declare both BufferedReader and BufferedWriter in the try statement
        // - Read each line, convert to uppercase, write to destination
        // - Don't forget to write newlines between lines: writer.newLine()
        // - Return true on success, false on any IOException

        return false; // Replace this
    }

    /**
     * Creates a sample text file for testing purposes.
     *
     * @param filePath the path where the file should be created
     * @param lines    the lines to write
     */
    public static void createTestFile(String filePath, String[] lines) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
            System.out.println("Created test file: " + filePath);
        } catch (IOException e) {
            System.err.println("Failed to create test file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // Create a test file
        String testFile = "test_input.txt";
        String outputFile = "test_output.txt";
        createTestFile(testFile, new String[]{
            "Hello World",
            "Java error handling is important",
            "try-with-resources makes cleanup easy",
            "Always close your resources"
        });

        // Test readAllLines
        System.out.println("=== Read All Lines ===");
        List<String> lines = readAllLines(testFile);
        for (String line : lines) {
            System.out.println("  " + line);
        }

        System.out.println();
        System.out.println("Reading non-existent file:");
        List<String> empty = readAllLines("non_existent_file.txt");
        System.out.println("  Lines returned: " + empty.size());

        // Test countFileStats
        System.out.println();
        System.out.println("=== File Statistics ===");
        int[] stats = countFileStats(testFile);
        if (stats != null) {
            System.out.println("  Lines: " + stats[0]);
            System.out.println("  Words: " + stats[1]);
            System.out.println("  Characters: " + stats[2]);
        }

        // Test copyFileUppercase
        System.out.println();
        System.out.println("=== Copy File (Uppercase) ===");
        boolean success = copyFileUppercase(testFile, outputFile);
        System.out.println("  Copy succeeded: " + success);
        if (success) {
            System.out.println("  Output file contents:");
            for (String line : readAllLines(outputFile)) {
                System.out.println("    " + line);
            }
        }

        // Clean up test files
        new File(testFile).delete();
        new File(outputFile).delete();
    }
}
