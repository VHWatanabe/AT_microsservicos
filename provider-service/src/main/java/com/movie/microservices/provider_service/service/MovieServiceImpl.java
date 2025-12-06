package com.movie.microservices.provider_service.service;

import com.movie.microservices.provider_service.model.Movie;
import com.movie.microservices.provider_service.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class MovieServiceImpl implements MovieService {

    private final MovieRepository movieRepository;

    @Override
    public Flux<Movie> findAll() {
        return movieRepository.findAll();
    }

    @Override
    public Mono<Movie> findById(String id) {
        return movieRepository.findById(id);
    }

    @Override
    public Flux<Movie> findByGenre(String genre) {
        return movieRepository.findByGenre(genre);
    }

    @Override
    public Mono<Movie> create(Movie movie) {
        movie.setId(null);
        return movieRepository.save(movie);
    }

    @Override
    public Mono<Movie> update(String id, Movie movie) {
        return movieRepository.findById(id)
                .flatMap(existing -> {
                    existing.setTitle(movie.getTitle());
                    existing.setGenre(movie.getGenre());
                    existing.setYear(movie.getYear());
                    existing.setRating(movie.getRating());
                    return movieRepository.save(existing);
                });
    }

    @Override
    public Mono<Void> delete(String id) {
        return movieRepository.deleteById(id);
    }
}