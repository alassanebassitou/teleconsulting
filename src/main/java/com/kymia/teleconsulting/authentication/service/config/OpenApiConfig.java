package com.kymia.teleconsulting.authentication.service.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;


@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Kymia Consulting API",
                description = "API for the kymia consulting mobile application",
                version = "API TOS",
                termsOfService = "Terms Of Service",
                contact = @Contact(
                        name = "RINTIO",
                        email = "contact@Rintio.com",
                        url = "www.rintio.com"
                ),
                license = @License(
                        name = "License of API",
                        url = "API License Url"
                )
        )
)
@SecurityScheme(
        name = "bearerAuth",
        scheme = "bearer",
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT"
)
public class OpenApiConfig {
}
