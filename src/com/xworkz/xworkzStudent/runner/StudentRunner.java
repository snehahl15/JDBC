package com.xworkz.xworkzStudent.runner;

import com.xworkz.xworkzStudent.controller.StudentController;
import com.xworkz.xworkzStudent.dto.StudentDTO;

public class StudentRunner {
    public static void main(String[] args) {
        String name;
        String course;
        long phoneNumber;
        String address;
        String college;
        int age;
        StudentController studentController = new StudentController();
     /* name = "sneha";
        course = "full stack developement";
        phoneNumber = 6363319267l;
        address = "Tumkur";
        college = "CIT,Gubbi";
        age = 21;*/
      /*  StudentController studentController = new StudentController();
        StudentDTO studentDTO1 = new StudentDTO();
       studentDTO1.setName("sneha");
        studentDTO1.setCourse("java");
        studentDTO1.setPhoneNumber(1234567890);
        studentDTO1.setAddress("tumkuru");
        studentDTO1.setCollege("cit,gubbi");
        studentDTO1.setAge(21);

        studentController.saveStudent( studentDTO1);

        StudentDTO studentDTO2 = new StudentDTO();
        studentDTO2.setName("meena");
        studentDTO2.setCourse("java");
        studentDTO2.setPhoneNumber(1234567890);
        studentDTO2.setAddress("tumkuru");
        studentDTO2.setCollege("cit,gubbi");
        studentDTO2.setAge(21);

        studentController.saveStudent( studentDTO2);
        StudentDTO studentDTO3 = new StudentDTO();
        studentDTO3.setName("komala");
        studentDTO3.setCourse("java");
        studentDTO3.setPhoneNumber(1234567890);
        studentDTO3.setAddress("tumkuru");
        studentDTO3.setCollege("cit,gubbi");
        studentDTO3.setAge(21);

        studentController.saveStudent( studentDTO3);


        StudentDTO studentDTO4 = new StudentDTO();
        studentDTO4.setName("kusuma");
        studentDTO4.setCourse("python");
        studentDTO4.setPhoneNumber(9878976543L);
        studentDTO4.setAddress("Bangalore");
        studentDTO4.setCollege("SIT,tumkuru");
        studentDTO4.setAge(22);

        studentController.saveStudent( studentDTO4);


        StudentDTO studentDTO5 = new StudentDTO();
        studentDTO5.setName("pradeep");
        studentDTO5.setCourse("AI ML");
        studentDTO5.setPhoneNumber(6363319267L);
        studentDTO5.setAddress("Bangalore");
        studentDTO5.setCollege("SSIT,tumkuru");
        studentDTO5.setAge(23);

        studentController.saveStudent( studentDTO5);*/


        // read data
studentController.getAllStudents();
    }

}
