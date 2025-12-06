package com.movie.microservices.consumer_service.client;

import com.movie.microservices.consumer_service.model.Movie;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Answers;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MovieClientTest {

    @Mock(answer = Answers.RETURNS_DEEP_STUBS)
    private WebClient webClient;

    private MovieClient movieClient;

    @BeforeEach
    void setUp() {
        movieClient = new MovieClient(webClient);
    }

    @Test
    @DisplayName("Deve buscar todos os filmes no provider")
    void getAllMoviesShouldReturnMovies() {
        Movie movie1 = new Movie("1", "Filme 1", "Ação", 2020, 8.5);
        Movie movie2 = new Movie("2", "Filme 2", "Drama", 2021, 7.2);

        when(webClient.get()
                .uri("/movies")
                .retrieve()
                .bodyToFlux(Movie.class))
                .thenReturn(Flux.just(movie1, movie2));

        StepVerifier.create(movieClient.getAllMovies())
                .expectNext(movie1)
                .expectNext(movie2)
                .verifyComplete();
    }

    @Test
    @DisplayName("Deve buscar filmes por gênero no provider")
    void getMoviesByGenreShouldReturnMovies() {
        Movie movie = new Movie("1", "Filme 1", "Ação", 2020, 8.5);

        when(webClient.get()
                .uri("/movies/genre/{genre}", "Ação")
                .retrieve()
                .bodyToFlux(Movie.class))
                .thenReturn(Flux.just(movie));

        StepVerifier.create(movieClient.getMoviesByGenre("Ação"))
                .expectNext(movie)
                .verifyComplete();
    }
}