package com.ControlStatements.IfStatement;
//Note:-if else if ladder statement execute one condition from multiple statements
import java.util.Scanner;

public class IfElseIfLadder {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

         System.out.println("Enter Your Marks");

        int marks= sc.nextInt();
        if(marks<=25){
         System.err.println("You are failed");
        }

        else if (marks>=50 && marks<=65){
            System.out.println("You have third grad");


        }
        else if(marks>=65 && marks<=75){
            System.out.println("You have second grad");
        }

        else if(marks>=75 && marks<=85){
            System.out.println("You have first grade");
        }

        else if(marks<=95 && marks<=100){
            System.out.println("You have distinction");
        }
    }
}
