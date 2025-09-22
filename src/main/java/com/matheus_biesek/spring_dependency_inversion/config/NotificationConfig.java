package com.matheus_biesek.spring_dependency_inversion.config;

import com.matheus_biesek.spring_dependency_inversion.notification.Notifier;
import com.matheus_biesek.spring_dependency_inversion.notification.WhatsAppNotifier;
import com.matheus_biesek.spring_dependency_inversion.notification.SmsNotifier;
import com.matheus_biesek.spring_dependency_inversion.notification.GmailNotifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Classe de configuração que decide em tempo de execução
 * qual implementação de Notifier será injetada no container Spring.
 *
 * Esta é a chave do DIP: a escolha da implementação concreta
 * é feita por configuração externa, não hardcoded no código.
 */
@Configuration
public class NotificationConfig {

    /**
     * Lê a propriedade 'app.notifier.type' do application.properties
     * e retorna a implementação correspondente.
     *
     * @Value: injeta valor da propriedade, com padrão "whatsapp" se não configurada
     */
    @Bean
    public Notifier notifier(@Value("${app.notifier.type:whatsapp}") String notifierType) {

        // Decisão em tempo de execução baseada na configuração externa
        switch (notifierType.toLowerCase()) {
            case "sms":
                System.out.println("✅ Configurando notificador: SMS");
                return new SmsNotifier();

            case "gmail":
                System.out.println("✅ Configurando notificador: Gmail");
                return new GmailNotifier();

            case "whatsapp":
            default:
                System.out.println("✅ Configurando notificador: WhatsApp (padrão)");
                return new WhatsAppNotifier();
        }
    }
}