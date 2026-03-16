package com.CollectionsFrameWork.List.LinkedList;

import java.util.LinkedList;

public class LinkedListMethods {

    public static void main(String[] args) {
        LinkedList<String> ll = new LinkedList<String>();
        System.out.println("Initial list of elements: " + ll);
        ll.add("Vinod");
        ll.add("Gayatri");
        ll.add("Piyush");
        System.out.println("After invoking add(E e) method: " + ll);

        // Adding an element at the specific position
        System.out.println("Adding element Gaurav at index 1");
        ll.add(1,"Gaurav");
        System.out.println(ll);
        LinkedList<String> ll2 = new LinkedList<String>();
        ll2.add("Sudisha");
        ll2.add("Shravani");
        // Adding second list elements to the first list
        System.out.println(" Adding second list ll2 elements to the first list ll");
        ll2.addAll(ll);
        System.out.println(ll2);
        LinkedList<String> ll3 = new LinkedList<String>();
        ll3.add("Kalpesh");
        ll3.add("Priyanka");
        // Adding Third list elements to the first list at specific position
        System.out.println("Adding third list elements to the first list at specific position at index 2");
        ll.addAll(ll3);
        System.out.println(ll);
        // Adding an element at the first position
        System.out.println("Adding an element as Lokesh at the first position");
        ll.addFirst("Lokesh");
        System.out.println(ll);
        // Adding an element at the last position
        System.out.println("Adding an element as Harsh at the last position");
        ll.addLast("Harsh");
        System.out.println(ll);
    }
}
