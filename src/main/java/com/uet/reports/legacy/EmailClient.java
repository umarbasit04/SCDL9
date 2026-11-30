package com.uet.reports.legacy;

/** Legacy static email helper (hard to test: no way to replace it). */
public class EmailClient {

    public static void sendStatic(String to, String body) {
        System.out.println("[EmailClient] To: " + to + " | Body: " + body);
    }
}
