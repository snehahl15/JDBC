package com.xworkz.bookmyshow.dto;

import lombok.*;

@Setter
@Getter
@ToString
@Data
@AllArgsConstructor
@NoArgsConstructor

public class UserDTO {

   private int userId;
    private  String userName;
    private  String email;
   private String password;
   private long mobileNumber;
   private String gender;
   private int age;
   private String city;
 private    String role;
  private   boolean isActive;
}
