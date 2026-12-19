package com.xworkz.bikes.runner;

import com.xworkz.bikes.controller.BikeController;
import com.xworkz.bikes.dto.BikeDTO;

public class BikesRunner {


        public static void main(String[] args) {
            BikeController bikeController = new BikeController();

            BikeDTO bikeDTO = new BikeDTO();

            bikeDTO.setBikeName("Classic 350");
            bikeDTO.setModel("Classic");
            bikeDTO.setPrice(195000);
            bikeDTO.setColor("Black");
            bikeDTO.setEngineCC(349);
            bikeDTO.setMileage(35.5);


            bikeController.saveBike(bikeDTO);

            BikeDTO bikeDTO1 = new BikeDTO();

            bikeDTO1.setBikeName("betallian black bullet 350");
            bikeDTO1.setModel("Classic");
            bikeDTO1.setPrice(195000);
            bikeDTO1.setColor("Black");
            bikeDTO1.setEngineCC(349);
            bikeDTO1.setMileage(35.5);

            bikeController.saveBike(bikeDTO1);


        }
    }

