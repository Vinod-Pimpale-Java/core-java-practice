package com.OOPSConcepts.Agreegation;

import java.util.Scanner;

public class TestMain {

public void getUserDetails(){
    Scanner scanner = new Scanner(System.in);
    System.out.println("Enter employeee Id>>>");
    int id = scanner.nextInt();
    System.out.println("Enter employee first name>>>");
    String FirstName = scanner.next();
    System.out.println("Enter employee last name>>>");
    String LastName = scanner.next();
    System.out.println("Enter Employee mobile number>>>");
    String MobileNumber = scanner.next();

    System.out.println("Enter street no>>>");
    String StreetNo = scanner.next();
    System.out.println("Enter city>>>");
    String City = scanner.next();
    System.out.println("Enter state>>>");
    String State = scanner.next();
    System.out.println("Enter country>>>");
    String Country = scanner.next();

    // setting values into employee object
    Employee employee = new Employee();
    employee.setId(id);
    employee.setFirstName(FirstName);
    employee.setLastName(LastName);
    employee.setMobileNumber(MobileNumber);

    // setting values into address object
    Address address = new Address();
    address.setStreetNo(StreetNo);
    address.setCity(City);
    address.setState(State);
    address.setCountry(Country);

    // setting address into employee object

    employee.setAddress(address);

    // getting the value from employee object here
    System.out.println("Employee Id is>>>" + employee.getId());
    System.out.println("Employee firstName is>>>" + employee.getFirstName());
    System.out.println("Employee lastName is>>>" + employee.getLastName());
    System.out.println("Employee mobileNumber is>>>" + employee.getMobileNumber());

    // getting the values from address object here
    System.out.println("Employee streetNo is>>>" + address.getStreetNo());
    System.out.println("Employee city is>>>" + address.getCity());
    System.out.println("Employee State is>>>" + address.getState());
    System.out.println("Employee country is>>>" + address.getCountry());

}
    public static void main(String[] args) {
        TestMain testMain = new TestMain();
        testMain.getUserDetails();
    }
}
