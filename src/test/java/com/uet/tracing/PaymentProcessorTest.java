package com.uet.tracing;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PaymentProcessorTest {

    private PrintStream originalOut;
    private ByteArrayOutputStream console;
    private final PaymentProcessor processor = new PaymentProcessor();

    @BeforeEach
    void setUp() {
        originalOut = System.out;
        console = new ByteArrayOutputStream();
        System.setOut(new PrintStream(console));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void charge_printsEveryLineWithTheTraceId() {
        processor.charge("TX-1", 500.0);
        String out = console.toString();
        assertTrue(out.contains("[TraceID: TX-1] Processing payment..."));
        assertTrue(out.contains("[TraceID: TX-1] Charged PKR 500.0 successfully"));
    }

    @Test
    void charge_clearsTheContext_afterSuccess() {
        processor.charge("TX-1", 500.0);
        assertTrue(console.toString().contains("[TraceID: TX-1] Context Cleared"));
        assertNull(MdcSimulator.get());
    }

    @Test
    void charge_clearsTheContext_evenWhenTheChargeFails() {
        assertThrows(IllegalArgumentException.class, () -> processor.charge("TX-9", -5.0));
        assertTrue(console.toString().contains("[TraceID: TX-9] Context Cleared"));
        assertNull(MdcSimulator.get());       // no leak after the error either
    }

    @Test
    void twoThreads_keepTheirOwnTraceIds() throws InterruptedException {
        Thread a = new Thread(() -> processor.charge("TX-A", 10.0));
        Thread b = new Thread(() -> processor.charge("TX-B", 20.0));
        a.start();
        b.start();
        a.join();
        b.join();
        String out = console.toString();
        assertTrue(out.contains("[TraceID: TX-A] Charged PKR 10.0 successfully"));
        assertTrue(out.contains("[TraceID: TX-B] Charged PKR 20.0 successfully"));
        assertEquals(-1, out.indexOf("[TraceID: TX-A] Charged PKR 20.0"));
    }

    @Test
    void nullTransactionId_failsFast() {
        assertThrows(NullPointerException.class, () -> processor.charge(null, 10.0));
    }
}
