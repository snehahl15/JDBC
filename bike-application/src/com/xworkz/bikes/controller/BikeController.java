package com.xworkz.bikes.controller;

import com.xworkz.bikes.dto.BikeDTO;
import com.xworkz.bikes.service.BikeService;
import com.xworkz.bikes.service.BikeServiceImpl;

import java.util.List;

public class BikeController {
    private BikeService bikeService = new BikeServiceImpl();

    public void saveBike(BikeDTO bikeDTO) {

        String result = bikeService.saveBike(bikeDTO);

        System.out.println(result);
    }

    public void getAllBikes() {

        List<BikeDTO> list = bikeService.getAllBikes();

        for (BikeDTO bikeDTO : list) {
            System.out.println(bikeDTO);
        }
    }


    public void getBikeById(int id) {

        BikeDTO bikeDTO = bikeService.getBikeById(id);


    }

}
