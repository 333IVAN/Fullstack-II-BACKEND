package com.kiwi.service_auth.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Bean
    public RestClient usuarioRestClient(
            RestClient.Builder builder,
            @Value("${service.usuario.url}") String usuarioUrl) {

        return builder
                .baseUrl(usuarioUrl)
                .build();
    }
}
