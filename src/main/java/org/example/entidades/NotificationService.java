package org.example.entidades;
import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private final List<Notifier> notifiers = new ArrayList<>();

    public void register(Notifier n) {
        notifiers.add(n);
    }

    // percorre pela interface -> polimorfismo + dynamic binding
    public void broadcast(String recipient, String message) {
        for (Notifier n : notifiers) {
            n.send(recipient, message);
        }
    }

}