package com.xworkz.bookmyshow.dto;

import lombok.Data;

@Data
public class MovieDTO {

    private int movieId;
    private String movieName;
    private String language;
    private String genre;
    private int duration;
    private String releaseDate;
    private String certificate;
    private double rating;
    private double ticketPrice;
    private boolean isAvailable;
}