package com.xworkz.bookmyshow.dao;

import com.mysql.cj.x.protobuf.MysqlxDatatypes;
import com.xworkz.bookmyshow.dto.MovieDTO;

import java.util.List;

public interface MovieDAO {
    int saveData(MovieDTO movieDTO);

    List<MovieDTO> getAllMovies();

    int updateNameById(int movieId, String movieName);
    int updateLanguageById(int movieId,String language);
    int updateGenreById(int movieID,String genre);
    int updateDurationById(int movieId,int duration);

    int updateReleaseDateById(int movieId, String releaseDate);

    int updateCertificateById(int movieId, String certificate);

    int updateRatingById(int movieId, double rating);

    int updateTicketPriceById(int movieId, double ticketPrice);

      int updateTicketPriceBYGenre(String genre,double ticketPrice);


     String getMovieNameById(int movieId);
     List<Object[]> getLanguageAndReleaseDateAndTicketPriceByMovieName(String movieName);

     int deleteMovieNameById(int id);

     int[] deleteMovieByMovieName(String movie1,String movie2,String movie3);




}
