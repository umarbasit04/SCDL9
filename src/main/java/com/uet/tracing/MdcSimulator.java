package com.uet.tracing;

/**
 * A tiny stand-in for SLF4J's MDC (Mapped Diagnostic Context).
 * The trace id is stored per THREAD, so two transactions running at the same time
 * never see each other's id.
 */
public class MdcSimulator {

    private static final ThreadLocal<String> TRACE_ID = new ThreadLocal<>();

    public static void put(String traceId) {
        TRACE_ID.set(traceId);
    }

    public static String get() {
        return TRACE_ID.get();
    }

    public static void clear() {
        TRACE_ID.remove();
    }

    /** Prints a log line automatically prefixed with the current trace id. */
    public static void log(String message) {
        System.out.println("[TraceID: " + TRACE_ID.get() + "] " + message);
    }
}
