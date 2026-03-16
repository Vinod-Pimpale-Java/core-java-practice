package com.Operators.BitwiseOperators;
//Note:- In Bitwise Operator it check both the conditions value give in T and F
public class BitwiseOperator {


    public static void main(String[] args) {
        int a = 20;
        int b = 40;
        int c = 30;
        int d = 50;
        // Bitwise And &
        System.out.println(a > b & b > d); //F && F = F
        System.out.println(b < d & a < c); // T && T = T

        // Bitwise Or|
        System.out.println(a > b | c > a); // F | T = T
        System.out.println(c < a | b < c); // F | F = F

    }

}

