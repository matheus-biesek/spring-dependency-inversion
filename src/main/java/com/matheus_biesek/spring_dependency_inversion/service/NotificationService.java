package com.matheus_biesek.spring_dependency_inversion.service;

import com.matheus_biesek.spring_dependency_inversion.notification.Notifier;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


/**
 * Serviço de notificação que demonstra o Princípio DIP.
 *
 * Esta classe de alto nível depende apenas da abstração (interface Notifier),
 * nunca das implementações concretas (WhatsApp, SMS, Gmail).
 *
 * O Spring irá injetar automaticamente a implementação correta
 * baseada na configuração do application.properties.
 */
@Service
public class NotificationService {

    private final Notifier notifier;

    /**
     * Construtor com injeção de dependência.
     * O Spring injeta automaticamente a implementação configurada
     * na classe NotificationConfig.
     */
    @Autowired
    public NotificationService(Notifier notifier) {
        this.notifier = notifier;
    }

    /**
     * Envia uma notificação usando a implementação configurada externamente.
     * Este método não sabe nem precisa saber qual implementação está sendo usada.
     */
    public String sendNotification(String message) {
        return notifier.send(message);
    }
}