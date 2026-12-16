package com.xworkz.bookmyshow.service;

import com.xworkz.bookmyshow.dao.UserDAO;
import com.xworkz.bookmyshow.dao.UserDAOImpl;
import com.xworkz.bookmyshow.dto.UserDTO;

import java.util.ArrayList;
import java.util.List;

public class UserServiceImpl implements UserService {

    UserDAO userDao = new UserDAOImpl();

    @Override
    public String validateAndSave(UserDTO userDTO) {

        if (userDTO == null) {
            // System.out.println("UserDTO is null");
            return "UserDTO is null";
        }

        if (userDTO.getUserId() <= 0) {
            // System.out.println("Invalid user ID");
            return "Invalid user ID";
        }

        if (userDTO.getUserName() == null || userDTO.getUserName().isEmpty()) {
            // System.out.println("Invalid username");
            return "Invalid username";
        }

        if (userDTO.getEmail() == null || userDTO.getEmail().isEmpty()) {
            //  System.out.println("Invalid email");
            return "Invalid email";
        }

        if (userDTO.getPassword() == null || userDTO.getPassword().isEmpty()) {
            //  System.out.println("Invalid password");
            return "Invalid password";
        }

        if (userDTO.getMobileNumber() <= 0) {
            //  System.out.println("Invalid mobile number");
            return "Invalid mobile number";
        }

        if (userDTO.getGender() == null || userDTO.getGender().isEmpty()) {
            //  System.out.println("Invalid gender");
            return "Invalid gender";
        }

        if (userDTO.getAge() < 18) {
            //  System.out.println("Invalid age");
            return "Invalid age";
        }

        if (userDTO.getCity() == null || userDTO.getCity().isEmpty()) {
            //   System.out.println("Invalid city");
            return "Invalid city";
        }

        if (userDTO.getRole() == null || userDTO.getRole().isEmpty()) {
            //  System.out.println("Invalid role");
            return "Invalid role";
        }
        int result = userDao.saveData(userDTO);
        if (result > 0) {
            return " user data saved ";
        } else {
            return "not saved";
        }


    }

    @Override
    public List<UserDTO> getAllUsers() {
        return userDao.getAllUsers();
    }

    @Override
    public String getEmailByName(String userName) {
        System.out.println("service");
        if (userName != null && userName.isEmpty()) {
            return "invalid UserName";


        }
        String email = userDao.getEmailByName(userName);
        if (email != null || email.isEmpty()) {

            return email;

        } else {
            System.out.println("mot found");
            return null;
        }


    }

    @Override
    public String getNameByEmail(String email) {

        if (email == null || email.isEmpty()) {
            System.out.println("Email is invalid");
            return "Email is invalid";
        }

        String name = userDao.getNameByEmail(email);

        if (name != null && !name.equals("name not found")) {
            System.out.println("Name found");
            return name;
        } else {
            System.out.println("Name not found");
            return "name not found";
        }
    }

    @Override
    public String getAgeByEmail(String email) {

        if (email == null || email.isEmpty()) {
            System.out.println("Email is invalid");
            return "Email is invalid";
        }

        int age = userDao.getAgeByEmail(email);

        if (age > 0) {
            System.out.println("Age found");
            return "Age is: " + age;
        } else {
            System.out.println("Age not found");
            return "Age not found";
        }
    }

    @Override
    public String getPasswordById(int id) {

        if (id <= 0) {
            System.out.println("ID is invalid");
            return "ID is invalid";
        }

        String password = userDao.getPasswordById(id);

        if (password != null && !password.equals("password not found")) {
            System.out.println("Password found");
            return "Password found :" + password;
        } else {
            System.out.println("Password not found");
            return "Password not found";
        }
    }

    @Override
    public String getPhoneNoByEmail(String email) {

        if (email == null || email.isEmpty()) {
            System.out.println("Email is invalid");
            return "Email is invalid";
        }

        String phoneNo = userDao.getPhoneNoByEmail(email);

        if (phoneNo != null && !phoneNo.equals("phone number not found")) {
            System.out.println("Phone number found");
            return "Phone number: " + phoneNo;
        } else {
            System.out.println("Phone number not found");
            return "Phone number not found";
        }
    }


