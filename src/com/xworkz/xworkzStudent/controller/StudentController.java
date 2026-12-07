package com.xworkz.xworkzStudent.controller;

import com.xworkz.xworkzStudent.dto.StudentDTO;
import com.xworkz.xworkzStudent.service.ServiceImpl;
import com.xworkz.xworkzStudent.service.StudentService;

public class StudentController {

    StudentService studentService = new ServiceImpl();

    public void saveStudent(StudentDTO studentDTO1){

        System.out.println("controller");
        System.out.println(studentDTO1.getName());
        String sdf = studentService.saveStudentData( studentDTO1);
        System.out.println(sdf);

    }
    public void getAllStudents(){
        System.out.println("controller read data");
        studentService.getAllStudents();






    }
}
