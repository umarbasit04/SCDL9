package com.uet.banking;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Lab Task 2: Fail-Fast and Immutable Boundaries ===");

        BankTransfer ok = new BankTransfer("ACC-1001", "ACC-2002", new BigDecimal("2500.50"));
        System.out.println("Valid transfer created : " + ok);

        attempt("negative amount", () -> new BankTransfer("ACC-1001", "ACC-2002", new BigDecimal("-500")));
        attempt("zero amount    ", () -> new BankTransfer("ACC-1001", "ACC-2002", BigDecimal.ZERO));
        attempt("null fromAccount", () -> new BankTransfer(null, "ACC-2002", new BigDecimal("100")));
        attempt("null toAccount ", () -> new BankTransfer("ACC-1001", null, new BigDecimal("100")));
        attempt("null amount    ", () -> new BankTransfer("ACC-1001", "ACC-2002", null));

        System.out.println();
        System.out.println("For the raw, uncaught stack trace (screenshot) run StackTraceDemo.java.");
    }

    private static void attempt(String description, Runnable creation) {
        try {
            creation.run();
            System.out.println("Unexpectedly created : " + description);
        } catch (RuntimeException e) {
            System.out.println("Rejected (" + description + ") -> "
                    + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
}
