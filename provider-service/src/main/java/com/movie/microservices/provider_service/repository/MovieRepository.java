package com.movie.microservices.provider_service.repository;

import com.movie.microservices.provider_service.model.Movie;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Flux;

public interface MovieRepository extends ReactiveMongoRepository<Movie, String> {

    Flux<Movie> findByGenre(String genre);
}