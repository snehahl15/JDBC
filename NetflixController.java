package com.xworkz.netflix.controller;

import com.xworkz.netflix.dto.NetflixDTO;
import com.xworkz.netflix.service.NetflixService;
import com.xworkz.netflix.service.NetflixServiceImpl;

public class NetflixController {

    public String saveData(NetflixDTO netflixDTO){
        System.out.println("controller");
        NetflixService netflixService = new NetflixServiceImpl();
        netflixService.saveData(netflixDTO);

return  "saved successfully";
    }
}
