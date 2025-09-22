package com.matheus_biesek.spring_dependency_inversion.notification;

import com.matheus_biesek.spring_dependency_inversion.interfaces.Notifier;

/**
 * Implementação concreta para envio de notificações via Gmail.
 * Note que esta classe não possui anotações Spring (@Service, @Component),
 * pois será gerenciada pela classe de configuração.
 */
public class GmailNotifier implements Notifier {

    @Override
    public String send(String message) {
        // Simula envio via Gmail
        return "✉️ Mensagem enviada via Gmail: " + message;
    }
}