package com.movie.microservices.consumer_service.service;

import com.movie.microservices.consumer_service.client.MovieClient;
import com.movie.microservices.consumer_service.model.Movie;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RecommendationServiceTest {

    @Mock
    private MovieClient movieClient;

    @InjectMocks
    private RecommendationService recommendationService;

    @Test
    @DisplayName("Deve retornar filmes com nota mínima ordenados pela nota")
    void getTopRatedMoviesShouldFilterAndSort() {
        Movie movie1 = new Movie("1", "Filme 1", "Ação", 2020, 8.5);
        Movie movie2 = new Movie("2", "Filme 2", "Drama", 2021, 7.0);
        Movie movie3 = new Movie("3", "Filme 3", "Ação", 2019, 9.3);

        when(movieClient.getAllMovies()).thenReturn(Flux.just(movie1, movie2, movie3));

        StepVerifier.create(recommendationService.getTopRatedMovies(8.0))
                .expectNext(movie3)
                .expectNext(movie1)
                .verifyComplete();
    }

    @Test
    @DisplayName("Deve retornar filmes de um gênero com nota mínima ordenados pela nota")
    void getTopRatedByGenreShouldFilterAndSort() {
        Movie movie1 = new Movie("1", "Filme 1", "Ação", 2020, 8.5);
        Movie movie2 = new Movie("2", "Filme 2", "Ação", 2021, 7.2);
        Movie movie3 = new Movie("3", "Filme 3", "Ação", 2019, 9.0);

        when(movieClient.getMoviesByGenre(eq("Ação"))).thenReturn(Flux.just(movie1, movie2, movie3));

        StepVerifier.create(recommendationService.getTopRatedByGenre("Ação", 8.0))
                .expectNext(movie3)
                .expectNext(movie1)
                .verifyComplete();
    }
}