package com.matheus_biesek.spring_dependency_inversion;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Aplicação Spring Boot que demonstra o Princípio da Inversão de Dependência (DIP)
 * usando configuração externa para escolher implementações em tempo de execução.
 */
@SpringBootApplication
public class SpringDependencyInversionApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringDependencyInversionApplication.class, args);

		System.out.println("\n🚀 Aplicação DIP Demo iniciada!");
		System.out.println("📖 Acesse: http://localhost:8080/info para instruções");
		System.out.println("🧪 Teste: POST http://localhost:8080/notify?message=teste");
		System.out.println("⚙️  Configure: app.notifier.type no application.properties\n");
	}

}
