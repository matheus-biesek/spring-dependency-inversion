package com.matheus_biesek.spring_dependency_inversion.notification;

/**
 * Interface que define o contrato para envio de notificações.
 * Princípio DIP: Classes de alto nível dependem desta abstração,
 * não das implementações concretas.
 */
public interface Notifier {

    /**
     * Envia uma mensagem usando o canal de notificação específico.
     * @param message a mensagem a ser enviada
     * @return confirmação do envio
     */
    String send(String message);
}