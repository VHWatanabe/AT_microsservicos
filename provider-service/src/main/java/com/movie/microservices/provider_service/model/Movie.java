package com.movie.microservices.provider_service.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "movies")
public class Movie {

    @Id
    private String id;

    @NotBlank(message = "O título é obrigatório")
    private String title;

    @NotBlank(message = "O gênero é obrigatório")
    private String genre;

    @NotNull(message = "O ano é obrigatório")
    private Integer year;

    @NotNull(message = "A nota é obrigatória")
    @Min(value = 0, message = "A nota deve ser maior ou igual a 0")
    @Max(value = 10, message = "A nota deve ser menor ou igual a 10")
    private Double rating;
}