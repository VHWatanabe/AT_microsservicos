package com.movie.microservices.provider_service.service;

import com.movie.microservices.provider_service.model.Movie;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface MovieService {

    Flux<Movie> findAll();

    Mono<Movie> findById(String id);

    Flux<Movie> findByGenre(String genre);

    Mono<Movie> create(Movie movie);

    Mono<Movie> update(String id, Movie movie);

    Mono<Void> delete(String id);
}