package com.email.replier;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;

@SpringBootApplication
public class EmailReplierApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmailReplierApplication.class, args);
	}

	// Provide a WebClient.Builder bean so components can inject it (fixes the UnsatisfiedDependencyException)
	@Bean
	public WebClient.Builder webClientBuilder() {
		return WebClient.builder();
	}

}
