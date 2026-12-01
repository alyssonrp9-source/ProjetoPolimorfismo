package org.example.entidades;

public class PushNotifier extends BaseNotifier {

    public PushNotifier() {
        super("PUSH");
    }

    @Override
    protected void doSend(String recipient, String message) {
        System.out.println("Sending PUSH to " + recipient + ": " + message);
    }
}
