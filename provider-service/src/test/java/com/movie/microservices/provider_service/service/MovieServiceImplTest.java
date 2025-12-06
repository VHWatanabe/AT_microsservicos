package com.movie.microservices.provider_service.service;

import com.movie.microservices.provider_service.model.Movie;
import com.movie.microservices.provider_service.repository.MovieRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MovieServiceImplTest {

    @Mock
    private MovieRepository movieRepository;

    @InjectMocks
    private MovieServiceImpl movieService;

    @Test
    @DisplayName("Deve retornar todos os filmes")
    void findAllShouldReturnAllMovies() {
        Movie movie1 = new Movie("1", "Filme 1", "Ação", 2020, 8.5);
        Movie movie2 = new Movie("2", "Filme 2", "Drama", 2021, 7.5);

        when(movieRepository.findAll()).thenReturn(Flux.just(movie1, movie2));

        StepVerifier.create(movieService.findAll())
                .expectNext(movie1)
                .expectNext(movie2)
                .verifyComplete();

        verify(movieRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Deve buscar filme por id")
    void findByIdShouldReturnMovie() {
        Movie movie = new Movie("1", "Filme 1", "Ação", 2020, 8.5);

        when(movieRepository.findById("1")).thenReturn(Mono.just(movie));

        StepVerifier.create(movieService.findById("1"))
                .expectNext(movie)
                .verifyComplete();

        verify(movieRepository, times(1)).findById("1");
    }

    @Test
    @DisplayName("Deve buscar filmes por gênero")
    void findByGenreShouldReturnMovies() {
        Movie movie = new Movie("1", "Filme 1", "Ação", 2020, 8.5);

        when(movieRepository.findByGenre("Ação")).thenReturn(Flux.just(movie));

        StepVerifier.create(movieService.findByGenre("Ação"))
                .expectNext(movie)
                .verifyComplete();

        verify(movieRepository, times(1)).findByGenre("Ação");
    }

    @Test
    @DisplayName("Deve criar um novo filme")
    void createShouldSaveMovie() {
        Movie movieToSave = new Movie(null, "Filme 1", "Ação", 2020, 8.5);
        Movie savedMovie = new Movie("1", "Filme 1", "Ação", 2020, 8.5);

        when(movieRepository.save(any(Movie.class))).thenReturn(Mono.just(savedMovie));

        StepVerifier.create(movieService.create(movieToSave))
                .expectNext(savedMovie)
                .verifyComplete();

        verify(movieRepository, times(1)).save(any(Movie.class));
    }

    @Test
    @DisplayName("Deve atualizar um filme existente")
    void updateShouldUpdateMovie() {
        Movie existing = new Movie("1", "Filme 1", "Ação", 2020, 8.5);
        Movie update = new Movie(null, "Filme Atualizado", "Drama", 2021, 9.0);
        Movie updated = new Movie("1", "Filme Atualizado", "Drama", 2021, 9.0);

        when(movieRepository.findById("1")).thenReturn(Mono.just(existing));
        when(movieRepository.save(any(Movie.class))).thenReturn(Mono.just(updated));

        StepVerifier.create(movieService.update("1", update))
                .expectNext(updated)
                .verifyComplete();

        verify(movieRepository, times(1)).findById("1");
        verify(movieRepository, times(1)).save(any(Movie.class));
    }

    @Test
    @DisplayName("Deve deletar um filme por id")
    void deleteShouldRemoveMovie() {
        when(movieRepository.deleteById(eq("1"))).thenReturn(Mono.empty());

        StepVerifier.create(movieService.delete("1"))
                .verifyComplete();

        verify(movieRepository, times(1)).deleteById("1");
    }
}