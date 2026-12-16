package com.xworkz.bookmyshow.dao;

import com.xworkz.bookmyshow.dto.UserDTO;

import java.util.List;
import java.util.Objects;

public interface UserDAO {
     int saveData(UserDTO userDTO);
     List<UserDTO> getAllUsers();



        String  getEmailByName(String name);
        String getNameByEmail(String email);
        int getAgeByEmail(String email);
        String getPasswordById(int id);
     String getPhoneNoByEmail(String email);

     int updateNameById(int userId, String userName);
     int updateEmailById(int userId, String email);
     int updateAgeById(int userId, int age);
     int updatePasswordById(int userId, String password);
     int updatePhoneNoById(int userId, String phoneNo);
    int updateGenderById(int userId, String gender);
    int updateCityById(int userId, String city);

    String[] getNameAndEmailById(int id);

    Object[] getMobileNumberAndEmailById(int id);
    Object[] getAgeAndUserNameByEmail(String email);
}
