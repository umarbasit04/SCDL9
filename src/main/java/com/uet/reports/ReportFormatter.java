package com.uet.reports;

/** Smell 3 fix: each output format is its own class behind this interface. */
public interface ReportFormatter {

    /** Turns the joined report content into the final text for this format. */
    String format(String content);
}
