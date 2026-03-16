package com.CollectionsFrameWork.List.LinkedList;


import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class LinkedListSort {
    public static void main(String args[]) {
        // Creating a list of fruits
        List<String> list1 = new LinkedList<String>();
        list1.add("Mango");
        list1.add("Apple");
        list1.add("Banana");
        list1.add("Grapes");
        // Sorting the list
        System.out.println("Sorting stringss...");
        Collections.sort(list1);// It sorts alphabetically from A->Z
        // Traversing list through the for-each loop
        for (String fruit : list1)
            System.out.println(fruit);

        System.out.println("Sorting numbers...");
        // Creating a list of numbers
        List<Integer> list2 = new LinkedList<Integer>();
        list2.add(21);
        list2.add(11);
        list2.add(51);
        list2.add(1);
        // Sorting the list
        Collections.sort(list2); // It Sorts in assessing order from 1->51
        // Traversing list through the for-each loop
        for (Integer number : list2)
            System.out.println(number);
    }

}
