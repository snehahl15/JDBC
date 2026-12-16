package com.xworkz.bookmyshow.dao;

import com.xworkz.bookmyshow.dto.MovieDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MovieDAOImpl implements MovieDAO {


    String url = "jdbc:mysql://localhost:3306/book_myshow_db";
    String userName = "root";
    String password = "Sneha@15";

    @Override
    public int saveData(MovieDTO movieDTO) {

        Connection connection = null;
        Statement statement = null;
        int result = 0;
        System.out.println("DAO layer");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = getConnection();
            statement = connection.createStatement();

            String sql = "INSERT INTO movies(movie_name,language,genre,duration,release_date,certificate,rating,ticket_price,is_available) VALUES('"
                    + movieDTO.getMovieName() + "','"
                    + movieDTO.getLanguage() + "','"
                    + movieDTO.getGenre() + "','"
                    + movieDTO.getDuration() + "','"
                    + movieDTO.getReleaseDate() + "','"
                    + movieDTO.getCertificate() + "','"
                    + movieDTO.getRating() + "','"
                    + movieDTO.getTicketPrice() + "','"
                    + movieDTO.isAvailable() + "')";

            result = statement.executeUpdate(sql); //1

            System.out.println(result);

            return result;
            //1


        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Database error: " + e.getMessage());
            // throw new RuntimeException(e);

        } finally {
            try {
                if (statement != null) {
                    statement.close();
                  //  System.out.println("Statement closed");
                }

                if (connection != null) {
                    connection.close();
                  //  System.out.println("Connection closed");
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return result;

    }

    @Override
    public List<MovieDTO> getAllMovies() {


        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;

        List<MovieDTO> movieDTOS = new ArrayList<>();

        System.out.println("Reading movie data in DAO layer");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = getConnection();

            statement = connection.createStatement();

            String sql = "SELECT * FROM movies";

            resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {

                MovieDTO movieDTO = new MovieDTO();

                movieDTO.setMovieId(resultSet.getInt("movie_id"));
                movieDTO.setMovieName(resultSet.getString("movie_name"));
                movieDTO.setLanguage(resultSet.getString("language"));
                movieDTO.setGenre(resultSet.getString("genre"));
                movieDTO.setDuration(resultSet.getInt("duration"));
                movieDTO.setReleaseDate(resultSet.getString("release_date"));
                movieDTO.setCertificate(resultSet.getString("certificate"));
                movieDTO.setRating(resultSet.getDouble("rating"));
                movieDTO.setTicketPrice(resultSet.getDouble("ticket_price"));
                movieDTO.setAvailable(resultSet.getBoolean("is_available"));

                movieDTOS.add(movieDTO);
            }

            return movieDTOS;

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        } finally {

            try {
                if (resultSet != null) {
                    resultSet.close();
                    System.out.println("ResultSet closed");
                }

                if (statement != null) {
                    statement.close();
                    System.out.println("Statement closed");
                }

                if (connection != null) {
                    connection.close();
                    System.out.println("Connection closed");
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public int updateNameById(int movieId, String movieName) {
        Connection connection = null;
        Statement statement = null;
        int result = 0;

        System.out.println("");
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = getConnection();
            statement = connection.createStatement();

            String sql = "UPDATE movies SET movie_name = '"
                    + movieName + "' WHERE movie_id = " + movieId;

            result = statement.executeUpdate(sql);

            System.out.println(result);
            return result;


        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
        finally{


        try {
            if (statement != null) {
                statement.close();
                //System.out.println("Statement closed");
            }

            if (connection != null) {
                connection.close();
                //System.out.println("Connection closed");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
        return result;
}

    @Override
    public int updateLanguageById(int movieId, String language) {

        Connection connection = null;
        Statement statement = null;
        int result = 0;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = getConnection();
            statement = connection.createStatement();

            String sql = "UPDATE movies SET language = '"
                    + language + "' WHERE movie_id = " + movieId;

            result = statement.executeUpdate(sql);
            System.out.println(result);
            return result;


        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("database error:" + e.getMessage());
        } finally {


            try {
                if (statement != null) {
                    statement.close();
                    //System.out.println("Statement closed");
                }

                if (connection != null) {
                    connection.close();
                    //System.out.println("Connection closed");
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return result;
    }

    @Override
    public int updateGenreById(int movieID, String genre) {

        Connection connection = null;
        Statement statement = null;
        int result = 0;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = getConnection();
            statement = connection.createStatement();

            String sql = "UPDATE movies SET genre = '"
                    + genre + "' WHERE movie_id = " + movieID;

            result = statement.executeUpdate(sql);
            System.out.println(result);

            return result;


        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("database error:" + e.getMessage());

        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
                if (statement != null) {
                    statement.close();
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }
    }
        return result ;
    }

    @Override
    public int updateDurationById(int movieId, int duration) {

        Connection connection = null;
        Statement statement = null;
        int result = 0;

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection =getConnection();
            statement = connection.createStatement();

            String sql = "UPDATE movies SET duration = '"
                    + duration + "' WHERE movie_id = " + movieId;

            result = statement.executeUpdate(sql);
            System.out.println(result);

        } catch (ClassNotFoundException |SQLException e) {
            System.out.println("database error "+e.getMessage());
        }finally {
            try {
                if (connection!=null){
                    connection.close();
                }
                if (connection!= null){
                    statement.close();
                }
            }catch (SQLException e){
                e.printStackTrace();
            }
        }
        return result;
    }

    @Override
    public int updateReleaseDateById(int movieId, String releaseDate) {

        Connection connection = null;
        Statement statement = null;
        int result = 0;

        System.out.println("DAO");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = getConnection();
            statement = connection.createStatement();

            String sql = "UPDATE movies SET release_date = '"
                    + releaseDate + "' WHERE movie_id = " + movieId;

            result = statement.executeUpdate(sql);

            System.out.println(result);
            return result;

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Database error: " + e.getMessage());

        } finally {
            try {
                if (statement != null) {
                    statement.close();
                }

                if (connection != null) {
                    connection.close();
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return result;
    }

    @Override
    public int updateCertificateById(int movieId, String certificate) {

        Connection connection = null;
        Statement statement = null;
        int result = 0;

        System.out.println("DAO");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = getConnection();
            statement = connection.createStatement();

            String sql = "UPDATE movies SET certificate = '"
                    + certificate + "' WHERE movie_id = " + movieId;

            result = statement.executeUpdate(sql);

            System.out.println(result);
            return result;

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Database error: " + e.getMessage());

        } finally {
            try {
                if (statement != null) {
                    statement.close();
                }

                if (connection != null) {
                    connection.close();
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return result;
    }

    @Override
    public int updateRatingById(int movieId, double rating) {

        Connection connection = null;
        Statement statement = null;
        int result = 0;

        System.out.println("DAO");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = getConnection();
            statement = connection.createStatement();

            String sql = "UPDATE movies SET rating = "
                    + rating + " WHERE movie_id = " + movieId;

            result = statement.executeUpdate(sql);

            System.out.println(result);
            return result;

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Database error: " + e.getMessage());

        } finally {
            try {
                if (statement != null) {
                    statement.close();
                }

                if (connection != null) {
                    connection.close();
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return result;
    }

    @Override
    public int updateTicketPriceById(int movieId, double ticketPrice) {

        Connection connection = null;
        Statement statement = null;
        int result = 0;

        System.out.println("DAO");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = getConnection();
            statement = connection.createStatement();

            String sql = "UPDATE movies SET ticket_price = "
                    + ticketPrice + " WHERE movie_id = " + movieId;

            result = statement.executeUpdate(sql);

            System.out.println(result);
            return result;

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Database error: " + e.getMessage());

        } finally {
            try {
                if (statement != null) {
                    statement.close();
                }

                if (connection != null) {
                    connection.close();
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return result;
    }

    @Override
    public String getMovieNameById(int movieId){

        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;
        String sql = null;
        String name ="name not found";


        try{
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = getConnection();
            statement = connection.createStatement();

            sql =  "select movie_name from movies where movie_id = '"+movieId+"'";

            resultSet = statement.executeQuery(sql);

            if (resultSet.next()){
                name = resultSet.getString("movie_name");
            }

        }catch (ClassNotFoundException |SQLException e){
            System.out.println("Database error:"+e.getMessage());
        }
        finally {
            try {
                if (resultSet!=null&& statement!=null&& connection!=null){
                    resultSet.close();
                    statement.close();
                    connection.close();
                }
            }catch (SQLException e){
                throw  new RuntimeException(e);
            }
        }
        return name;
    }

    @Override
    public List<Object[]> getLanguageAndReleaseDateAndTicketPriceByMovieName(String movieName) {
         Connection connection = null;
         Statement statement = null;
         ResultSet resultSet = null ;
         String sql = null;

         List<Object[]> list = new ArrayList<Object[]>();

         try{

             Class.forName("com.mysql.cj.jdbc.Driver");
             connection = getConnection();
             statement =connection.createStatement();
             sql = "select language,release_date,ticket_price From movies where movie_name = '"+movieName+"'";
             resultSet =statement.executeQuery(sql);

             while (resultSet.next()){
                 Object[] objects = new Object[3];
                objects[0] = resultSet.getObject("language");
                objects[1] = resultSet.getObject("release_date");
                objects[2] = resultSet.getObject("ticket_price");
                list.add(objects);
             }

         }catch (ClassNotFoundException  | SQLException e ) {
             System.out.println("Database Error:" + e.getMessage());
         }
         finally {
             try {
                 if (resultSet!=null&&statement!=null&&connection!=null){
                     resultSet.close();
                     statement.close();
                     connection.close();
                 }
             }catch (SQLException e){
                 System.out.println("Database Error:"+e.getMessage());
             }
         }
        return list;
    }


    public  int updateTicketPriceBYGenre(String genre,double ticketPrice){

        Connection connection = null;
         PreparedStatement statement = null;
        String sql = null;
        int result =0;

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection =getConnection();

            sql ="update movies  set ticket_price = ?  where  genre = ?";

            statement= connection.prepareStatement(sql);

            statement.setDouble(1,ticketPrice);
            statement.setString(2,genre);

             result =statement.executeUpdate();
            System.out.println(result);


        }catch (ClassNotFoundException | SQLException e){
            System.out.println("Database Error:"+e.getMessage());
        }finally {
            try {
                if (statement!=null&&connection!=null){
                    statement.close();
                    connection.close();
                }
            }catch (SQLException e){
                System.out.println("Database Error:"+e.getMessage());
            }
        }


          return  result;

    }


    @Override
    public int deleteMovieNameById(int id) {

        Connection connection = null;
        PreparedStatement statement = null;
        String sql = null;
        int result =0;

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection =getConnection();

            sql ="delete  from movies where movie_id =?";

            statement= connection.prepareStatement(sql);

            statement.setInt(1,id);


            result =statement.executeUpdate();
            System.out.println(result);


        }catch (ClassNotFoundException | SQLException e){
            System.out.println("Database Error:"+e.getMessage());
        }finally {
            try {
                if (statement!=null&&connection!=null){
                    statement.close();
                    connection.close();
                }
            }catch (SQLException e){
                System.out.println("Database Error:"+e.getMessage());
            }
        }


        return  result;

    }

    @Override
    public int[] deleteMovieByMovieName(String movie1, String movie2, String movie3) {

        Connection connection = null;
        PreparedStatement statement = null;
        String sql = null;
        int result =0;
        int result1=0;
        int result2=0;

        int[] results = new int[3];

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection =getConnection();

            sql ="DELETE FROM movies WHERE movie_name = ? ";


            statement= connection.prepareStatement(sql);

            statement.setString(1,movie1);
             result = statement.executeUpdate();


           /* statement.setString(1,movie2);
            result1 = statement.executeUpdate();

            statement.setString(1,movie3);
            result2= statement.executeUpdate();*/

            /*if (result == 1) {
                System.out.println("Movie 1 deleted successfully");
            } else {
                System.out.println("Movie 1 not deleted");
            }*/


            statement.setString(1, movie2);
            result1 = statement.executeUpdate();

            /*if (result1 == 1) {
                System.out.println("Movie 2 deleted successfully");
            } else {
                System.out.println("Movie 2 not deleted");
            }*/


            statement.setString(1, movie3);
            result2 = statement.executeUpdate();

            /*if (result2 == 1) {
                System.out.println("Movie 3 deleted successfully");
            } else {
                System.out.println("Movie 3 not deleted");
            }*/




            results[0] = result;
            results[1] = result1;
            results[2] =result2;



        }catch (ClassNotFoundException | SQLException e){
            System.out.println("Database Error:"+e.getMessage());
        }
        finally {
            try {
                if (statement!=null&&connection!=null){
                    statement.close();
                    connection.close();
                }
            }catch (SQLException e){
                System.out.println("Database Error:"+e.getMessage());
            }

        }


        return results;

    }



    public Connection getConnection () throws SQLException {

            Connection connection = DriverManager.getConnection(url, userName, password);

            return connection;
        }

}