package com.matheus_biesek.spring_dependency_inversion.controller;

import com.matheus_biesek.spring_dependency_inversion.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * Controller REST simples que expõe o endpoint /notify.
 *
 * Note que este controller também segue o DIP:
 * ele depende do NotificationService (abstração),
 * não de implementações específicas de notificação.
 */
@RestController
public class NotificationController {

    private final NotificationService notificationService;

    /**
     * Construtor com injeção de dependência.
     * O Spring injeta automaticamente o NotificationService.
     */
    @Autowired
    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    /**
     * Endpoint principal que dispara uma notificação.
     * A implementação usada depende da configuração em application.properties.
     *
     * Exemplo de uso: POST /notify?message=Olá mundo
     */
    @PostMapping("/notify")
    public String notify(@RequestParam String message) {
        return notificationService.sendNotification(message);
    }

    /**
     * Endpoint de informação sobre como funciona o DIP neste exemplo.
     */
    @GetMapping("/info")
    public String info() {
        return """
                🔄 Demonstração do Princípio da Inversão de Dependência (DIP)

                Como funciona:
                1. Configure 'app.notifier.type' no application.properties
                2. Valores possíveis: whatsapp, sms, gmail
                3. A implementação é escolhida em tempo de execução
                4. POST /notify?message=sua_mensagem para testar

                Para trocar a implementação:
                1. Altere app.notifier.type no application.properties
                2. Reinicie a aplicação
                3. Teste novamente - sem mudar código!
                """;
    }
}