package com.uet.reports;

/** Smell 4 fix: ReportManager depends on this interface, not on a static EmailClient. */
public interface Notifier {

    void send(String recipient, String message);
}
