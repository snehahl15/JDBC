package com.xworkz.bikes.dao;

import com.xworkz.bikes.dto.BikeDTO;

import java.util.List;

public interface BikeDao {
    // save bike
    void saveBike(BikeDTO bikeDTO);

    // get all bikes
    List<BikeDTO> getAllBikes();

    // update bike
    void updateBike(BikeDTO bikeDTO);

    // delete bike
    void deleteBike(int id);

    // get bike by id
    BikeDTO getBikeById(int id);

    // search bike by name
    List<BikeDTO> searchBikeByName(String bikeName);

    // count bikes
    int countBikes();

    // get bikes by price
    List<BikeDTO> getBikesByPrice(double price);

    // get bikes by colour
    List<BikeDTO> getBikesByColour(String colour);


}
