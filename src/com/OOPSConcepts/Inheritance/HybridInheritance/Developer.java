package com.OOPSConcepts.Inheritance.HybridInheritance;

public class Developer extends Employee {

    boolean isEligibleForBonus() {
        return Salary >= 15000;
    }
}
