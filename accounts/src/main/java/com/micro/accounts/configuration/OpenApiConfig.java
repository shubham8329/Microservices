package com.micro.accounts.configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Accounts Microservice API",
                version = "1.0",
                description = "API for managing account operations.",
                contact = @Contact(
                        name = "@Developer-Shubham Bugale",
                    /**    url = "https://yourwebsite.com",  // Change to your actual portfolio or site*/
                        email = "shubhambugale1997@gmail.com" // Optional
                )
        )
)
public class OpenApiConfig {
}
