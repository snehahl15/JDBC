package com.xworkz.bikes.service;

import com.xworkz.bikes.dto.BikeDTO;

import java.util.List;

public interface BikeService {

    String saveBike(BikeDTO bikeDTO);
    List<BikeDTO> getAllBikes();
    BikeDTO getBikeById(int id);
}
