package com.swiftroute.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    private static final String SECURITY_SCHEME_NAME = "BearerAuth";

    @Bean
    public OpenAPI swiftRouteOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("SwiftRoute API")
                        .description("High-performance URL shortener with sub-millisecond Redis redirects, asynchronous analytics, and JWT based stateless authentication. Call POST /api/v1/auth/login first to authenticate for accessing protected endpoints.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("SwiftRoute Team")
                                .email("support@swiftroute.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://springdoc.org")));
    }
}
