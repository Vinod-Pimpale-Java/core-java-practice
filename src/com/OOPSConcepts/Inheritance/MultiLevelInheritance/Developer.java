package com.OOPSConcepts.Inheritance.MultiLevelInheritance;

public class Developer extends Employee{

    boolean isEligibleForBonus(){

        return Salary>=15000;
    }
}
