package com.sidram.ems;
import java.util.*;
import java.sql.*;

public class Main {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();
        int choice = 0;
        while(true){
            System.out.println("============   MENU   ===========");
            System.out.println("1. Add Employee\n2. View Employee\n3. Search Employee\n4. Update Employee\n5. Delete Employee\n6. EXIT\n");
            System.out.print("Enter your choice : ");
            choice = scan.nextInt();
            switch (choice){
                case 1:
                    System.out.print("Enter Employee ID     : ");
                    int id = scan.nextInt();
                    System.out.print("Enter Employee Name   : ");
                    scan.nextLine();
                    String name = scan.nextLine();
                    System.out.print("Enter Employee salary : ");
                    double salary = scan.nextDouble();
                    Employee emp = new Employee(id,name,salary);
                    dao.addEmployee(emp);
                    break;

                case 2:
                    dao.viewEmployees();
                    break;
                case 3:
                    System.out.print("Enter the Employee Id to search : ");
                    id = scan.nextInt();
                    dao.searchEmployee(id);
                    break;
                case 4:
                    System.out.print("Enter Employee id to be updated : ");
                    id=scan.nextInt();
                    scan.nextLine();
                    System.out.print("Enter employee name   : ");
                    name= scan.nextLine();
                    System.out.print("Enter employee salary : ");
                    salary=scan.nextDouble();
                    emp = new Employee(id , name, salary);
                    dao.updateEmployee(emp);
                    break;
                case 5:
                    System.out.print("Enter Employee Id to be Deleted : ");
                    id= scan.nextInt();
                    dao.deleteEmployee(id);
                    break;
                case 6:
                    System.out.println("Thank You !");
                    scan.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}
