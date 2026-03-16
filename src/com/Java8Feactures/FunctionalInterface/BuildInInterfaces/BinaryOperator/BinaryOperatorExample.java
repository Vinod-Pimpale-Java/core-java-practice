package com.Java8Feactures.FunctionalInterface.BuildInInterfaces.BinaryOperator;

import java.util.function.BinaryOperator;

////BinaryOperator<T>	Takes T, T, returns T (apply(T t1, T t2)) ,Combine Two Values (T,T → T)
//apply() method is called
//Use: Operate on two values of same type, return same type
public class BinaryOperatorExample {
    public static void main(String[] args) {
        BinaryOperator<Integer> add = (a,b)->a+b;
        System.out.println(add.apply(10,20));
        //Step by step
        //BinaryOperator<Integer> is created
        //Lambda defines the operation to perform (addition)
        //apply() method is called
        //Values 10 and 20 are passed to lambda
        //Lambda calculates 10 + 20
        //Result 30 is returned
        //Value is printed

        //UseCase:
        //Addition → (a,b) -> a + b
        //Maximum → (a,b) -> a > b ? a : b
        //Multiplication → (a,b) -> a * b

    }
}
