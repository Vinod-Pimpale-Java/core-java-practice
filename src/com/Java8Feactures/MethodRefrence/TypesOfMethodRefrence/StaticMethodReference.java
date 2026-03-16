package com.Java8Feactures.MethodRefrence.TypesOfMethodRefrence;

import java.util.function.Function;

//Reference a static method of a class.
//ClassName::staticMethod
//Example: Integer::parseInt
public class StaticMethodReference {
    public static void main(String[] args) {
        Function<String,Integer> convert = Integer::parseInt;
        System.out.println(convert.apply("100"));
    }
    //Explanation:
    //Function is a Functional Interface from java.util.function.
    //It represents a function that:
    //takes one input
    //returns one output
    //Integer::parseInt
    //apply() is the abstract method of the Function interface.
    //This is a Static Method Reference.
    //parseInt() is a static method inside the Integer class.
    //It converts a String into an Integer.
    //It is same as lambda, s -> Integer.parseInt(s) this is shortened using method reference Integer::parseInt
}
