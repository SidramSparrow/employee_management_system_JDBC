package com.sidram.ems;
import java.sql.*;

//Connection
//PreparedStatement
//executeUpdate()
//Getters from the Employee object
//try-catch
//Close PreparedStatement and Connection

public class EmployeeDAO {
    public void addEmployee(Employee emp){
        try{
            Connection con = DBConnection.getConnection();
            String sql = "insert into employees(emp_id, emp_name , salary) values(?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, emp.getEmpId());
            ps.setString(2,emp.getEmpName());
            ps.setDouble(3, emp.getSalary());

            int rows = ps.executeUpdate(); // executes the number of rows affected
            System.out.println(rows + " row inserted successfully");

            ps.close();
            con.close();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
    public void viewEmployees(){
        try{
            Connection con = DBConnection.getConnection();
            String sql = "select * from employees";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println("ID : "+rs.getInt("emp_id"));
                System.out.println("Name : "+rs.getString("emp_name"));
                System.out.println("Salary : "+rs.getDouble("salary"));

                System.out.println("==================================================");
            }
            rs.close();
            ps.close();
            con.close();
        }catch (SQLException e){
            e.printStackTrace();
        }

    }
    public void searchEmployee(int empId){
        try{
            Connection con = DBConnection.getConnection();
            String sql = "select * from employees where emp_id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1 , empId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()){
                System.out.println("Id : "+rs.getInt("emp_id"));
                System.out.println("Name : "+rs.getString("emp_name"));
                System.out.println("salary : "+ rs.getDouble("salary"));

                System.out.println("=============================================");
            }else{
                System.out.println("Employee not found");
            }
            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e){
            e.printStackTrace();
        }
    }
    public void updateEmployee(Employee emp){
        try{
            Connection con = DBConnection.getConnection();
            String sql = "update employees set emp_name = ? , salary = ? where emp_id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, emp.getEmpName());
            ps.setDouble(2, emp.getSalary());
            ps.setInt(3,emp.getEmpId());

            int rows = ps.executeUpdate();
            if (rows > 0){
                System.out.println(" Employee updated successfully");
            }else{
                System.out.println("Employee Not Found");
            }
            ps.close();
            con.close();

        } catch (SQLException e){
            e.printStackTrace();
        }
    }
    public void deleteEmployee(int empId) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "delete from employees where emp_id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, empId);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Employee deleted successfully");
            } else {
                System.out.println("employee not found");
            }
            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
