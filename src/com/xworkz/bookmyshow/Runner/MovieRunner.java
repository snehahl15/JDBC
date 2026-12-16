package com.xworkz.bookmyshow.Runner;

import com.xworkz.bookmyshow.controller.MovieController;
import com.xworkz.bookmyshow.dto.MovieDTO;

import java.sql.SQLOutput;
import java.util.Arrays;
import java.util.List;

public class MovieRunner {

    public static void main(String[] args) {

        MovieController movieController = new MovieController();

        MovieDTO movieDTO = new MovieDTO();

 /*     movieDTO.setMovieName("KGF Chapter 1");
     movieDTO.setLanguage("Telugu");
       movieDTO.setGenre("Comedy");
      movieDTO.setDuration(165);
    movieDTO.setReleaseDate("2016-12-30");
     movieDTO.setCertificate("U");
     movieDTO.setRating(8.0);
     movieDTO.setTicketPrice(180.0);
   movieDTO.setAvailable(true);
      System.out.println("KGF Chapter: " + movieController.validateAndSave(movieDTO));*/
        //List<MovieDTO> movieDTOS = movieController.getAllMovies();

//        for (MovieDTO dto : movieDTOS) {
//            System.out.println(dto);
//        }

     /*String result = movieController.updateNameById(1,"KGF Chapter1");
        System.out.println(result);*/

        /*String result1 = movieController.updateLanguageById(3,"tamil");
        System.out.println(result1);*/

        /*String result2 = movieController.updateGenreById("action",1);
        System.out.println(result2);*/
      /* String result3 =  movieController.updateDurationById(1,5);
        System.out.println(result3);
*/

       /* String result = movieController.updateReleaseDateById(1, "2026-12-06");

        System.out.println("Result: " + result);*/

      /*  String result = movieController.updateCertificateById(1, "U/A");

        System.out.println("Result: " + result);*/

     /*   String result = movieController.updateRatingById(1, 9);

        System.out.println("Result: " + result);*/

      /*  String result = movieController.updateTicketPriceById(1, 300.0);

        System.out.println("Result: " + result);*/

  /*      String result = movieController.getMovieNameById(100);
        System.out.println("name:" +result);*/

        /*List<Object[]> result =
                movieController.getLanguageAndReleaseDateAndTicketPriceByMovieName("Kantara");

        for (Object[] objects : result) {
            System.out.println(Arrays.toString(objects));
        }
*/
       // System.out.println(result);

     /*    String result =  movieController.updateTicketPriceByGenre("Action",500);
        System.out.println(result);
*/

     /*   String result = movieController.deleteMovieNameById(2);
        System.out.println(result);*/


   String result = movieController.deleteMovieByMovieName("KGF Chapter 1","RRR","Leo");
        System.out.println(result);



    }
}