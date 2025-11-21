package com.gymbros.gymbros_backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;

import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI gymbrosOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("GYMBROS Backend API")
                        .description("Colección de endpoints para autenticación, usuarios y catálogos de gimnasios")
                        .version("1.0.0")
                        .contact(new Contact().name("Equipo GYMBROS").email("contacto@gymbro.com"))
                        .license(new License().name("MIT")))
                .externalDocs(new ExternalDocumentation()
                        .description("Repositorio Frontend")
                        .url("https://github.com/AlonsoDiaz/GYMBROS-REACT"));
    }
}
