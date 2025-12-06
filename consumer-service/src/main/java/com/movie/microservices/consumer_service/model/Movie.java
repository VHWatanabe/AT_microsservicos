package com.movie.microservices.consumer_service.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Movie {

    private String id;
    private String title;
    private String genre;
    private Integer year;
    private Double rating;
}