package com.Java8Feactures.FunctionalInterface.Info;
//A Functional Interface is an interface that has exactly one abstract method.
//It can have default methods or static methods, but only one abstract method is allowed.
//Functional interfaces are used with Lambda Expressions.
//Why? Because Lambda provides the implementation of that single abstract method.
//@FunctionalInterface annotation is optional but recommended.
//Built-in interfaces in java.util.function save time.below are Build-in functional Interfaces in Java
//Interface	              Description
//Predicate<T>	Takes T, returns boolean (test(T t)), Condition / Check (returns true/false)
//Function<T,R>	Takes T, returns R (apply(T t)) , Transform data / Map (convert T → R)
//Consumer<T>	Takes T, returns void (accept(T t)) ,Consume data / Action (use T, return nothing)
//Supplier<T>	No input, returns T (get()) ,Supply / Generate/ Provide data (produce value)
//UnaryOperator<T>	Takes T, returns T (apply(T t)) ,Modify Single Value (T → T)
//BinaryOperator<T>	Takes T, T, returns T (apply(T t1, T t2)) ,Combine Two Values (T,T → T)
public class Readable {
    public static void main(String[] args) {
         MyInterface my = ()->
                 System.out.println("Welcome to functional interface");
         my.display();
    }

}
