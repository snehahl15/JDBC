package com.xworkz.netflix.dao;

import com.xworkz.netflix.dto.NetflixDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NetflixDaoImpl implements  NetflixDao{

    String url = "jdbc:mysql://localhost:3306/ott_platform_db";
    String userName = "root";
    String password ="Sneha@15";


    @Override
    public int saveData(NetflixDTO netflixDTO) {

        System.out.println("DAO layer");

        Connection connection = null;
        Statement statement = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = getConnection();
            statement = connection.createStatement();

            String sql = "INSERT INTO netflix(movieName,genre,language,rating) VALUES('"+netflixDTO.getId()+"','"
                    + netflixDTO.getMovieName() + "','"
                    + netflixDTO.getGenre() + "','"
                    + netflixDTO.getLanguage() + "',"
                    + netflixDTO.getRating() + ")";

            int result = statement.executeUpdate(sql);

            System.out.println(result);

            return result;

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);

        } finally {

            try {
                if (statement != null) {
                    statement.close();
                }

                if (connection != null) {
                    connection.close();
                }

            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override
    public List<NetflixDTO> getAllData() {

        System.out.println("Reading data in DAO layer");

        List<NetflixDTO> netflixDTOList = new ArrayList<>();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection = getConnection();

            Statement statement = connection.createStatement();

            String sql = "SELECT * FROM netflix";

            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {

                NetflixDTO netflixDTO = new NetflixDTO();

                netflixDTO.setId(resultSet.getInt("id"));
                netflixDTO.setMovieName(resultSet.getString("movieName"));
                netflixDTO.setGenre(resultSet.getString("genre"));
                netflixDTO.setLanguage(resultSet.getString("language"));
                netflixDTO.setRating(resultSet.getDouble("rating"));

                netflixDTOList.add(netflixDTO);
            }

            resultSet.close();
            statement.close();
            connection.close();

            return netflixDTOList;

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Connection getConnection() throws SQLException {

        Connection connection =
                DriverManager.getConnection(url, userName, password);

        return connection;
    }
}
