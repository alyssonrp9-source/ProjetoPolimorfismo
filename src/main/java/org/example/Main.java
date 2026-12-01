package org.example;
import org.example.entidades.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // 1) instancia e registra
        NotificationService service = new NotificationService();
        service.register(new EmailNotifier());
        service.register(new SmsNotifier());
        service.register(new PushNotifier());

        System.out.println("=== broadcast ===");
        service.broadcast("alice@example.com", "System maintenance at 22:00");

        // 2) dynamic binding direto: variável do tipo Notifier
        System.out.println("\n=== dynamic binding ===");
        Notifier[] canais = {
                new EmailNotifier(),
                new SmsNotifier(),
                new PushNotifier()
        };
        for (Notifier n : canais) {
            n.send("bob@example.com", "Teste direto");
        }

        // 3) tratamento da validação
        System.out.println("\n=== validação ===");
        try {
            new EmailNotifier().send("", "mensagem qualquer");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado: " + e.getMessage());
        }
    }
}