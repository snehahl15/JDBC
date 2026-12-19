package com.xworkz.bikes.dao;

import com.xworkz.bikes.dto.BikeDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BikeDaoImpl implements  BikeDao {
    String url = "jdbc:mysql://localhost:3306/royal_enfield_db";
    String user = "root";
    String password = "Sneha@15";

    // helper method
    public Connection getConnection() throws SQLException {

        Connection connection =
                DriverManager.getConnection(url, user, password);

        return connection;
    }



    @Override
    public void saveBike(BikeDTO bikeDTO) {

        System.out.println("You are in DAO layer");

        String sql = "INSERT INTO bikes(bike_name, model, price, colour, engine_cc, mileage) VALUES(?,?,?,?,?,?)";

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection = getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            preparedStatement.setString(1, bikeDTO.getBikeName());
            preparedStatement.setString(2, bikeDTO.getModel());
            preparedStatement.setDouble(3, bikeDTO.getPrice());
            preparedStatement.setString(4, bikeDTO.getColor());
            preparedStatement.setInt(5, bikeDTO.getEngineCC());
            preparedStatement.setDouble(6, bikeDTO.getMileage());

            int result = preparedStatement.executeUpdate();

            System.out.println(result + " row inserted");

            preparedStatement.close();
            connection.close();

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<BikeDTO> getAllBikes() {

        List<BikeDTO> list = new ArrayList<BikeDTO>();

        String sql = "SELECT * FROM bikes";

        try {
            Connection connection = getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {

                BikeDTO bikeDTO = new BikeDTO();

                bikeDTO.setId(resultSet.getInt("id"));
                bikeDTO.setBikeName(resultSet.getString("bike_name"));
                bikeDTO.setModel(resultSet.getString("model"));
                bikeDTO.setPrice(resultSet.getDouble("price"));
                bikeDTO.setColor(resultSet.getString("colour"));
                bikeDTO.setEngineCC(resultSet.getInt("engine_cc"));
                bikeDTO.setMileage(resultSet.getDouble("mileage"));

                list.add(bikeDTO);
            }

            resultSet.close();
            preparedStatement.close();
            connection.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public void updateBike(BikeDTO bikeDTO) {

    }

    @Override
    public void deleteBike(int id) {

    }

    @Override
    public BikeDTO getBikeById(int id) {

        BikeDTO bikeDTO = null;

        String sql = "SELECT * FROM bikes WHERE id = ?";

        try {
            Connection connection = getConnection();

            PreparedStatement preparedStatement =
                    connection.prepareStatement(sql);

            preparedStatement.setInt(1, id);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {

                bikeDTO = new BikeDTO();

                bikeDTO.setId(resultSet.getInt("id"));
                bikeDTO.setBikeName(resultSet.getString("bike_name"));
                bikeDTO.setModel(resultSet.getString("model"));
                bikeDTO.setPrice(resultSet.getDouble("price"));
                bikeDTO.setColor(resultSet.getString("colour"));
                bikeDTO.setEngineCC(resultSet.getInt("engine_cc"));
                bikeDTO.setMileage(resultSet.getDouble("mileage"));
            }

            resultSet.close();
            preparedStatement.close();
            connection.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return bikeDTO;
    }

    @Override
    public List<BikeDTO> searchBikeByName(String bikeName) {
        return List.of();
    }

    @Override
    public int countBikes() {
        return 0;
    }

    @Override
    public List<BikeDTO> getBikesByPrice(double price) {
        return List.of();
    }

    @Override
    public List<BikeDTO> getBikesByColour(String colour) {
        return List.of();
    }


}
