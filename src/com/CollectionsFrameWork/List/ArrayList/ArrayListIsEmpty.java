package com.CollectionsFrameWork.List.ArrayList;
//isEmpty() is used to check whether a collection has elements or not.
//
//It returns:

//true → if collection size is 0

import java.util.ArrayList;

//false → if collection has at least 1 element
public class ArrayListIsEmpty {
    public static void main(String[] args) {
        ArrayList<String> al = new ArrayList<String>();
        System.out.println("Is ArrayList Empty: "+al.isEmpty());
        al.add("Ravi");
        al.add("Vijay");
        al.add("Ajay");
        System.out.println("After Insertion");
        System.out.println("Is ArrayList Empty: "+al.isEmpty());
    }
    }

