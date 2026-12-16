package com.xworkz.bookmyshow.service;

import com.xworkz.bookmyshow.dao.MovieDAO;
import com.xworkz.bookmyshow.dao.MovieDAOImpl;
import com.xworkz.bookmyshow.dto.MovieDTO;

import java.util.List;

public class MovieServiceImpl implements MovieService {

    MovieDAO movieDAO = new MovieDAOImpl();

    @Override
    public String validateAndSave(MovieDTO movieDTO) {

        if (movieDTO == null) {
            //  System.out.println("MovieDTO is null");
            return "MovieDTO is null";
        }

        if (movieDTO.getMovieName() == null || movieDTO.getMovieName().isEmpty()) {
            //  System.out.println("Invalid movie name");
            return "Invalid movie name";
        }

        if (movieDTO.getLanguage() == null || movieDTO.getLanguage().isEmpty()) {
            // System.out.println("Invalid language");
            return "Invalid language";
        }

        if (movieDTO.getGenre() == null || movieDTO.getGenre().isEmpty()) {
            //  System.out.println("Invalid genre");
            return "Invalid genre";
        }

        if (movieDTO.getDuration() <= 0) {
            // System.out.println("Invalid duration");
            return "Invalid duration";
        }

        if (movieDTO.getReleaseDate() == null || movieDTO.getReleaseDate().isEmpty()) {
            //  System.out.println("Invalid release date");
            return "Invalid release date";
        }

        if (movieDTO.getCertificate() == null || movieDTO.getCertificate().isEmpty()) {
            //  System.out.println("Invalid certificate");
            return "Invalid certificate";
        }

        if (movieDTO.getRating() < 0 || movieDTO.getRating() > 10) {
            //  System.out.println("Invalid rating");
            return "Invalid rating";
        }

        if (movieDTO.getTicketPrice() <= 0) {
            // System.out.println("Invalid ticket price");
            return "Invalid ticket price";
        }
        int reulst = movieDAO.saveData(movieDTO);
        System.out.println("Movie validation successful");
        if (reulst > 0) {
            return "data saved ";
        } else {
            return "not saved";
        }
    }

    @Override
    public List<MovieDTO> getAllMovies() {
        return movieDAO.getAllMovies();
    }

    @Override
    public String updateNameById(int movieId, String movieName) {
        if (movieId <= 0) {
            //  System.out.println("invalid movie name");
            return "invalid movie";
        }
        if (movieName == null || movieName.isEmpty()) {
            //  System.out.println("Invalid movie name");
            return "Invalid movie name";
        }
        int result = movieDAO.updateNameById(movieId, movieName);
        System.out.println("movie validation successfull");

        if (result > 0) {

            return "Movie name by id";
        } else {

            return "Movie not updated";
        }


    }

    @Override
    public String updateLanguageById(int movieId, String language) {
        if (movieId <= 0) {
            return "invalid id";
        }
        if (language == null || language.isEmpty()) {
            return "invalid language";
        }
        int result = movieDAO.updateLanguageById(movieId, language);
        System.out.println("validation sucessful");

        if (result > 0) {
            return "updated language by id";

        } else
            return "not updated";
    }

    @Override
    public String updateGenreById(String genre, int movieId) {
        if (movieId <= 0) {
            return "invalid id";

        }
        if (genre == null || genre.isEmpty()) {
            return "invalid genre";
        }

        int result = movieDAO.updateGenreById(movieId, genre);
        System.out.println("va;idation successfully");

        if (result > 0) {
            return "updated genre by id";
        } else
            return "not updated";

    }

    @Override
    public String updateDurationById(int movieId, int duration) {

        if (movieId <= 0) {
            return "invalid id";
        }
        if (duration <= 0) {
            return "invalid duration";
        }
        int result = movieDAO.updateDurationById(movieId, duration);
        System.out.println("validation completed");

        if (result > 0) {
            return "updated duration by id";
        } else
            return "not updated";


    }

    @Override
    public String updateReleaseDateById(int movieId, String releaseDate) {

        if (movieId <= 0) {
            return "Invalid movie ID";
        }

        if (releaseDate == null || releaseDate.isEmpty()) {
            return "Invalid release date";
        }

        int result = movieDAO.updateReleaseDateById(movieId, releaseDate);

        if (result > 0) {
            return "Release date updated successfully for Movie ID: "
                    + movieId + ". New release date: " + releaseDate;
        } else {
            return "Release date not updated for Movie ID: " + movieId;
        }
    }

