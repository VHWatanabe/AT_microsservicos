package com.movie.microservices.provider_service.controller;

import com.movie.microservices.provider_service.model.Movie;
import com.movie.microservices.provider_service.service.MovieService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/movies")
@RequiredArgsConstructor
public class MovieController {

    private final MovieService movieService;

    @GetMapping
    public Flux<Movie> getAll() {
        return movieService.findAll();
    }

    @GetMapping("/{id}")
    public Mono<Movie> getById(@PathVariable String id) {
        return movieService.findById(id);
    }

    @GetMapping("/genre/{genre}")
    public Flux<Movie> getByGenre(@PathVariable String genre) {
        return movieService.findByGenre(genre);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Movie> create(@Valid @RequestBody Movie movie) {
        return movieService.create(movie);
    }

    @PutMapping("/{id}")
    public Mono<Movie> update(@PathVariable String id, @Valid @RequestBody Movie movie) {
        return movieService.update(id, movie);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> delete(@PathVariable String id) {
        return movieService.delete(id);
    }
}