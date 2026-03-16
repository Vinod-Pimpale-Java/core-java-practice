package com.CollectionsFrameWork.List.LinkedList;

import java.util.LinkedList;

//Java LinkedList example to remove elements
public class LinkedListRemoveMethod {
    public static void main(String[] args) {

        LinkedList<String> ll = new LinkedList<String>();
        ll.add("OmSai");
        ll.add("Prvain");
        ll.add("Swati");
        ll.add("Ashwini");
        ll.add("Piyush");
        ll.add("Anuj");
        ll.add("Gaurav");
        ll.add("Harsh");
        ll.add("Virat");
        ll.add("Gaurav");
        ll.add("Harsh");
        ll.add("Amit");
        System.out.println("Initial list of elements: " + ll);
        // Removing specific element from LinkedList
        System.out.println("Removing specific element Anuj from LinkedList");
        ll.remove("Anuj");
        System.out.println(ll);

        // Removing element on the basis of specific position
        System.out.println("Removing element on the basis of specific position from index 2");
        ll.remove(2);
        System.out.println(ll);
        LinkedList<String> ll2 = new LinkedList<String>();
        ll2.add("Ravi");
        ll2.add("Hanumat");
        // Adding new elements to LinkedList
        System.out.println("Adding new list ll2 to list ll");
        ll.addAll(ll2);
        System.out.println(ll);
        // Removing all the new elements from LinkedList
        System.out.println("Removing all the new elements from LinkedList");
        ll.removeAll(ll2);
        System.out.println(ll);
        // Removing first element from the list
        System.out.println("Removing first element from the list");
        ll.removeFirst();
        System.out.println(ll);
        // Removing Last element from the list
        System.out.println("Removing Last element from the list");
        ll.removeLast();
        System.out.println(ll);

        // Removing all the elements available in the list
        System.out.println("Removing all the elements available in the list");
        ll.clear();
        System.out.println(ll);

    }
}
