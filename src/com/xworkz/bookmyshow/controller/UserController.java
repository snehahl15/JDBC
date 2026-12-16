package com.xworkz.bookmyshow.controller;

import com.xworkz.bookmyshow.dto.UserDTO;
import com.xworkz.bookmyshow.service.UserService;
import com.xworkz.bookmyshow.service.UserServiceImpl;

import java.util.List;

public class UserController {
    UserService userService = new UserServiceImpl();

    public String validateAndSave(UserDTO userDTO) {

        return userService.validateAndSave(userDTO);
    }

    public List<UserDTO> getAllUsers() {

        return userService.getAllUsers();
    }

    public String getEmailByName(String userName){
      return    userService.getEmailByName(userName);

    }

    public String getNameByEmail(String email) {

        System.out.println("Controller");

        String name = userService.getNameByEmail(email);

        return name;
    }

    public String getAgeByEmail(String email) {

        System.out.println("Controller");

        String age = userService.getAgeByEmail(email);

        return age;
    }


    public String getPasswordById(int id) {

        System.out.println("Controller");

        String result = userService.getPasswordById(id);

        return result;
    }


    public String getPhoneNoByEmail(String email) {

        System.out.println("Controller");

        String phoneNo = userService.getPhoneNoByEmail(email);

        return phoneNo;
    }


    public String updateNameById(int userId, String userName) {

        System.out.println("Controller");

        String result = userService.updateNameById(userId, userName);

        return result;
    }


    public String updateEmailById(int userId, String email) {

        System.out.println("Controller");

        String result = userService.updateEmailById(userId, email);

        return result;
    }

    public String updateAgeById(int userId, int age) {

        System.out.println("Controller");

        String result = userService.updateAgeById(userId, age);

        return result;
    }

    public String updatePasswordById(int userId, String password) {

        System.out.println("Controller");

        String result = userService.updatePasswordById(userId, password);

        return result;
    }

    public String updatePhoneNoById(int userId, String phoneNo) {

        System.out.println("Controller");

        String result = userService.updatePhoneNoById(userId, phoneNo);

        return result;
    }

    public String updateGenderById(int userId, String gender) {

        System.out.println("Controller");

        String result = userService.updateGenderById(userId, gender);

        return result;
    }

    public String updateCityById(int userId, String city) {

        System.out.println("Controller");

        String result = userService.updateCityById(userId, city);

        return result;
    }

    public String[] getNameAndEmailById(int id) {

        System.out.println("Controller: Getting user name and email");

        return userService.getNameAndEmailById(id);
    }

    public Object[] getMobileNumberAndEmail(int id){

        System.out.println("controller: getting mobile number and email");
        return  userService.getMobileNumberAndEmailById(id);
    }
    public Object[] getAgeAndUserNameByEmail(String email){
        System.out.println("controller:getting age and username");
        return  userService.getAgeAndUserNameByEmail(email);
    }

}
