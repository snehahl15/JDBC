package com.xworkz.netflix;

import com.xworkz.netflix.controller.NetflixController;
import com.xworkz.netflix.dto.NetflixDTO;

public class NetflixRunner {
    public static void main(String[] args) {

        NetflixDTO netflixDTO = new NetflixDTO();
        netflixDTO.setId(1);
        netflixDTO.setMovieName("kantara");
        netflixDTO.setGenre("Action");
        netflixDTO.setLanguage("kannada");
        netflixDTO.setRating(4);


        NetflixController netflixController =  new NetflixController();
        netflixController.saveData(netflixDTO);


    }
}
