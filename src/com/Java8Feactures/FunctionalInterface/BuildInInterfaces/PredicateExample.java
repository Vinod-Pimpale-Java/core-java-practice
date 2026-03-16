package com.Java8Feactures.FunctionalInterface.BuildInInterfaces;

import java.util.function.Predicate;
////Predicate<T>	Takes T, returns boolean (test(T t)), Condition / Check (returns true/false)
public class PredicateExample {
    public static void main(String[] args) {
        Predicate<Integer> p=x->x>10;
        System.out.println(p.test(15));// True
        System.out.println(p.test(2));// False
    }
}
