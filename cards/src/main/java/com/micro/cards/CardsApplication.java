package com.micro.cards;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;


@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
@OpenAPIDefinition(
		info = @Info(
				title = "Cards Microservice REST API Documentation",
				description = "FunBank Cards microservice REST API Documentation",
				version = "v1",
				contact = @Contact(
						name = "Shubham Bugale",
						email = "shubhambugale1997@gmail.com.com",
						url = "https://www.google.com"
				),
				license = @License(
						name = "License 1.2",
						url = "https://www.google.com"
				)
		),
		externalDocs = @ExternalDocumentation(
				description = "FunBank Cards microservice REST API Documentation",
				url = "https://www.google.com"
		)

)
@SpringBootApplication
public class CardsApplication {

	public static void main(String[] args) {
		SpringApplication.run(CardsApplication.class, args);
	}

}
