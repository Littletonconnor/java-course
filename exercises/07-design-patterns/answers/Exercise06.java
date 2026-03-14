/**
 * Exercise 06 - ANSWER: Template Method Pattern - Data Processing Pipeline
 */

public class Exercise06 {

    static abstract class DataProcessor {

        // Template method - defines the algorithm skeleton
        public final void process() {
            logStep("Read Data");
            readData();
            logStep("Validate Data");
            validateData();
            logStep("Transform Data");
            transformData();
            logStep("Output Data");
            outputData();
            System.out.println("Processing complete.");
        }

        protected abstract void readData();
        protected abstract void validateData();
        protected abstract void transformData();
        protected abstract void outputData();

        // Hook - subclasses can override to customize logging
        protected void logStep(String stepName) {
            System.out.println(">> Executing: " + stepName);
        }
    }

    static class CsvProcessor extends DataProcessor {
        @Override
        protected void readData() {
            System.out.println("   Reading CSV file...");
        }

        @Override
        protected void validateData() {
            System.out.println("   Validating CSV rows and columns...");
        }

        @Override
        protected void transformData() {
            System.out.println("   Mapping CSV columns to objects...");
        }

        @Override
        protected void outputData() {
            System.out.println("   Writing objects to database...");
        }
    }

    static class JsonProcessor extends DataProcessor {
        @Override
        protected void readData() {
            System.out.println("   Parsing JSON document...");
        }

        @Override
        protected void validateData() {
            System.out.println("   Validating JSON schema...");
        }

        @Override
        protected void transformData() {
            System.out.println("   Converting JSON nodes to domain objects...");
        }

        @Override
        protected void outputData() {
            System.out.println("   Sending objects to REST API...");
        }
    }

    static class XmlProcessor extends DataProcessor {
        @Override
        protected void readData() {
            System.out.println("   Reading XML with SAX parser...");
        }

        @Override
        protected void validateData() {
            System.out.println("   Validating against XSD schema...");
        }

        @Override
        protected void transformData() {
            System.out.println("   Transforming XML elements via XSLT...");
        }

        @Override
        protected void outputData() {
            System.out.println("   Writing transformed data to file system...");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Processing CSV ===");
        DataProcessor csvProcessor = new CsvProcessor();
        csvProcessor.process();
        System.out.println();

        System.out.println("=== Processing JSON ===");
        DataProcessor jsonProcessor = new JsonProcessor();
        jsonProcessor.process();
        System.out.println();

        System.out.println("=== Processing XML ===");
        DataProcessor xmlProcessor = new XmlProcessor();
        xmlProcessor.process();
    }
}
