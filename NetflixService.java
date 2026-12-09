package com.xworkz.netflix.service;

import com.xworkz.netflix.dto.NetflixDTO;

import java.util.List;

public interface NetflixService {
    int saveData(NetflixDTO netflixDTO);

    List<NetflixDTO> getAllData();
}
