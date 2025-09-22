package com.matheus_biesek.spring_dependency_inversion;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringDependencyInversionApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringDependencyInversionApplication.class, args);
		System.err.println("Hello word!");
	}

}
