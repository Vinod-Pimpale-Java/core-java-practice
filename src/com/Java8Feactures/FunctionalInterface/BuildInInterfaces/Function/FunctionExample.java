package com.Java8Feactures.FunctionalInterface.BuildInInterfaces.Function;

import java.util.function.Function;
//Function<T,R>	Takes T, returns R (apply(T t)) , Transform data / Map (convert T → R)
//Here T is input Value ex.String Vinod in below example and R is return type gives integer 5 as length of string
//Used to It is a Functional Interface used for transforming one value into another value.
//Function takes String → returns Integer
public class FunctionExample {
    public static void main(String[] args) {
        Function<String,Integer> fun = s->s.length();//s is input string
        System.out.println(fun.apply("Vinod"));//5
        //Step-by-step:
        //Function<String,Integer> is created
        //Lambda defines implementation
        //"Java" is passed to apply()
        //Lambda executes length()
        //Result 5 is returned
        //Printed on console
    }
}
