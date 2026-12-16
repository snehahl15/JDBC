package com.xworkz.bookmyshow.dao;

import com.xworkz.bookmyshow.dto.UserDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class UserDAOImpl implements  UserDAO {
    String url = "jdbc:mysql://localhost:3306/book_myshow_db";
    String userName = "root";
    String password = "Sneha@15";

    @Override
    public int saveData(UserDTO userDTO) {

        Statement statement = null;
        Connection connection = null;
        int result = 0;
        System.out.println("DAO layer");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

             connection = getConnection();

             statement = connection.createStatement();

            String sql = "INSERT INTO users(user_name,email,password,mobile_number,gender,age,city,role,is_active) VALUES('"
                    + userDTO.getUserName() + "','"
                    + userDTO.getEmail() + "','"
                    + userDTO.getPassword() + "','"
                    + userDTO.getMobileNumber() + "','"
                    + userDTO.getGender() + "','"
                    + userDTO.getAge() + "','"
                    + userDTO.getCity() + "','"
                    + userDTO.getRole() + "','"
                    + userDTO.isActive() + "')";

             result = statement.executeUpdate(sql);

            System.out.println(result);
           return  result;


        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("database error:"+e.getMessage());
        }finally {
            try {
                if (statement != null) {
                    statement.close();
                  //  System.out.println("Statement closed");
                }

                if (connection != null) {
                    connection.close();
                  //  System.out.println("Connection closed");
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return  result;
    }

    @Override
    public List<UserDTO> getAllUsers() {

        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;
        List<UserDTO> userDTOS = new ArrayList<>();

        System.out.println("Reading data in DAO layer");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = getConnection();

            statement = connection.createStatement();

            String sql = "SELECT * FROM users";

        resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {

                UserDTO userDTO = new UserDTO();

                userDTO.setUserId(resultSet.getInt("user_id"));
                userDTO.setUserName(resultSet.getString("user_name"));
                userDTO.setEmail(resultSet.getString("email"));
                userDTO.setPassword(resultSet.getString("password"));
                userDTO.setMobileNumber(resultSet.getLong("mobile_number"));
                userDTO.setGender(resultSet.getString("gender"));
                userDTO.setAge(resultSet.getInt("age"));
                userDTO.setCity(resultSet.getString("city"));
                userDTO.setRole(resultSet.getString("role"));
                userDTO.setActive(resultSet.getBoolean("is_active"));

                userDTOS.add(userDTO);
            }

            return userDTOS;

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }finally {
            try {
                if (resultSet != null) {
                    resultSet.close();
                    System.out.println("ResultSet closed");
                }

                if (statement != null) {
                    statement.close();
                    System.out.println("Statement closed");
                }

                if (connection != null) {
                    connection.close();
                    System.out.println("Connection closed");
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public String getEmailByName(String name) {
        System.out.println("DAO ");
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;
        String sql = null;
        String email = "email not found";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = getConnection();
            statement = connection.createStatement();
             sql = "select email from users where user_name = '"+name+"' ";// 1 c 1 r
              resultSet = statement.executeQuery(sql);
              resultSet.next();
             email = resultSet.getString("email");

        } catch (ClassNotFoundException |SQLException e) {
            System.out.println("database error"+e.getMessage());
        }finally {
            try {
                if (resultSet != null && statement != null && connection != null) {
                    resultSet.close();
                    statement.close();
                    connection.close();
//                    System.out.println("ResultSet closed");
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }


        }

        return email;
    }

    @Override
    public String getNameByEmail(String email) {

        System.out.println("DAO");

        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;

        String sql = null;
        String name = "name not found";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = getConnection();
            statement = connection.createStatement();

            sql = "select user_name from users where email = '" + email + "'";

            resultSet = statement.executeQuery(sql);

            if (resultSet.next()) {
                name = resultSet.getString("user_name");
            }

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Database error: " + e.getMessage());

        } finally {
            try {
                if (resultSet != null && statement != null && connection != null) {
                    resultSet.close();
                    statement.close();
                    connection.close();
//                    System.out.println("ResultSet closed");
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }

        }

        return name;
    }



    @Override
    public int getAgeByEmail(String email) {

        System.out.println("DAO");

        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;

        String sql = null;
        int age = -1;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = getConnection();
            statement = connection.createStatement();

            sql = "select age from users where email = '" + email + "'";

            resultSet = statement.executeQuery(sql);

            if (resultSet.next()) {
                age = resultSet.getInt("age");
            }

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Database error: " + e.getMessage());

        } finally {
            try {
                if (resultSet != null && statement != null && connection != null) {
                    resultSet.close();
                    statement.close();
                    connection.close();
//                    System.out.println("ResultSet closed");
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return age;


    }

    @Override
    public String getPasswordById(int id) {

        System.out.println("DAO");

        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;

        String sql = null;
        String password = "password not found";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = getConnection();
            statement = connection.createStatement();

            sql = "select password from users where user_id = " + id;

            resultSet = statement.executeQuery(sql);

            if (resultSet.next()) {
                password = resultSet.getString("password");
            }

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Database error: " + e.getMessage());

        } finally {
            try {
                if (resultSet != null && statement != null && connection != null) {
                    resultSet.close();
                    statement.close();
                    connection.close();
//                    System.out.println("ResultSet closed");
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return password;
    }

    @Override
    public String getPhoneNoByEmail(String email) {

        System.out.println("DAO");

        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;

        String sql = null;
        String phoneNo = "phone number not found";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = getConnection();
            statement = connection.createStatement();

            sql = "select mobile_number from users where email = '" + email + "'";

            resultSet = statement.executeQuery(sql);

            if (resultSet.next()) {
                phoneNo = resultSet.getString("mobile_number");
            }

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Database error: " + e.getMessage());

        } finally {
            try {
                if (resultSet != null && statement != null && connection != null) {
                    resultSet.close();
                    statement.close();
                    connection.close();
//                    System.out.println("ResultSet closed");
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }


        return phoneNo;
    }

    //update operations

    @Override
    public int updateNameById(int userId, String userName) {

        Connection connection = null;
        Statement statement = null;
        int result = 0;

        System.out.println("DAO");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = getConnection();
            statement = connection.createStatement();

            String sql = "UPDATE users SET user_name = '"
                    + userName + "' WHERE user_id = " + userId;

            result = statement.executeUpdate(sql);

            System.out.println(result);
            return result;

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Database error: " + e.getMessage());

        } finally {

            try {
                if (statement != null) {
                    statement.close();
                }

                if (connection != null) {
                    connection.close();
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return result;
    }

    @Override
    public int updateEmailById(int userId, String email) {

        Connection connection = null;
        Statement statement = null;
        int result = 0;

        System.out.println("DAO");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = getConnection();
            statement = connection.createStatement();

            String sql = "UPDATE users SET email = '"
                    + email + "' WHERE user_id = " + userId;

            result = statement.executeUpdate(sql);

            System.out.println(result);
            return result;

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Database error: " + e.getMessage());

        } finally {
            try {
                if (statement != null) {
                    statement.close();
                }

                if (connection != null) {
                    connection.close();
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return result;
    }


    @Override
    public int updateAgeById(int userId, int age) {

        Connection connection = null;
        Statement statement = null;
        int result = 0;

        System.out.println("DAO");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = getConnection();
            statement = connection.createStatement();

            String sql = "UPDATE users SET age = "
                    + age + " WHERE user_id = " + userId;

            result = statement.executeUpdate(sql);

            System.out.println(result);
            return result;

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Database error: " + e.getMessage());

        } finally {
            try {
                if (statement != null) {
                    statement.close();
                }

                if (connection != null) {
                    connection.close();
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return result;
    }

    @Override
    public int updatePasswordById(int userId, String password) {

        Connection connection = null;
        Statement statement = null;
        int result = 0;

        System.out.println("DAO");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = getConnection();
            statement = connection.createStatement();

            String sql = "UPDATE users SET password = '"
                    + password + "' WHERE user_id = " + userId;

            result = statement.executeUpdate(sql);

            System.out.println(result);
            return result;

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Database error: " + e.getMessage());

        } finally {
            try {
                if (statement != null) {
                    statement.close();
                }

                if (connection != null) {
                    connection.close();
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return result;
    }


    @Override
    public int updatePhoneNoById(int userId, String phoneNo) {

        Connection connection = null;
        Statement statement = null;
        int result = 0;

        System.out.println("DAO");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = getConnection();
            statement = connection.createStatement();

            String sql = "UPDATE users SET mobile_number = '"
                    + phoneNo + "' WHERE user_id = " + userId;

            result = statement.executeUpdate(sql);

            System.out.println(result);
            return result;

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Database error: " + e.getMessage());

        } finally {
            try {
                if (statement != null) {
                    statement.close();
                }

                if (connection != null) {
                    connection.close();
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }



        return result;
    }

    @Override
    public int updateGenderById(int userId, String gender) {

        Connection connection = null;
        Statement statement = null;
        int result = 0;

        System.out.println("DAO");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = getConnection();
            statement = connection.createStatement();

            String sql = "UPDATE users SET gender = '"
                    + gender + "' WHERE user_id = " + userId;

            result = statement.executeUpdate(sql);

            System.out.println(result);
            return result;

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Database error: " + e.getMessage());

        } finally {
            try {
                if (statement != null) {
                    statement.close();
                }

                if (connection != null) {
                    connection.close();
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return result;
    }


    @Override
    public int updateCityById(int userId, String city) {

        Connection connection = null;
        Statement statement = null;
        int result = 0;

        System.out.println("DAO");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = getConnection();
            statement = connection.createStatement();

            String sql = "UPDATE users SET city = '"
                    + city + "' WHERE user_id = " + userId;

            result = statement.executeUpdate(sql);

            System.out.println(result);
            return result;

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Database error: " + e.getMessage());

        } finally {
            try {
                if (statement != null) {
                    statement.close();
                }

                if (connection != null) {
                    connection.close();
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return result;
    }

    @Override
    public String[] getNameAndEmailById(int id) {
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;
        String[] strings = new String[2];
        String sql = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection=getConnection();
            statement = connection.createStatement();
            sql = "select user_name , email from users  where user_id = "+id;

            resultSet = statement.executeQuery(sql);
            if (resultSet.next()){
                strings[0]  = resultSet.getString("user_name");
                strings[1]  = resultSet.getString("email");
            }

        } catch (ClassNotFoundException |SQLException e) {
            System.out.println("database error:"+e.getMessage());
        }
        finally {
            try {
                if (resultSet != null && statement != null && connection != null) {
                    resultSet.close();
                    statement.close();
                    connection.close();
//                    System.out.println("ResultSet closed");
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return strings;
    }

    @Override
    public Object[] getMobileNumberAndEmailById(int id) {

        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;
        Object[] objects = new Object[2];
        String sql = null;


        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection=getConnection();
            statement = connection.createStatement();
            sql  = "select mobile_number, email from users where user_id = " + id;

            resultSet = statement.executeQuery(sql);
            if (resultSet.next()){
                objects[0]  = resultSet.getLong("mobile_number");
                objects[1]  = resultSet.getString("email");
            }

        } catch (ClassNotFoundException |SQLException e) {
            System.out.println("database error:"+e.getMessage());
        }
        finally {
            try {
                if (resultSet != null && statement != null && connection != null) {
                    resultSet.close();
                    statement.close();
                    connection.close();
//                    System.out.println("ResultSet closed");
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }


        }

        return objects;
    }

    @Override
    public Object[] getAgeAndUserNameByEmail(String email) {

        Connection connection = null ;
        Statement statement = null;
        ResultSet resultSet = null;
        Object[] objects = new Object[2];
        String sql = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = getConnection();
            statement = connection.createStatement();

            sql =  "select age,user_name from users where  email= '" + email + "'";

            resultSet =statement.executeQuery(sql);

            if (resultSet.next()){
                objects[0] = resultSet.getInt("age");
                objects[1] = resultSet.getString("user_name");
            }

        } catch (ClassNotFoundException |SQLException e) {
            System.out.println("database error:"+e.getMessage());
        }finally {
            try {
                if (resultSet!=null && statement !=null &&connection !=null){
                    resultSet.close();
                    statement.close();
                    connection.close();
                }
            }catch (SQLException e){
                throw  new RuntimeException(e);

            }
        }


        return objects;
    }


    public Connection getConnection() throws SQLException {

        Connection connection =
                DriverManager.getConnection(url, userName, password);

        return connection;
    }


}

/*
//select * feom tb where emila = "vaule "

all clo

        //select email from tb where age = 24

//selct name and age     based on email --


UPDAETE MPOONDUY
//read all data selct * from tb  List<dto>
//read one row  select * from ub where email = valure  | dto
// read one clo one row  select cloanme from tb where EMAIL = VALUE   DATATYPE VALUE
READ NAME BY EMAIL
READ AGE BY EMAIL
READ PASSWORD BY ID
READ PHONEno BY EMAIL
//READ  SELECT COLNAME , COLENAME FROM TB WHERE EMAIL = VALUE*/
