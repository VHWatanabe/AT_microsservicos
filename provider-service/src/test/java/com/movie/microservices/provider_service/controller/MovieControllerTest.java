package com.movie.microservices.provider_service.controller;

import com.movie.microservices.provider_service.model.Movie;
import com.movie.microservices.provider_service.service.MovieService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

class MovieControllerTest {

    @Mock
    private MovieService movieService;

    private WebTestClient webTestClient;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        MovieController controller = new MovieController(movieService);
        this.webTestClient = WebTestClient.bindToController(controller).build();
    }

    @Test
    @DisplayName("GET /movies deve retornar lista de filmes")
    void getAllShouldReturnMovies() {
        Movie movie = new Movie("1", "Filme 1", "Ação", 2020, 8.5);

        when(movieService.findAll()).thenReturn(Flux.just(movie));

        webTestClient.get()
                .uri("/movies")
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(Movie.class)
                .hasSize(1)
                .contains(movie);
    }

    @Test
    @DisplayName("GET /movies/{id} deve retornar um filme")
    void getByIdShouldReturnMovie() {
        Movie movie = new Movie("1", "Filme 1", "Ação", 2020, 8.5);

        when(movieService.findById("1")).thenReturn(Mono.just(movie));

        webTestClient.get()
                .uri("/movies/1")
                .exchange()
                .expectStatus().isOk()
                .expectBody(Movie.class)
                .isEqualTo(movie);
    }

    @Test
    @DisplayName("GET /movies/genre/{genre} deve filtrar por gênero")
    void getByGenreShouldReturnMovies() {
        Movie movie = new Movie("1", "Filme 1", "Ação", 2020, 8.5);

        when(movieService.findByGenre("Ação")).thenReturn(Flux.just(movie));

        webTestClient.get()
                .uri("/movies/genre/Ação")
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(Movie.class)
                .hasSize(1)
                .contains(movie);
    }

    @Test
    @DisplayName("POST /movies deve criar um filme")
    void createShouldReturnCreatedMovie() {
        Movie toCreate = new Movie(null, "Filme 1", "Ação", 2020, 8.5);
        Movie created = new Movie("1", "Filme 1", "Ação", 2020, 8.5);

        when(movieService.create(any(Movie.class))).thenReturn(Mono.just(created));

        webTestClient.post()
                .uri("/movies")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(toCreate)
                .exchange()
                .expectStatus().isCreated()
                .expectBody(Movie.class)
                .isEqualTo(created);
    }

    @Test
    @DisplayName("PUT /movies/{id} deve atualizar um filme")
    void updateShouldReturnUpdatedMovie() {
        Movie update = new Movie(null, "Filme Atualizado", "Drama", 2021, 9.0);
        Movie updated = new Movie("1", "Filme Atualizado", "Drama", 2021, 9.0);

        when(movieService.update(eq("1"), any(Movie.class))).thenReturn(Mono.just(updated));

        webTestClient.put()
                .uri("/movies/1")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(update)
                .exchange()
                .expectStatus().isOk()
                .expectBody(Movie.class)
                .isEqualTo(updated);
    }

    @Test
    @DisplayName("DELETE /movies/{id} deve deletar um filme")
    void deleteShouldReturnNoContent() {
        when(movieService.delete("1")).thenReturn(Mono.empty());

        webTestClient.delete()
                .uri("/movies/1")
                .exchange()
                .expectStatus().isNoContent();
    }
}