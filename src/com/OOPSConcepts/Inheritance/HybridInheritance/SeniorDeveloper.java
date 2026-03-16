package com.OOPSConcepts.Inheritance.HybridInheritance;

import java.util.Scanner;

public class SeniorDeveloper extends Developer implements WorkPolicy, SkillPolicy {

    @Override
    public void workRole() {
        System.out.println("Senior Developer designs system architecture");
    }

    @Override
    public void skillSet() {
        System.out.println("Skills: Java, Spring Boot, Microservices");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter employee salary: ");
        int inputSalary = sc.nextInt();
        SeniorDeveloper sd = new SeniorDeveloper();
        sd.Salary = inputSalary;
        sd.workRole();
        sd.skillSet();
        if (sd.isEligibleForBonus()) {
            System.out.println("Employee is eligible for bonus");
        } else {
            System.out.println("Employee is not eligible for bonus");
        }
    }
}

