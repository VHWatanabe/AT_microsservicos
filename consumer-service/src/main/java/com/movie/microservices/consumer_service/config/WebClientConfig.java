package com.movie.microservices.consumer_service.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient webClient(@Value("${provider.url}") String providerUrl) {
        return WebClient.builder()
                .baseUrl(providerUrl)
                .build();
    }
}