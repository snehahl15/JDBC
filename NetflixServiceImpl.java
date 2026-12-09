package com.xworkz.netflix.service;

import com.xworkz.netflix.dao.NetflixDao;
import com.xworkz.netflix.dao.NetflixDaoImpl;
import com.xworkz.netflix.dto.NetflixDTO;

import java.util.List;

public class NetflixServiceImpl implements  NetflixService {

    NetflixDao netflixDao = new NetflixDaoImpl();

    @Override
    public int saveData(NetflixDTO netflixDTO) {

        System.out.println("Service layer");

        return netflixDao.saveData(netflixDTO);
    }

    @Override
    public List<NetflixDTO> getAllData() {

        System.out.println("Reading data in service layer");

        return netflixDao.getAllData();
    }
}
