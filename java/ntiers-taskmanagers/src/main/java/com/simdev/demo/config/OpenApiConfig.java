package com.simdev.demo.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI taskmanagersOpenAPI() {
        return new OpenAPI().addServersItem(new Server().url("/").description("Serveur local"))
                .info(new Info().title("Taskmanagers API")
                        .description("API REST pour la gestion des tâches (CRUD).").version("1.0.0")
                        .contact(new Contact().name("SimDev Team").email("dev@simdev.com"))
                        .license(new License().name("MIT License")
                                .url("https://opensource.org/licenses/MIT")));
    }
}
