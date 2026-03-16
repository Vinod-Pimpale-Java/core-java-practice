package com.ControlStatements.IfStatement;
// Note:- used as if block inside other if block
// inner if block execute only if outer if block condition is true
public class NestedIfStatement{

    public static void main(String[] args) {
        String s= "Male";
        int a =75;
        if(s=="male"){

         if(s.equals("Male")){

          System.out.println("Only male are allowed");
         }
        }
         if(a>20){
           if(a>40){

        System.out.println("A is greater");
           }
         }

    }
}
