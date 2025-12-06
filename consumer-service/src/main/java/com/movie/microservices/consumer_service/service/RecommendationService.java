package com.movie.microservices.consumer_service.service;

import com.movie.microservices.consumer_service.client.MovieClient;
import com.movie.microservices.consumer_service.model.Movie;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.Comparator;

@Service
@RequiredArgsConstructor
public class RecommendationService {

    private final MovieClient movieClient;

    public Flux<Movie> getTopRatedMovies(Double minRating) {
        return movieClient
                .getAllMovies()
                .filter(movie -> movie.getRating() != null && movie.getRating() >= minRating)
                .sort(Comparator.comparingDouble(Movie::getRating).reversed());
    }

    public Flux<Movie> getTopRatedByGenre(String genre, Double minRating) {
        return movieClient
                .getMoviesByGenre(genre)
                .filter(movie -> movie.getRating() != null && movie.getRating() >= minRating)
                .sort(Comparator.comparingDouble(Movie::getRating).reversed());
    }
}
