package com.Java8Feactures.FunctionalInterface.BuildInInterfaces.Predicate;

import com.sun.tools.javac.Main;

import java.util.function.Predicate;
//Predicate<T>	Takes T, returns boolean (test(T t)), Condition / Check (returns true/false)
//Takes one input Returns boolean
//Used for conditions / checks
public class PredicateExample {
    public static void main(String[] args) {
        Predicate<Integer> isEven = x -> x % 2==0;
        System.out.println(isEven.test(10));// True
        System.out.println(isEven.test(7));// False


        //Step By Step:
        //Predicate<Integer> is created
        //Lambda defines the condition (check if number is even)
        //test() method is called
        //Value 10 is passed to lambda
        //Lambda calculates 10 % 2 == 0
        //Result true is returned
        //Value is printed
    }
}
