package com.uet.reports;

public class CsvFormatter implements ReportFormatter {

    @Override
    public String format(String content) {
        return "Writing CSV: " + content;
    }
}
