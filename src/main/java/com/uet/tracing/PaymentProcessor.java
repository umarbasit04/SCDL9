package com.uet.tracing;

import java.util.Objects;

public class PaymentProcessor {

    public void charge(String txId, double amount) {
        Objects.requireNonNull(txId, "txId must not be null");

        MdcSimulator.put(txId);                       // "MDC.put(...)": start of the trace
        try {
            MdcSimulator.log("Processing payment...");
            simulateWork();                            // makes concurrent payments interleave in the log
            if (amount <= 0) {
                throw new IllegalArgumentException("Amount must be positive but was " + amount);
            }
            MdcSimulator.log("Charged PKR " + amount + " successfully");
        } finally {
            MdcSimulator.log("Context Cleared");      // printed while the id is still set
            MdcSimulator.clear();                     // "MDC.clear()": always runs, even after an error
        }
    }

    private void simulateWork() {
        try {
            Thread.sleep(30);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
