package com.Java8Feactures.MethodRefrence.TypesOfMethodRefrence;

import java.util.ArrayList;
import java.util.function.Supplier;

//Reference a constructor using new keyword.
public class ConstructorReference {
    public static void main(String[] args) {
        Supplier<ArrayList<String>> listSupplier = ArrayList::new;
        ArrayList<String> list = listSupplier.get();
        list.add("Vinod");
        list.add("Pimpale");
        System.out.println(list);
    }
    //Explanation:
    //It first imports ArrayList and Supplier from the java.util package.
    // Inside the main method, a Supplier<ArrayList<String>> named listSupplier
    // is defined using the constructor reference ArrayList::new,
    // which points to the no-argument constructor of the ArrayList class.
    // The get() method of the Supplier interface is then called to
    // create a new ArrayList<String> object,
    // which is assigned to the variable list. Two elements, "Java" and "Stream",
    // are added to this list using the add() method. Finally,
    // the program prints the list to the console, displaying [Java, Stream].
    // This example illustrates how constructor references provide a concise way
    // to instantiate objects using functional interfaces, avoiding explicit
    // lambda expressions like () -> new ArrayList<>().
}
