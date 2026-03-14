/**
 * Exercise 08 - ANSWER: Combined Patterns - Report Generator
 * Uses Builder + Strategy + Template Method
 */

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.stream.Collectors;

public class Exercise08 {

    // ========== Builder Pattern: ReportConfig ==========

    static class ReportConfig {
        private final String title;
        private final String author;
        private final List<String> columns;
        private final List<List<String>> data;

        private ReportConfig(Builder builder) {
            this.title = builder.title;
            this.author = builder.author;
            this.columns = Collections.unmodifiableList(new ArrayList<>(builder.columns));
            List<List<String>> immutableData = new ArrayList<>();
            for (List<String> row : builder.data) {
                immutableData.add(Collections.unmodifiableList(new ArrayList<>(row)));
            }
            this.data = Collections.unmodifiableList(immutableData);
        }

        public String getTitle() { return title; }
        public String getAuthor() { return author; }
        public List<String> getColumns() { return columns; }
        public List<List<String>> getData() { return data; }

        static class Builder {
            private final String title;
            private String author = "Unknown";
            private final List<String> columns = new ArrayList<>();
            private final List<List<String>> data = new ArrayList<>();

            public Builder(String title) {
                if (title == null || title.trim().isEmpty()) {
                    throw new IllegalArgumentException("Report title is required");
                }
                this.title = title;
            }

            public Builder author(String author) {
                this.author = author;
                return this;
            }

            public Builder addColumn(String column) {
                this.columns.add(column);
                return this;
            }

            public Builder addRow(List<String> row) {
                this.data.add(new ArrayList<>(row));
                return this;
            }

            public ReportConfig build() {
                return new ReportConfig(this);
            }
        }
    }

    // ========== Strategy Pattern: ReportFormatter ==========

    interface ReportFormatter {
        String formatHeader(ReportConfig config);
        String formatRow(List<String> columns, List<String> row);
        String formatFooter(ReportConfig config);
    }

    static class CsvFormatter implements ReportFormatter {
        @Override
        public String formatHeader(ReportConfig config) {
            return String.join(",", config.getColumns());
        }

        @Override
        public String formatRow(List<String> columns, List<String> row) {
            return String.join(",", row);
        }

        @Override
        public String formatFooter(ReportConfig config) {
            return "";
        }
    }

    static class HtmlFormatter implements ReportFormatter {
        @Override
        public String formatHeader(ReportConfig config) {
            StringBuilder sb = new StringBuilder();
            sb.append("<html>\n<body>\n");
            sb.append("<h1>").append(config.getTitle()).append("</h1>\n");
            sb.append("<p>By: ").append(config.getAuthor()).append("</p>\n");
            sb.append("<table>\n<tr>");
            for (String col : config.getColumns()) {
                sb.append("<th>").append(col).append("</th>");
            }
            sb.append("</tr>");
            return sb.toString();
        }

        @Override
        public String formatRow(List<String> columns, List<String> row) {
            StringBuilder sb = new StringBuilder("<tr>");
            for (String value : row) {
                sb.append("<td>").append(value).append("</td>");
            }
            sb.append("</tr>");
            return sb.toString();
        }

        @Override
        public String formatFooter(ReportConfig config) {
            return "</table>\n</body>\n</html>";
        }
    }

    static class PlainTextFormatter implements ReportFormatter {
        @Override
        public String formatHeader(ReportConfig config) {
            StringBuilder sb = new StringBuilder();
            sb.append(config.getTitle()).append("\n");
            sb.append("=".repeat(config.getTitle().length())).append("\n");
            sb.append("By: ").append(config.getAuthor()).append("\n\n");
            sb.append(String.join(" | ", config.getColumns())).append("\n");
            sb.append("-".repeat(config.getColumns().stream()
                .mapToInt(String::length).sum() + (config.getColumns().size() - 1) * 3));
            return sb.toString();
        }

        @Override
        public String formatRow(List<String> columns, List<String> row) {
            return String.join(" | ", row);
        }

        @Override
        public String formatFooter(ReportConfig config) {
            return "-".repeat(40) + "\nEnd of Report";
        }
    }

    // ========== Template Method Pattern: ReportGenerator ==========

    static class ReportGenerator {

        // Template method
        public final String generate(ReportConfig config, ReportFormatter formatter) {
            StringBuilder report = new StringBuilder();
            report.append(generateHeader(config, formatter)).append("\n");
            report.append(generateBody(config, formatter));
            String footer = generateFooter(config, formatter);
            if (!footer.isEmpty()) {
                report.append("\n").append(footer);
            }
            return report.toString();
        }

        protected String generateHeader(ReportConfig config, ReportFormatter formatter) {
            return formatter.formatHeader(config);
        }

        protected String generateBody(ReportConfig config, ReportFormatter formatter) {
            StringBuilder body = new StringBuilder();
            for (int i = 0; i < config.getData().size(); i++) {
                body.append(formatter.formatRow(config.getColumns(), config.getData().get(i)));
                if (i < config.getData().size() - 1) {
                    body.append("\n");
                }
            }
            return body.toString();
        }

        protected String generateFooter(ReportConfig config, ReportFormatter formatter) {
            return formatter.formatFooter(config);
        }
    }

    public static void main(String[] args) {
        ReportConfig config = new ReportConfig.Builder("Q4 Sales Report")
            .author("Alice Johnson")
            .addColumn("Product")
            .addColumn("Units Sold")
            .addColumn("Revenue")
            .addRow(List.of("Widget A", "150", "$4,500"))
            .addRow(List.of("Widget B", "89", "$2,670"))
            .addRow(List.of("Gadget X", "230", "$11,500"))
            .build();

        ReportGenerator generator = new ReportGenerator();

        System.out.println("=== CSV Format ===");
        System.out.println(generator.generate(config, new CsvFormatter()));
        System.out.println();

        System.out.println("=== HTML Format ===");
        System.out.println(generator.generate(config, new HtmlFormatter()));
        System.out.println();

        System.out.println("=== Plain Text Format ===");
        System.out.println(generator.generate(config, new PlainTextFormatter()));
    }
}
