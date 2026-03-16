package com.Java8Feactures.LambdaExpression;

public class LambdaExample {
    public static void main(String[] args) {
        MathOperation add = (a,b)-> a+b;
        MathOperation multiply = (a,b)-> a*b;
        System.out.println(add.operate(5,6));
        System.out.println(multiply.operate(5,6));
    }
}
