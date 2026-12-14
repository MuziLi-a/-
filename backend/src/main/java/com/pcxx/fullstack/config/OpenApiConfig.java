package com.pcxx.fullstack.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class OpenApiConfig {

    private final AppProperties appProperties;

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI().info(new Info()
                .title(appProperties.getName() + " API")
                .version(appProperties.getVersion())
                .description("Full-stack skeleton REST API"));
    }
}
