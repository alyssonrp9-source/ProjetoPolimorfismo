package org.example.entidades;

public abstract class BaseNotifier implements Notifier {

    protected final String channelName;

    public BaseNotifier(String channelName) {
        this.channelName = channelName;
    }

    // final: subclasses NÃO podem sobrescrever o fluxo de envio
    @Override
    public final void send(String recipient, String message) {
        // validação centralizada
        if (recipient == null || recipient.isBlank()) {
            throw new IllegalArgumentException("recipient inválido");
        }
        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("message inválida");
        }

        // aqui acontece o dynamic binding:
        // o Java decide em tempo de execução qual doSend chamar
        doSend(recipient, message);

        System.out.println("[" + channelName + "] Message sent to " + recipient + ".");
    }

    // abstrato: quem implementa é cada subclasse
    protected abstract void doSend(String recipient, String message);

    public String getChannelName() {
        return channelName;
    }
}
