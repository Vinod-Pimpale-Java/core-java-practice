package com.OOPSConcepts.Inheritance.HierarchicalInheritance;

public class Developer extends  Employee {

    boolean isEligibleForBonus(){

        return Salary>=1500;
    }
}
