package com.app.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springdoc.core.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class SwaggerConfig {

    // Define the OpenAPI Info configuration
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Bus Reservation System API")
                        .description(" Bus Reservation System")
                        .version("1.0.0"));
    }

    // Define the OpenAPI group and paths to be exposed
    @Bean
    public GroupedOpenApi publicApi() {
        return GroupedOpenApi.builder()
                .group("public-api") // API Group Name
                .pathsToMatch("/**") // Specify the base path for your APIs
                .build();
    }
}
