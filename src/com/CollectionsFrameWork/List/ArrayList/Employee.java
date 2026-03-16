package com.CollectionsFrameWork.List.ArrayList;

public class Employee {
    int empid;

    public Employee(int empid, String firstName, String lastName, String city) {
        this.empid = empid;
        this.FirstName = firstName;
        this.LastName = lastName;
        this.City = city;
    }
    @Override
    public String toString() {
        return "Employee{" +
                "empid=" + empid +
                ", FirstName='" + FirstName + '\'' +
                ", LastName='" + LastName + '\'' +
                ", City='" + City + '\'' +
                '}';
    }

    public String getFirstName() {
        return FirstName;
    }

    public void setFirstName(String firstName) {
        FirstName = firstName;
    }

    String FirstName;
    String LastName;
    String City;
}
