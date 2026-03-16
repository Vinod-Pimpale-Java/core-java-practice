package com.CollectionsFrameWork.List.ArrayList;

import java.util.ArrayList;

//WAP to demonstrate all methods in arraylist
public class ArrayListMethods {
    public static void main(String[] args) {
        ArrayList<String> al= new ArrayList<String>();
        al.add("Pune");
        al.add("Mumbai");
        al.add("Benglore");
        al.add("Nashik");
        al.add("Delhi");
        //to print element at index 1
        System.out.println("Element at index 1 is");
        System.out.println(al.get(1));
        //to print all elements
        System.out.println("All elements of ArrayList Are");
        System.out.println(al);
        //To check where element preset in ArrayList or Not
        System.out.println("Element with Value Delhi is present in ArrayList");
        System.out.println(al.contains("Delhi"));
        //To find index of particular element in ArrayList
        System.out.println("Index of Element Nashik is");
        System.out.println(al.indexOf("Nashik"));
        //to check is array empty or not T or F
        System.out.println("Array is Empty");
        System.out.println(al.isEmpty());
        //To print last index element of ArrayList
        System.out.println("Last Index element is");
        System.out.println(al.lastIndexOf("Pune"));
        //To remove index of particular index
        System.out.println("ArrayList after remove of index 2 element");
        System.out.println(al.remove(2));
        System.out.println(al);
        //To convert ArrayList into String
        System.out.println("String format of ArrayList is");
        System.out.println(al.toString());
        //To Know the size of Array
        System.out.println("THe Size of ArrayList is");
        System.out.println(al.size());
    }
}
