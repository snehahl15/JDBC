package com.xworkz.bookmyshow.service;

import com.xworkz.bookmyshow.dto.UserDTO;

import java.util.List;

public interface UserService {
    String validateAndSave(UserDTO userDTO);

    List<UserDTO> getAllUsers();

    String getEmailByName(String userName);
    String getNameByEmail(String email);

    public String getAgeByEmail(String email);
    public String getPasswordById(int id);
    public String getPhoneNoByEmail(String email);

    public String updateNameById(int userId, String userName);

    public String updateEmailById(int userId, String email);
    public String updateAgeById(int userId, int age);
    public String updatePasswordById(int userId, String password);
    public String updatePhoneNoById(int userId, String phoneNo);
    public String updateGenderById(int userId, String gender);
    public String updateCityById(int userId, String city);

    String[] getNameAndEmailById(int id);

     Object[] getMobileNumberAndEmailById(int id);
    public Object[] getAgeAndUserNameByEmail(String email);



}
