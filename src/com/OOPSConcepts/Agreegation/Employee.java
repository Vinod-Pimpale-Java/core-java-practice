package com.OOPSConcepts.Agreegation;
//Note:- It has entity reference it is know as aggregation
public class Employee {

private int id;
private String FirstName;
private String LastName;
private String MobileNumber;
private Address address;

    public void setId(int id) {
        this.id = id;
    }

    public void setFirstName(String firstName) {
        FirstName = firstName;
    }

    public void setLastName(String lastName) {
        LastName = lastName;
    }

    public void setMobileNumber(String mobileNumber) {
        MobileNumber = mobileNumber;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public int getId() {
        return id;
    }

    public String getFirstName() {
        return FirstName;
    }

    public String getLastName() {
        return LastName;
    }

    public String getMobileNumber() {
        return MobileNumber;
    }

    public Address getAddress() {
        return address;
    }
}
