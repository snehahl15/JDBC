package com.xworkz.bookmyshow.controller;

import com.xworkz.bookmyshow.dto.MovieDTO;
import com.xworkz.bookmyshow.service.MovieService;
import com.xworkz.bookmyshow.service.MovieServiceImpl;

import java.util.List;

public class MovieController {

    MovieService movieService = new MovieServiceImpl();

    public String validateAndSave(MovieDTO movieDTO) {
        return movieService.validateAndSave(movieDTO);
    }

    public List<MovieDTO> getAllMovies() {
        return movieService.getAllMovies();
    }
    public String updateNameById(int movieId, String movieName) {

        return movieService.updateNameById(movieId, movieName);
    }

    public  String updateLanguageById(int movieId,String language){
        return movieService.updateLanguageById(movieId,language);
    }

    public  String updateGenreById( String genre,int movieId){

        return  movieService.updateGenreById(genre,movieId);
    }

    public String updateDurationById(int movieId,int duration){
        return  movieService.updateDurationById(movieId,duration);
    }


    public String updateReleaseDateById(int movieId, String releaseDate) {

        System.out.println("Controller");

        String result = movieService.updateReleaseDateById(movieId, releaseDate);

        return result;
    }

    public String updateCertificateById(int movieId, String certificate) {

        System.out.println("Controller");

        String result = movieService.updateCertificateById(movieId, certificate);

        return result;
    }
    public String updateRatingById(int movieId, double rating) {

        System.out.println("Controller");

        String result = movieService.updateRatingById(movieId, rating);

        return result;
    }


    public String updateTicketPriceById(int movieId, double ticketPrice) {

        System.out.println("Controller");

        String result = movieService.updateTicketPriceById(movieId, ticketPrice);

        return result;
    }

    public  String getMovieNameById(int id){
        System.out.println("controller");
        String result = movieService.getMovieNameById(id);
         return result;
    }

    public List<Object[]> getLanguageAndReleaseDateAndTicketPriceByMovieName(String movieName){


        List<Object[]> result =
                movieService.getLanguageAndReleaseDateAndTicketPriceByMovieName(movieName);


        for (Object[] objects : result) {

            System.out.println("Language: " + objects[0]);
            System.out.println("Release Date: " + objects[1]);
            System.out.println("Ticket Price: " + objects[2]);
        }
        return  result;
    }

     public String updateTicketPriceByGenre(String genre,double  ticketPrice){

         System.out.println("conroller");
         return movieService.updateTicketPriceByGenre(genre,ticketPrice);
     }

     public String deleteMovieNameById(int id){
         System.out.println("controller");
         return  movieService.deleteMovieNameById(id);
     }

       public String deleteMovieByMovieName(String movie1,String movie2,String movie3){
        System.out.println("controller");
        return  movieService.deleteMovieByMovieName(movie1,movie2,movie3);
    }
}