package com.CollectionsFrameWork.List.LinkedList;

import java.util.LinkedList;

//WAP TO ITERATE LINKEDLIST USING FOR EACH LOOP
public class LinkedListForEachMethod {

    private static Integer list;

    public static void main(String[] args) {
        LinkedList<Integer> ll = new LinkedList<Integer>();
        ll.add(10);
        ll.add(20);
        ll.add(30);
        ll.add(40);
        ll.add(50);

        System.out.println("Iterating LinkedList Using for each method");

        for (Integer list : ll) {
            System.out.println(list);

        }


    }

}
