package com.xworkz.xworkzStudent.service;

import com.xworkz.xworkzStudent.dao.StudentDao;
import com.xworkz.xworkzStudent.dao.StudentDaoImpl;
import com.xworkz.xworkzStudent.dto.StudentDTO;

public class ServiceImpl implements StudentService{
    StudentDao studentDao = new StudentDaoImpl();

    @Override
    public String saveStudentData(StudentDTO studentDTO1) {
        if (studentDTO1.getName() == null){
            return "invalid name";
        }
        if(studentDTO1.getAge()<18){
            return "invalid age";
        }
        if (studentDTO1.getAddress()==null){
            return"invalid address";

        }
        if (studentDTO1.getCourse() ==null){
            return "invalid course";

        }

        System.out.println("student service impl");
        System.out.println(studentDTO1.getName());

        studentDao.saveStudentData( studentDTO1);
        return "saved data successfully";
    }

    @Override
    public void  getAllStudents() {

        StudentDTO studentDTO = studentDao.getAllStudents();
        studentDTO.getName();
    }
}
