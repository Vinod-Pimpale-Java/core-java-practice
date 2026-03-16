package com.Java8Feactures.MethodRefrence.TypesOfMethodRefrence;

import java.util.function.Function;

//Reference a method of any object of a particular class.
public class InstanceMethodOfArbitraryObject {
    public static void main(String[] args) {
        Function<String,Integer> length =String::length;
        System.out.println(length.apply("Vinod"));
    }
    //length points to String::length
    //length.apply("Vinod") → internally calls "Java".length()
    //Result → 5
    //Printed on console:
}
