package com.Java8Feactures.FunctionalInterface.BuildInInterfaces.Consumer;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
////Consumer<T>	Takes T, returns void (accept(T t)) ,Consume data / Action (use T, return nothing)
//In short it Consume the data
//T	Input type , accept() Method that consumes input, void No return value
//You want to take input, perform an action, but NOT return any result.
public class ConsumerExample {
    public static void main(String[] args) {
        Consumer<String> cum = s->System.out.println("Hello"+s);
         cum.accept("Vinod");// Hello Vinod

        //Step-by-step:
        //Consumer<String> object is created
        //Lambda defines the behavior
        //"Java" is passed to accept() method
        //Lambda prints "Hello Java"
        //Take a String → print "Hello + String"

    }
}
