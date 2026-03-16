package com.CollectionsFrameWork.List.ArrayList;

import java.util.ArrayList;

//WAP TO Get and Set elements ArrayList
public class GetAndSetElementsInArrayList {
    public static void main(String[] args) {
        ArrayList<String> al = new ArrayList<String>();
        al.add("Mango");// Adding elements into Arraylist
        al.add("Apple");
        al.add("Banana");
        al.add("Grapes");
        // accessing the element it will return the 2nd number element, because index starts
        // from 0
        System.out.println(al);
        System.out.println("Returning/Getting element at particular index"+" " +al.get(1));
        // changing/ setting the element at particular index
        System.out.println("setting element at particular index"+ " " +al.set(3,"Tomato"));
         for(String fruits:al){
          System.out.println("After setting new element at particular index "+fruits);
         }
    }
}
