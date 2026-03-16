package com.OOPSConcepts.Encapsulation;

import java.util.Scanner;

public class Employee {

    private double accountBalance = 10000;


    public double getaccountBalance() {
        return accountBalance;
    }

    public void deposit(double amount) {

        if (amount > 0) {
            accountBalance += amount;

        }


    }

    public void Withdraw(double amount) {

        if (amount > 0 && amount <= accountBalance) {
            accountBalance -= amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Insufficient  Fund");
            System.err.println("Please first check the account balance");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Employee emp = new Employee();
        System.out.println("Current Balance is>>>" + emp.getaccountBalance());

        System.out.println("Enter the withdrawal  amount");
        double amount = scanner.nextDouble();

        emp.Withdraw(amount);
        System.out.println("withdrawal  amount is>>>" + amount);

        System.out.println("Remaining  Account balance is>>>" + emp.getaccountBalance());

    }
}


