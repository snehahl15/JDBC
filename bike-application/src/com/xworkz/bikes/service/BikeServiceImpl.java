package com.xworkz.bikes.service;

import com.xworkz.bikes.dao.BikeDao;
import com.xworkz.bikes.dao.BikeDaoImpl;
import com.xworkz.bikes.dto.BikeDTO;

import java.util.List;

public class BikeServiceImpl implements  BikeService{

    private BikeDao bikeDao = new BikeDaoImpl();
    @Override
    public String saveBike(BikeDTO bikeDTO) {

        if (bikeDTO.getBikeName() == null || bikeDTO.getBikeName().isEmpty()) {
            return "Invalid bike name";
        }

        if (bikeDTO.getPrice() <= 0) {
            return "Invalid bike price";
        }

        if (bikeDTO.getColor() == null || bikeDTO.getColor().isEmpty()) {
            return "Invalid bike colour";
        }

        bikeDao.saveBike(bikeDTO);

        return "Bike details saved successfully";
    }


    @Override
    public List<BikeDTO> getAllBikes() {
        return bikeDao.getAllBikes();
    }
    @Override
    public BikeDTO getBikeById(int id) {

        return bikeDao.getBikeById(id);
    }

}
