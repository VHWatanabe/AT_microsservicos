package com.movie.microservices.consumer_service.controller;

import com.movie.microservices.consumer_service.model.Movie;
import com.movie.microservices.consumer_service.service.RecommendationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Flux;

import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

class RecommendationControllerTest {

    @Mock
    private RecommendationService recommendationService;

    private WebTestClient webTestClient;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        RecommendationController controller = new RecommendationController(recommendationService);
        this.webTestClient = WebTestClient.bindToController(controller).build();
    }

    @Test
    @DisplayName("GET /recomendacoes/top deve retornar filmes recomendados")
    void getTopRecommendationsShouldReturnMovies() {
        Movie movie1 = new Movie("1", "Filme 1", "Ação", 2020, 8.5);
        Movie movie2 = new Movie("2", "Filme 2", "Drama", 2021, 9.1);

        when(recommendationService.getTopRatedMovies(anyDouble()))
                .thenReturn(Flux.just(movie2, movie1));

        webTestClient.get()
                .uri("/recomendacoes/top?notaMinima=8.0")
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(Movie.class)
                .hasSize(2)
                .contains(movie2, movie1);
    }

    @Test
    @DisplayName("GET /recomendacoes/genero/{genre} deve retornar filmes recomendados por gênero")
    void getTopRecommendationsByGenreShouldReturnMovies() {
        Movie movie1 = new Movie("1", "Filme 1", "Ação", 2020, 8.5);

        when(recommendationService.getTopRatedByGenre(eq("Ação"), anyDouble()))
                .thenReturn(Flux.just(movie1));

        webTestClient.get()
                .uri("/recomendacoes/genero/Ação?notaMinima=8.0")
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(Movie.class)
                .hasSize(1)
                .contains(movie1);
    }
}