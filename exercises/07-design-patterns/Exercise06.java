/**
 * Exercise 06 - Template Method Pattern: Data Processing Pipeline
 *
 * Implement a data processing pipeline where the overall algorithm is fixed
 * (read -> validate -> transform -> output) but each step can be customized
 * by subclasses.
 *
 * Requirements:
 * - Create an abstract DataProcessor class with:
 *     - A final process() template method that calls: readData(), validateData(),
 *       transformData(), outputData() in order
 *     - Abstract methods for each step
 *     - An optional hook: logStep(String stepName) called before each step
 * - Implement CsvProcessor:
 *     - readData(): "Reading CSV file..."
 *     - validateData(): "Validating CSV rows and columns..."
 *     - transformData(): "Mapping CSV columns to objects..."
 *     - outputData(): "Writing objects to database..."
 * - Implement JsonProcessor:
 *     - readData(): "Parsing JSON document..."
 *     - validateData(): "Validating JSON schema..."
 *     - transformData(): "Converting JSON nodes to domain objects..."
 *     - outputData(): "Sending objects to REST API..."
 * - Implement XmlProcessor:
 *     - readData(): "Reading XML with SAX parser..."
 *     - validateData(): "Validating against XSD schema..."
 *     - transformData(): "Transforming XML elements via XSLT..."
 *     - outputData(): "Writing transformed data to file system..."
 *
 * Example usage:
 *   DataProcessor processor = new CsvProcessor();
 *   processor.process();
 */

public class Exercise06 {

    // TODO: Create abstract DataProcessor class
    //   - final void process() - the template method that calls all steps in order
    //   - protected abstract void readData()
    //   - protected abstract void validateData()
    //   - protected abstract void transformData()
    //   - protected abstract void outputData()
    //   - protected void logStep(String stepName) - hook with default implementation
    //       that prints ">> Executing: <stepName>"
    //   - process() should call logStep() before each step

    // TODO: Implement CsvProcessor extends DataProcessor

    // TODO: Implement JsonProcessor extends DataProcessor

    // TODO: Implement XmlProcessor extends DataProcessor

    public static void main(String[] args) {
        // TODO: Uncomment and test after implementing

        // System.out.println("=== Processing CSV ===");
        // DataProcessor csvProcessor = new CsvProcessor();
        // csvProcessor.process();
        // System.out.println();

        // System.out.println("=== Processing JSON ===");
        // DataProcessor jsonProcessor = new JsonProcessor();
        // jsonProcessor.process();
        // System.out.println();

        // System.out.println("=== Processing XML ===");
        // DataProcessor xmlProcessor = new XmlProcessor();
        // xmlProcessor.process();
    }
}