    @Override
    public String updateCertificateById(int movieId, String certificate) {

        if (movieId <= 0) {
            return "Invalid movie ID";
        }

        if (certificate == null || certificate.isEmpty()) {
            return "Invalid certificate";
        }

        int result = movieDAO.updateCertificateById(movieId, certificate);

        if (result > 0) {
            return "Certificate updated successfully for Movie ID: "
                    + movieId + ". New certificate: " + certificate;
        } else {
            return "Certificate not updated for Movie ID: " + movieId;
        }
    }

    @Override
    public String updateRatingById(int movieId, double rating) {

        if (movieId <= 0) {
            return "Invalid movie ID";
        }

        if (rating < 0 || rating > 10) {
            return "Invalid rating. Rating must be between 0 and 10";
        }

        int result = movieDAO.updateRatingById(movieId, rating);

        if (result > 0) {
            return "Rating updated successfully for Movie ID: "
                    + movieId + ". New rating: " + rating;
        } else {
            return "Rating not updated for Movie ID: " + movieId;
        }
    }

    @Override
    public String updateTicketPriceById(int movieId, double ticketPrice) {

        if (movieId <= 0) {
            return "Invalid movie ID";
        }

        if (ticketPrice <= 0) {
            return "Invalid ticket price";
        }

        int result = movieDAO.updateTicketPriceById(movieId, ticketPrice);

        if (result > 0) {
            return "Ticket price updated successfully for Movie ID: "
                    + movieId + ". New ticket price: " + ticketPrice;
        } else {
            return "Ticket price not updated for Movie ID: " + movieId;
        }
    }

    @Override
    public String getMovieNameById(int movieId) {

        if (movieId > 0) {
            System.out.println("valid movie id");


            String result = movieDAO.getMovieNameById(movieId);

            if (result != null && !result.equals("name not found")) {
                System.out.println("name found");
                return result;
            } else {
                System.out.println("name not found");
                return "name not found";

            }

        } else {
            System.out.println("invalid movie id");
            return "invalid movie id";
        }
    }

    @Override
    public List<Object[]> getLanguageAndReleaseDateAndTicketPriceByMovieName(String movieName) {

        if (movieName != null && !movieName.isEmpty()) {

            System.out.println("Valid movie name");

            List<Object[]> result = movieDAO.getLanguageAndReleaseDateAndTicketPriceByMovieName(movieName);

            if (result != null && !result.isEmpty()) {
                System.out.println("Language, release date and ticket price fetched successfully");
                return result;
            } else {
                System.out.println("movie details not found");
                return result;
            }
        } else {
            System.out.println("invalid movie name");
            return null;
        }

    }

    @Override
    public String updateTicketPriceByGenre(String genre, double ticketPrice) {

        if (genre != null && !genre.isEmpty()) {
            System.out.println("valid genre");
        }
        if (ticketPrice < 0) {
            System.out.println("invalid ticket price");
            ;
        }

        int result = movieDAO.updateTicketPriceBYGenre(genre, ticketPrice);

        if (result > 0) {
            System.out.println("updated ticket price successfully");
            return "Ticket price updated successfully for genre: "
                    + genre + ". New ticket price: " + ticketPrice;
        } else {
            return "Ticket price not updated for Movie genre: " + genre;
        }


    }

    @Override
    public String deleteMovieNameById(int id) {

        if (id > 0) {
            System.out.println("valid id");


            int result = movieDAO.deleteMovieNameById(id);

            if (result > 0) {
                System.out.println("movie name deleted successfully");
                return "movie name deleted successfully for id:" + id;
            } else {
                return "movie name not deleted successfully";
            }

        } else {
            System.out.println("not valid id");
        }
        return "";
    }

    @Override
    public String deleteMovieByMovieName(String movie1, String movie2, String movie3) {

        if (movie1 != null && !movie1.isEmpty()
                && movie2 != null && !movie2.isEmpty()
                && movie3 != null && !movie3.isEmpty()) {

            int result[] = movieDAO.deleteMovieByMovieName(movie1, movie2, movie3);


            if (result[0] == 1) {
                System.out.println(  "Movie 1 Deleted Successfully");
            } else {
                System.out.println("Movie 1 Not Found");
            }

            if (result[1] == 1) {
                System.out.println("Movie 2 Deleted Successfully");
            } else {
                System.out.println("Movie 2 Not Found");
            }

            if (result[2] == 1) {
                System.out.println("Movie 3 Deleted Successfully");
            } else {
                System.out.println("Movie 3 Not Found");
            }

            if (result[0] == 0 && result[1] == 0 && result[2] == 0) {
                return "All Movies Not Found";
            }else if (result[0] == 1 && result[1] == 1 && result[2] == 1) {
                return "All Movies Deleted Successfully";
            }else {
                return "Some Movies Deleted Successfully";
            }

        } else {
            return "Invalid Movie Names";
        }
    }
}
