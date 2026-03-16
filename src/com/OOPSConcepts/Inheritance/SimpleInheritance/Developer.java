package com.OOPSConcepts.Inheritance.SimpleInheritance;

import java.util.Scanner;

public class Developer extends Empolyee {
   boolean inEligibleForBonus() {

        return Salary>=15000;
    }

        public static void main(String[]args){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter employee's salary");
            int inputSalary = sc.nextInt();
            Developer developer = new Developer();
          int DeveloperSalary=  developer.Salary=inputSalary;
            if (developer.inEligibleForBonus()) {
                System.out.println("Employee is eligible for bonus");
            } else {
                System.err.println("Employee is not eligible for Bonus");
            }
            System.out.println("As employee Salary is>>>"+DeveloperSalary);
        }
    }

