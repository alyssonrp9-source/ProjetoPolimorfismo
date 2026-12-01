package org.example.entidades;

public class EmailNotifier extends BaseNotifier {

    public EmailNotifier() {
        super("EMAIL");
    }

    @Override
    protected void doSend(String recipient, String message) {
        System.out.println("Sending EMAIL to " + recipient + ": " + message);
    }
}