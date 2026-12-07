package com.xworkz.xworkzStudent.dao;

import com.xworkz.xworkzStudent.dto.StudentDTO;

import java.sql.*;

public class StudentDaoImpl implements StudentDao{

    String url = "jdbc:mysql://localhost:3306/xworkz_student_db";
    String userName = "root";
    String password ="Sneha@15";
    @Override
    public void saveStudentData(StudentDTO studentDTO1) {

        System.out.println("DAO");
        System.out.println(studentDTO1.getName());

        String url = "jdbc:mysql://localhost:3306/xworkz_student_db";
        String userName = "root";
        String password ="Sneha@15";

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection(url,userName,password);

            Statement statement =connection.createStatement();
            String sql = "insert into students(name,course,phone_number,address,college,age) values('"+ studentDTO1.getName()+"','"+studentDTO1.getCourse()+"','"+studentDTO1.getPhoneNumber()+"','"+studentDTO1.getAddress()+"','"+studentDTO1.getCollege()+"','"+studentDTO1.getAge()+"')";
            int  result = statement.executeUpdate(sql);//
            System.out.println(result);

            connection.close();

        }catch (ClassNotFoundException e){
            throw  new RuntimeException();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Connection Successfully");


    }

    @Override
    public StudentDTO getAllStudents() {
        System.out.println("read data");
        String sql =  "SELECT * FROM xworkz_student_db.students";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection =DriverManager.getConnection(url,userName,password);

           Statement statement = connection.createStatement();
           ResultSet row = statement.executeQuery(sql);
           System.out.println(row);
           System.out.println(row.next());

           while (row.next()) {
               StudentDTO studentDTO = new StudentDTO();  //1    row data 1      2   new obj set 2     3 roe obj 3

           String name  = row.getString("name");
           String course = row.getString("course");
           long phoneNumber = row.getLong("phone_number");
           


               /*studentDTO.setName(row.getString("name"));


               System.out.println(row.getInt(1));
               System.out.println(row.getString(2));
               System.out.println(row.getString("course"));
               System.out.println(row.getLong("phone_number"));
               System.out.println(row.getString("address"));
               System.out.println(row.getString("college"));
               System.out.println(row.getInt("age"));*/
           }

           statement.close();
           connection.close();


        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }





}
