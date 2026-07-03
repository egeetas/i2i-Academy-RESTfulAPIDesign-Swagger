package com.i2i.academy.swagger.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    OpenAPI customerApi() {
        return new OpenAPI().info(new Info()
                .title("Customer Management API")
                .description("Layered Spring Boot CRUD API backed by Oracle XE")
                .version("1.0.0"));
    }
}
