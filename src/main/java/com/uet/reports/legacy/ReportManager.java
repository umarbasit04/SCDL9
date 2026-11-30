package com.uet.reports.legacy;

import java.util.List;

/** The LEGACY class exactly as provided in the lab sheet (kept for comparison). */
public class ReportManager {

    public void generate(String type, List<String> data, boolean sendEmail) {
        String output = "";
        for (int i = 0; i < data.size(); i++) {
            output += data.get(i) + ",";            // Smell 1
        }
        if (type.equals("PDF")) {                    // Smell 2 & 3
            System.out.println("Writing PDF: " + output);
        } else if (type.equals("CSV")) {
            System.out.println("Writing CSV: " + output);
        }
        if (sendEmail) {                             // Smell 4
            EmailClient.sendStatic("admin@company.com", output);
        }
    }
}
