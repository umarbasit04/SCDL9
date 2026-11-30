package com.uet.reports;

public class PdfFormatter implements ReportFormatter {

    @Override
    public String format(String content) {
        return "Writing PDF: " + content;
    }
}
