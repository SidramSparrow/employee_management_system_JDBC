package com.sidram.ems;
import java.sql.*;

public class DBConnection {
   public static Connection getConnection(){
       try{
           Connection con = DriverManager.getConnection(
                   "jdbc:mysql://localhost:3306/employee_managment",
                   "root",
                   "your_password"
           );
           return con;
       }catch (SQLException e){
           e.printStackTrace();
           return null;
       }
   }
}
