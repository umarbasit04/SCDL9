package com.uet.banking;

import java.math.BigDecimal;

/**
 * Lets the exception escape so NetBeans prints the full, immediate stack trace.
 * Take the screenshot of the red output. To show the null-account case instead,
 * replace the line below with:  new BankTransfer(null, "ACC-2002", new BigDecimal("100"));
 */
public class StackTraceDemo {

    public static void main(String[] args) {
        System.out.println("Creating a transfer with a negative amount...");
        new BankTransfer("ACC-1001", "ACC-2002", new BigDecimal("-500"));
        System.out.println("This line is never reached.");
    }
}
