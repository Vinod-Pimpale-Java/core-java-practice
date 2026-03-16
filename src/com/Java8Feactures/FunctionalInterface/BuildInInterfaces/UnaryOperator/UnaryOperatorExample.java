package com.Java8Feactures.FunctionalInterface.BuildInInterfaces.UnaryOperator;

import java.util.function.UnaryOperator;

//UnaryOperator<T>	Takes T, returns T (apply(T t)) ,Modify Single Value (T → T)
//Use: Operate on a single value and return same type
//Takes one input and Returns same type output
//Method used is T apply(T t);
//Usecase: square number , increase value , modify string , update object
public class UnaryOperatorExample {
    public static void main(String[] args) {
        UnaryOperator<Integer> square = x->x*x;
        System.out.println(square.apply(6));
   //Step By Step:
        //UnaryOperator<Integer> is created
        //Lambda defines the operation to perform (square of number)
        //apply() method is called
        //Value 6 is passed to lambda
        //Lambda calculates 6 * 6
        //Result 36 is returned
        //Value is printed
        //Usecase: square number , increase value , modify string , update object
    }

}
