package com.uet.reports;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        List<String> data = List.of("Ali", "Sara", "Hamza");

        System.out.println("=== Lab Task 1: LEGACY ReportManager ===");
        com.uet.reports.legacy.ReportManager legacy = new com.uet.reports.legacy.ReportManager();
        legacy.generate("PDF", data, true);
        legacy.generate("CSV", data, false);
        legacy.generate("XML", data, false);          // unknown type: silently does nothing
        try {
            legacy.generate(null, data, false);       // null type: accidental NullPointerException
        } catch (NullPointerException e) {
            System.out.println("Legacy crashed with: " + e.getClass().getSimpleName());
        }

        System.out.println();
        System.out.println("=== Lab Task 1: REFACTORED ReportManager ===");
        ReportManager manager = ReportManager.withDefaults(new EmailNotifier());
        manager.generate("PDF", data, true);
        manager.generate("CSV", data, false);

        try {
            manager.generate("XML", data, false);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected clearly: " + e.getMessage());
        }
        try {
            manager.generate(null, data, false);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected clearly: " + e.getMessage());
        }

        System.out.println();
        System.out.println("=== Open/Closed check: add an HTML format WITHOUT editing ReportManager ===");
        Map<String, ReportFormatter> formatters = new HashMap<>();
        formatters.put("HTML", content -> "Writing HTML: <p>" + content + "</p>");
        ReportManager htmlManager = new ReportManager(new EmailNotifier(), formatters);
        htmlManager.generate("HTML", data, false);
    }
}
