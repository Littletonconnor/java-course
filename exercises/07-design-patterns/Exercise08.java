/**
 * Exercise 08 - Combined Patterns: Report Generator
 *
 * Build a report generator that combines three patterns:
 * - Builder: Configure the report (title, columns, data, author)
 * - Strategy: Format the output (PDF, CSV, HTML)
 * - Template Method: Define the generation pipeline (header -> body -> footer)
 *
 * Requirements:
 *
 * 1. ReportConfig (built with Builder pattern):
 *    - title (required), author, columns (List<String>), data (List<List<String>>)
 *    - Immutable once built
 *
 * 2. ReportFormatter (Strategy interface):
 *    - String formatHeader(ReportConfig config)
 *    - String formatRow(List<String> columns, List<String> row)
 *    - String formatFooter(ReportConfig config)
 *    Implementations:
 *    - CsvFormatter: comma-separated values
 *    - HtmlFormatter: HTML table markup
 *    - PlainTextFormatter: aligned plain text
 *
 * 3. ReportGenerator (Template Method):
 *    - final String generate(ReportConfig config, ReportFormatter formatter)
 *    - Steps: generateHeader() -> generateBody() -> generateFooter()
 *    - Combines all parts into final output
 *
 * Example usage:
 *   ReportConfig config = new ReportConfig.Builder("Sales Report")
 *       .author("Alice")
 *       .addColumn("Product").addColumn("Revenue")
 *       .addRow(List.of("Widget", "$1000"))
 *       .build();
 *   ReportGenerator generator = new ReportGenerator();
 *   String csv = generator.generate(config, new CsvFormatter());
 */

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class Exercise08 {

    // TODO: Create ReportConfig with Builder
    //   - Private final fields: title, author, columns (List<String>),
    //     data (List<List<String>>)
    //   - Builder takes required title in constructor
    //   - Builder methods: author(), addColumn(), addRow(List<String>)
    //   - build() validates title is not null/empty
    //   - Getters for all fields

    // TODO: Define ReportFormatter interface (Strategy)
    //   - String formatHeader(ReportConfig config)
    //   - String formatRow(List<String> columns, List<String> row)
    //   - String formatFooter(ReportConfig config)

    // TODO: Implement CsvFormatter
    //   - formatHeader: column names joined by commas
    //   - formatRow: values joined by commas
    //   - formatFooter: empty string (CSV has no footer)

    // TODO: Implement HtmlFormatter
    //   - formatHeader: <html><body><h1>title</h1><p>By: author</p><table><tr><th>...</th></tr>
    //   - formatRow: <tr><td>...</td></tr>
    //   - formatFooter: </table></body></html>

    // TODO: Implement PlainTextFormatter
    //   - formatHeader: title with = underline, "By: author", column headers
    //   - formatRow: values separated by " | "
    //   - formatFooter: dashed line and "End of Report"

    // TODO: Create ReportGenerator (Template Method)
    //   - final String generate(ReportConfig config, ReportFormatter formatter)
    //   - Calls: generateHeader(), generateBody(), generateFooter()
    //   - Protected methods that use the formatter
    //   - Assembles all parts into a complete report string

    public static void main(String[] args) {
        // TODO: Uncomment and test after implementing

        // ReportConfig config = new ReportConfig.Builder("Q4 Sales Report")
        //     .author("Alice Johnson")
        //     .addColumn("Product")
        //     .addColumn("Units Sold")
        //     .addColumn("Revenue")
        //     .addRow(List.of("Widget A", "150", "$4,500"))
        //     .addRow(List.of("Widget B", "89", "$2,670"))
        //     .addRow(List.of("Gadget X", "230", "$11,500"))
        //     .build();

        // ReportGenerator generator = new ReportGenerator();

        // System.out.println("=== CSV Format ===");
        // System.out.println(generator.generate(config, new CsvFormatter()));
        // System.out.println();

        // System.out.println("=== HTML Format ===");
        // System.out.println(generator.generate(config, new HtmlFormatter()));
        // System.out.println();

        // System.out.println("=== Plain Text Format ===");
        // System.out.println(generator.generate(config, new PlainTextFormatter()));
    }
}
