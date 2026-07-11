package com.sidram.ems;

public class Employee {
    private int empId;
    private String empName;
    private double salary;

    public Employee(int empId, String empName , double salary){
        this.empId = empId;
        this.empName = empName;
        this.salary = salary;
    }

    //getters
    public int getEmpId(){
        return empId;
    }
    public String getEmpName(){
        return empName;
    }
    public double getSalary(){
        return salary;
    }

    //setters
    public void setEmpId(int empId){
        this.empId = empId;
    }
    public void setEmpName(String empName){
        this.empName = empName;
    }
    public void setSalary(double salary){
        this.salary = salary;
    }

}
