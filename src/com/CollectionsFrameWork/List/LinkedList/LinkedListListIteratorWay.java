package com.CollectionsFrameWork.List.LinkedList;

import java.util.LinkedList;
import java.util.ListIterator;

public class LinkedListListIteratorWay {
    public static void main(String[] args) {

        LinkedList<String> ll = new LinkedList<String>();
        ll.add("Vinod");
        ll.add("Gayatri");
        ll.add("Priyanka");
        ll.add("Piyush");
        ll.add("Shravani");
        System.out.println("Printing the LinkedList");
        System.out.println(ll);
        System.out.println("LinkedList Using ListIterator way>>>");
       ListIterator<String> list = ll.listIterator(ll.size());
       while(list.hasPrevious()){
          String str = list.previous();
          System.out.println(str);
       }


    }
}
