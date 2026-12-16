package com.xworkz.bookmyshow.service;

import com.xworkz.bookmyshow.dto.MovieDTO;

import java.util.List;

public interface MovieService {
    String validateAndSave(MovieDTO movieDTO);

    List<MovieDTO> getAllMovies();

    String updateNameById(int movieId, String movieName);
    String updateLanguageById(int movieId,String language);
    String updateGenreById(String genre,int movieId);
    String updateDurationById(int movieId,int duration);
     String updateReleaseDateById(int movieId, String releaseDate);
     String updateCertificateById(int movieId, String certificate);
    String updateRatingById(int movieId, double rating);
    String updateTicketPriceById(int movieId, double ticketPrice);

    String getMovieNameById(int movieId);

    public List<Object[]> getLanguageAndReleaseDateAndTicketPriceByMovieName(String movieName);

    String updateTicketPriceByGenre(String genre,double  ticketPrice);

    String deleteMovieNameById(int id);
    String deleteMovieByMovieName(String movie1,String movie2,String movie3);


}
