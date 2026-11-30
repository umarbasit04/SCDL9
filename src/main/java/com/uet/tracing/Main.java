package com.uet.tracing;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        PaymentProcessor processor = new PaymentProcessor();

        System.out.println("=== Lab Task 3: Structured Tracing (MDC simulation) ===");
        System.out.println("--- 1. One successful payment ---");
        processor.charge("TX-1001", 2500.0);
        System.out.println("Trace id after the call: " + MdcSimulator.get() + "  (cleared, nothing leaked)");

        System.out.println();
        System.out.println("--- 2. A failing payment: finally still clears the context ---");
        try {
            processor.charge("TX-1002", -10.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error caught: " + e.getMessage());
        }
        System.out.println("Trace id after the failure: " + MdcSimulator.get());

        System.out.println();
        System.out.println("--- 3. Two payments at the same time: every line still carries its own id ---");
        Thread a = new Thread(() -> processor.charge("TX-2001", 100.0), "worker-A");
        Thread b = new Thread(() -> processor.charge("TX-2002", 200.0), "worker-B");
        a.start();
        b.start();
        a.join();
        b.join();
    }
}
