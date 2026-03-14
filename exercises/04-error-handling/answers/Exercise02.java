import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Exercise 02 - File Reader with try-with-resources (ANSWER)
 *
 * Demonstrates proper resource management with try-with-resources.
 */
public class Exercise02 {

    /**
     * Reads all lines from a file using try-with-resources.
     */
    public static List<String> readAllLines(String filePath) {
        List<String> lines = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + filePath);
            return new ArrayList<>();
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            // Return whatever lines we managed to read
        }

        return lines;
    }

    /**
     * Counts lines, words, and characters in a file.
     */
    public static int[] countFileStats(String filePath) {
        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lineCount++;
                charCount += line.length();

                // Count words (handle empty lines)
                if (!line.isBlank()) {
                    String[] words = line.trim().split("\\s+");
                    wordCount += words.length;
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + filePath);
            return null;
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            return null;
        }

        return new int[]{lineCount, wordCount, charCount};
    }

    /**
     * Copies a file to another, converting content to uppercase.
     * Demonstrates try-with-resources with multiple resources.
     */
    public static boolean copyFileUppercase(String sourcePath, String destinationPath) {
        try (
            BufferedReader reader = new BufferedReader(new FileReader(sourcePath));
            BufferedWriter writer = new BufferedWriter(new FileWriter(destinationPath))
        ) {
            String line;
            boolean firstLine = true;
            while ((line = reader.readLine()) != null) {
                if (!firstLine) {
                    writer.newLine();
                }
                writer.write(line.toUpperCase());
                firstLine = false;
            }
            return true;
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + e.getMessage());
            return false;
        } catch (IOException e) {
            System.err.println("I/O error: " + e.getMessage());
            return false;
        }
    }

    /**
     * Creates a sample text file for testing.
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