    @Override
    public String updateNameById(int userId, String userName) {

        if (userId <= 0) {
            return "Invalid user ID";
        }

        if (userName == null || userName.isEmpty()) {
            return "Invalid user name";
        }

        int result = userDao.updateNameById(userId, userName);

        if (result > 0) {
            return "User name updated successfully for ID: "
                    + userId + ". New name: " + userName;
        } else {
            return "User name not updated for ID: " + userId;
        }
    }

    @Override
    public String updateEmailById(int userId, String email) {

        if (userId <= 0) {
            return "Invalid user ID";
        }

        if (email == null || email.isEmpty()) {
            return "Invalid email";
        }

        int result = userDao.updateEmailById(userId, email);

        if (result > 0) {
            return "Email updated successfully for User ID: "
                    + userId + ". New email: " + email;
        } else {
            return "Email not updated for User ID: " + userId;
        }
    }

    @Override
    public String updateAgeById(int userId, int age) {

        if (userId <= 0) {
            return "Invalid user ID";
        }

        if (age <= 0) {
            return "Invalid age";
        }

        int result = userDao.updateAgeById(userId, age);

        if (result > 0) {
            return "Age updated successfully for User ID: "
                    + userId + ". New age: " + age;
        } else {
            return "Age not updated for User ID: " + userId;
        }
    }

    @Override
    public String updatePasswordById(int userId, String password) {

        if (userId <= 0) {
            return "Invalid user ID";
        }

        if (password == null || password.isEmpty()) {
            return "Invalid password";
        }

        int result = userDao.updatePasswordById(userId, password);

        if (result > 0) {
            return "Password updated successfully for User ID: "
                    + userId;
        } else {
            return "Password not updated for User ID: " + userId;
        }
    }

    @Override
    public String updatePhoneNoById(int userId, String phoneNo) {

        if (userId <= 0) {
            return "Invalid user ID";
        }

        if (phoneNo == null || phoneNo.isEmpty()) {
            return "Invalid phone number";
        }

        int result = userDao.updatePhoneNoById(userId, phoneNo);

        if (result > 0) {
            return "Phone number updated successfully for User ID: "
                    + userId + ". New phone number: " + phoneNo;
        } else {
            return "Phone number not updated for User ID: " + userId;
        }
    }

    @Override
    public String updateGenderById(int userId, String gender) {

        if (userId <= 0) {
            return "Invalid user ID";
        }

        if (gender == null || gender.isEmpty()) {
            return "Invalid gender";
        }

        int result = userDao.updateGenderById(userId, gender);

        if (result > 0) {
            return "Gender updated successfully for User ID: "
                    + userId + ". New gender: " + gender;
        } else {
            return "Gender not updated for User ID: " + userId;
        }
    }

    @Override
    public String updateCityById(int userId, String city) {

        if (userId <= 0) {
            return "Invalid user ID";
        }

        if (city == null || city.isEmpty()) {
            return "Invalid city";
        }

        int result = userDao.updateCityById(userId, city);

        if (result > 0) {
            return "City updated successfully for User ID: "
                    + userId + ". New city: " + city;
        } else {
            return "City not updated for User ID: " + userId;
        }
    }

    @Override
    public String[] getNameAndEmailById(int id) {

        if (id > 0) {

            System.out.println("Valid user ID");

            String[] result = userDao.getNameAndEmailById(id);

            if (result[0] != null && result[1] != null) {
                System.out.println("User name and email retrieved successfully");
            }

            return result;

        } else {

            System.out.println("Invalid user ID");
        }

        return new String[2];
    }

    @Override
    public Object[] getMobileNumberAndEmailById(int id) {

        if (id > 0) {

            System.out.println("Valid user ID");

            Object[] result = userDao.getMobileNumberAndEmailById(id);

            if (result[0] != null && result[1] != null) {
                System.out.println("User mobile number and email retrieved successfully");
            }

            return result;

        } else {

            System.out.println("Invalid user ID");
        }
            return null;
        }

    @Override
    public Object[] getAgeAndUserNameByEmail(String email) {

        if (email != null && !email.isEmpty()) {
            System.out.println("valid email");

           Object[] result = userDao.getAgeAndUserNameByEmail(email);

           if (result[0]!=null &&result[1]!=null ){
               System.out.println("Age and user name retrieved successfully");

           }
           return  result;


        }else
            System.out.println("invalid email");
         return  null;
    }

}

