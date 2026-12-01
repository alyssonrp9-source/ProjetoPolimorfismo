package org.example.entidades;

public class SmsNotifier extends BaseNotifier {

    public SmsNotifier() {
        super("SMS");
    }

    @Override
    protected void doSend(String recipient, String message) {
        System.out.println("Sending SMS to " + recipient + ": " + message);
    }
}