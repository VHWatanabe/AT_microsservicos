package com.movie.microservices.consumer_service.client;

import com.movie.microservices.consumer_service.model.Movie;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

@Service
@RequiredArgsConstructor
public class MovieClient {

    private final WebClient webClient;

    public Flux<Movie> getAllMovies() {
        return webClient
                .get()
                .uri("/movies")
                .retrieve()
                .bodyToFlux(Movie.class);
    }

    public Flux<Movie> getMoviesByGenre(String genre) {
        return webClient
                .get()
                .uri("/movies/genre/{genre}", genre)
                .retrieve()
                .bodyToFlux(Movie.class);
    }
}