package com.xworkz.hospital.dao;

import com.xworkz.hospital.dto.PatientDTO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PatientDaoImpl implements PatientDao {

    @Override
    public String savePatient(PatientDTO patientDTO) {
        System.out.println("Patient DAO");

        String url = "jdbc:mysql://localhost:3306/hospital_db";
        String userName = "root";
        String password = "Sneha@15";


        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection(url,userName,password);

            String sql = "INSERT INTO patients(patient_name, age, gender, phone_number, address) VALUES (?, ?, ?, ?, ?)";

            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setString(1,patientDTO.getPatientName());

            preparedStatement.setInt(2,patientDTO.getAge());
            preparedStatement.setString(3, patientDTO.getGender());
            preparedStatement.setLong(4, patientDTO.getPhoneNumber());
            preparedStatement.setString(5, patientDTO.getAddress());

            int rows =preparedStatement.executeUpdate();
            System.out.println("Rows Inserted"+rows);

            preparedStatement.close();
            connection.close();


        }catch (ClassNotFoundException e){
            throw new  RuntimeException();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return " ";
    }

}
