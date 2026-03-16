package com.OOPSConcepts.Inheritance.MultiLevelInheritance;

import java.util.Scanner;

public class SeniorDeveloper extends Developer {

    void displayBonusStatus() {
        if (isEligibleForBonus()) {

            System.out.println("Employee is eligible for bonus");
        } else {
            System.err.println("Employee is not eligible for bonus");
        }
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter employee Salary");
        int inputSalary = sc.nextInt();

        SeniorDeveloper sd = new SeniorDeveloper();

        sd.Salary = inputSalary;  // inherited from Employee
        sd.displayBonusStatus(); // here use developer logic

        System.out.println("As Employee Salary is>>>>" + sd.Salary);
    }
}
