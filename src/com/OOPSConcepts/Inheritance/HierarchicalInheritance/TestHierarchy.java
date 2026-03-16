package com.OOPSConcepts.Inheritance.HierarchicalInheritance;

import java.util.Scanner;

public class TestHierarchy {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //Developer

        Developer dev = new Developer();
        System.out.println("Enter Developer's Salary");
        dev.Salary=sc.nextInt();

        //Tester
        Tester test = new Tester();
        System.out.println("Enter Tester's Salary");
        test.Salary=sc.nextInt();

        //Bonus Check

        System.out.println("Developer is eligible for bonus>>>"+dev.isEligibleForBonus());
        System.out.println("Tester is eligible for bonus>>>"+test.isEligibleForBonus());
    }
}
