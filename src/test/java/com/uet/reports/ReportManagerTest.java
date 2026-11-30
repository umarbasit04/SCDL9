package com.uet.reports;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ReportManagerTest {

    /** A fake Notifier that records what it was asked to send (no real email). */
    static class FakeNotifier implements Notifier {
        final List<String> sent = new ArrayList<>();

        @Override
        public void send(String recipient, String message) {
            sent.add(recipient + "|" + message);
        }
    }

    private PrintStream originalOut;
    private ByteArrayOutputStream console;
    private FakeNotifier notifier;
    private ReportManager manager;
    private final List<String> data = List.of("Ali", "Sara", "Hamza");

    @BeforeEach
    void setUp() {
        originalOut = System.out;
        console = new ByteArrayOutputStream();
        System.setOut(new PrintStream(console));
        notifier = new FakeNotifier();
        manager = ReportManager.withDefaults(notifier);
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    private String output() {
        return console.toString().trim();
    }

    @Test
    void pdf_joinsDataWithCommas_withoutTrailingComma() {
        manager.generate("PDF", data, false);
        assertEquals("Writing PDF: Ali,Sara,Hamza", output());
    }

    @Test
    void csv_usesTheCsvFormatter() {
        manager.generate("CSV", data, false);
        assertEquals("Writing CSV: Ali,Sara,Hamza", output());
    }

    @Test
    void emptyData_producesEmptyContent() {
        manager.generate("CSV", new ArrayList<>(), false);
        assertEquals("Writing CSV:", output());
    }

    @Test
    void sendEmailTrue_notifiesTheAdminWithTheJoinedContent() {
        manager.generate("PDF", data, true);
        assertEquals(1, notifier.sent.size());
        assertEquals("admin@company.com|Ali,Sara,Hamza", notifier.sent.get(0));
    }

    @Test
    void sendEmailFalse_neverCallsTheNotifier() {
        manager.generate("PDF", data, false);
        assertTrue(notifier.sent.isEmpty());
    }

    @Test
    void nullType_isRejectedClearly_notWithAnAccidentalNullPointerException() {
        IllegalArgumentException e =
                assertThrows(IllegalArgumentException.class, () -> manager.generate(null, data, false));
        assertTrue(e.getMessage().contains("null"));
    }

    @Test
    void unsupportedType_isRejectedClearly() {
        IllegalArgumentException e =
                assertThrows(IllegalArgumentException.class, () -> manager.generate("XML", data, false));
        assertTrue(e.getMessage().contains("XML"));
    }

    @Test
    void nullData_isRejectedClearly() {
        assertThrows(IllegalArgumentException.class, () -> manager.generate("PDF", null, false));
    }

    @Test
    void newFormat_canBeAddedWithoutChangingReportManager() {
        Map<String, ReportFormatter> formatters = new HashMap<>();
        formatters.put("HTML", content -> "<p>" + content + "</p>");
        ReportManager htmlManager = new ReportManager(notifier, formatters);

        htmlManager.generate("HTML", data, false);
        assertEquals("<p>Ali,Sara,Hamza</p>", output());
    }

    @Test
    void constructor_failsFast_whenNotifierIsNull() {
        assertThrows(NullPointerException.class, () -> new ReportManager(null, new HashMap<>()));
    }
}
