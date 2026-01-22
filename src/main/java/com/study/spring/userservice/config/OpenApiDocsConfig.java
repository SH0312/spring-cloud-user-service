package com.study.spring.userservice.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

/**
 * packageName    : com.study.spring.userservice.config  <br>
 * fileName       : OpenApiDocsConfig  <br>
 * author         : Eom SeungHo  <br>
 * date           : 2026-01-22  <br>
 * description    : <br><br>
 *
 */

@Configuration
public class OpenApiDocsConfig {

    @Value("${spring.application.name}")
    private String appName;

    /**
     * @TODO
     * api info update 필요
     *
     */
    @Bean
    public OpenAPI customOpenAPI() {
        Server server = new Server();
        server.url("/" + appName);
        List<Server> servers = new ArrayList<>();
        servers.add(server);

        // API Key Security Scheme 설정
        SecurityScheme securityScheme = new SecurityScheme()
                .type(SecurityScheme.Type.APIKEY)
                .in(SecurityScheme.In.HEADER)
                .name("Authorization");

        // Security Requirement 설정
        SecurityRequirement securityRequirement = new SecurityRequirement()
                .addList("apiKey");

        return new OpenAPI()
                .components(new Components().addSecuritySchemes("apiKey", securityScheme))
                .addSecurityItem(securityRequirement)
                .servers(servers)
                .info(new Info().title(appName + " API"));
    }
}
