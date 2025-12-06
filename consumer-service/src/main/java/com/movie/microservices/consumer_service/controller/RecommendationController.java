package com.movie.microservices.consumer_service.controller;

import com.movie.microservices.consumer_service.model.Movie;
import com.movie.microservices.consumer_service.service.RecommendationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/recomendacoes")
@RequiredArgsConstructor
public class RecommendationController {

    private final RecommendationService recommendationService;

    @GetMapping("/top")
    public Flux<Movie> getTop(@RequestParam(name = "notaMinima", defaultValue = "8.0") Double notaMinima) {
        return recommendationService.getTopRatedMovies(notaMinima);
    }

    @GetMapping("/genero/{genre}")
    public Flux<Movie> getTopByGenre(
            @PathVariable String genre,
            @RequestParam(name = "notaMinima", defaultValue = "8.0") Double notaMinima) {
        return recommendationService.getTopRatedByGenre(genre, notaMinima);
    }
}