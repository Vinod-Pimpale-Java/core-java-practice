package com.OOPSConcepts.Inheritance.MultipalInheritance;

import java.util.Scanner;

public class Developer implements BonusPolicy, WorkPolicy{

    @Override
    public boolean isEligibleForBonus(int Salary) {
        return Salary>=15000;
    }

    @Override
    public void workRole() {
        System.out.println("Developer writes and maintains code");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter employee salary: ");
       int Salary= sc.nextInt();

       Developer dev = new Developer();

       if(dev.isEligibleForBonus(Salary)){
           System.out.println("Employee is eligible for bonus");

       }
       else{
           System.err.println("Employee is not eligible for bonus");
       }
    }
}
