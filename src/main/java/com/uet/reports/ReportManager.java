package com.uet.reports;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Refactored ReportManager. All four smells from the legacy version are fixed:
 *  1. String.join instead of += in a loop
 *  2. explicit null checks instead of an accidental NullPointerException on type.equals()
 *  3. formats are looked up from ReportFormatter objects instead of hardcoded if/else
 *  4. the Notifier is injected through the constructor instead of a static EmailClient call
 */
public class ReportManager {

    private static final String ADMIN_EMAIL = "admin@company.com";

    private final Notifier notifier;
    private final Map<String, ReportFormatter> formatters;

    public ReportManager(Notifier notifier, Map<String, ReportFormatter> formatters) {
        this.notifier = Objects.requireNonNull(notifier, "Notifier required");
        this.formatters = Objects.requireNonNull(formatters, "Formatters required");
    }

    /** Convenience factory with the two standard formats. */
    public static ReportManager withDefaults(Notifier notifier) {
        Map<String, ReportFormatter> formatters = new HashMap<>();
        formatters.put("PDF", new PdfFormatter());
        formatters.put("CSV", new CsvFormatter());
        return new ReportManager(notifier, formatters);
    }

    public void generate(String type, List<String> data, boolean sendEmail) {
        // Fail fast at the public boundary (smell 2)
        if (type == null) {
            throw new IllegalArgumentException("Report type must not be null");
        }
        if (data == null) {
            throw new IllegalArgumentException("Data list must not be null");
        }
        ReportFormatter formatter = formatters.get(type);
        if (formatter == null) {
            throw new IllegalArgumentException("Unsupported report type: " + type);
        }

        String output = String.join(",", data);                 // smell 1
        System.out.println(formatter.format(output));           // smell 3: no if/else

        if (sendEmail) {
            notifier.send(ADMIN_EMAIL, output);                 // smell 4: injected dependency
        }
    }
}
