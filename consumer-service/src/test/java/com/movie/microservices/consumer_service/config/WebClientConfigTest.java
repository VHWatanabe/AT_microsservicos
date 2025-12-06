package com.movie.microservices.consumer_service.config;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.web.reactive.function.client.WebClient;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WebClientConfigTest {

    @Test
    @DisplayName("Deve criar WebClient com a baseUrl informada")
    void deveCriarWebClientComBaseUrlInformada() {
        WebClientConfig config = new WebClientConfig();
        String baseUrl = "http://localhost:8081";

        WebClient webClient = config.webClient(baseUrl);

        assertNotNull(webClient);
    }
}