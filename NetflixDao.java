package com.xworkz.netflix.dao;

import com.xworkz.netflix.dto.NetflixDTO;

import java.util.List;

public interface NetflixDao {
    int saveData(NetflixDTO netflixDTO);

    List<NetflixDTO> getAllData();
}
