package com.uet.reports;

/** Real implementation. In tests it is replaced by a fake that just records the message. */
public class EmailNotifier implements Notifier {

    @Override
    public void send(String recipient, String message) {
        System.out.println("[EmailNotifier] To: " + recipient + " | Body: " + message);
    }
}
