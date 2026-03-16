package com.Java8Feactures.FunctionalInterface.BuildInInterfaces.Supplier;

import java.util.Random;
import java.util.function.Supplier;

//Supplier<T>	No input, returns T (get()) ,Supply / Generate/ Provide data (produce value)
// T is return type
//get() Method that supplies the value ,No parameters It does NOT take input
//Use: Generate or supply a value
//Every run may produce a different number.
public class SupplierExample {
    public static void main(String[] args) {
        Supplier<Integer> randomNumber = ()-> new Random().nextInt(100);
        System.out.println(randomNumber.get()); //eg 57

        //Step-by-step:
        //Supplier<Integer> is created
        //Lambda defines how to generate number
        //get() method is called
        //Random number is generated
        //Value printed

        //Use Case	Example
        //Generate random numbers	Random ID
        //Create timestamps	LocalDateTime.now()
        //Lazy object creation	Create object only when needed
        //Default values	If data missing

    }
}
