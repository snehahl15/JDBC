package com.xworkz.xworkzStudent.dao;

import com.xworkz.xworkzStudent.dto.StudentDTO;

public interface StudentDao {
    void saveStudentData(StudentDTO studentDTO1);

    StudentDTO getAllStudents();
}
