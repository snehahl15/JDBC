package com.xworkz.bookmyshow.Runner;

import com.xworkz.bookmyshow.controller.UserController;
import com.xworkz.bookmyshow.dto.UserDTO;

import java.util.List;

public class Runner {
    public static void main(String[] args) {
        UserController userController = new UserController();

        UserDTO userDTO = new UserDTO();
     /*   userDTO.setUserId(1);
        userDTO.setUserName("parichith");
        userDTO.setEmail("parichith@gmail.com");
        userDTO.setPassword("pari123");
        userDTO.setMobileNumber(9104856400L);
        userDTO.setGender("male");
        userDTO.setAge(25);
        userDTO.setCity("sira");
        userDTO.setRole("USER");
        userDTO.setActive(true);

     String result = userController.validateAndSave(userDTO);
      System.out.println(result);
////r*/
//        List<UserDTO> userDTOS = userController.getAllUsers();
//       for (UserDTO dto:userDTOS){
//           System.out.println(dto);
//       }

       //updateNameByID(values1,value2);


       //u
        //need to update user name baed on ID
        //upd tablen set name = value1 where id = values2;
   //      updateNameByID(values1,value2);
        //upd tablen set name ='"+value1+"'" where id = values2;

        // updatpasswordbyID



/*System.out.println(userController.getEmailByName("komala"));*/


        //d

        /*String name = userController.getNameByEmail("bhagya@gmail.com");

        System.out.println("Name: " + name);*/

        /*String age = userController.getAgeByEmail("sneha@gmail.com");

        System.out.println("Age: " + age);*/

        /*String result = userController.getPasswordById(1);

        System.out.println("Result: " + result);


*/

      /* String phoneNo = userController.getPhoneNoByEmail("sneha@gmail.com");

        System.out.println("Result: " + phoneNo);*/


 /*   String result = userController.updateNameById(1, "Pradeep GA");

        System.out.println("Result: " + result);*/


/*        String result = userController.updateEmailById(1, "sneha1547@gmail.com");

        System.out.println("Result: " + result);*/

      String result = userController.updateAgeById(1, 20);

        System.out.println("Result: " + result);
/*        String result = userController.updatePasswordById(1, "Sneha@15");

        System.out.println("Result: " + result);*/
/*
        String result = userController.updatePhoneNoById(1, "7411987718");

        System.out.println("Result: " + result);*/

   /*     String result = userController.updateGenderById(1, "male");

        System.out.println("Result: " + result);*/
        /*String result = userController.updateCityById(1, "Bengaluru");

        System.out.println("Result: " + result);
*/

       /* String[] result = userController.getNameAndEmailById(1);

        System.out.println("User Name: " + result[0]);
        System.out.println("Email: " + result[1]);*/

        /*Object[] result = userController.getMobileNumberAndEmail(2);
        System.out.println("Mobile numbe:"+result[0]);
        System.out.println("Email:"+result[1]);*/

         /*  Object[] result = userController.getAgeAndUserNameByEmail("honnesh@gmail.com");
           for (Object object :result){
               System.out.println(object);*/
           }

    }

