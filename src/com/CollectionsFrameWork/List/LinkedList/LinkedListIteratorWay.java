package com.CollectionsFrameWork.List.LinkedList;

import java.util.Iterator;
import java.util.LinkedList;

public class LinkedListIteratorWay {
    //WAP to Iterate the LinkedList Using Iterator Way
    public static void main(String[] args) {
        LinkedList<String> ll = new LinkedList<String>();
        ll.add("Vinod");
        ll.add("Gayatri");
        ll.add("Tanavi");
        ll.add("Priyanka");
        ll.add("Manoj");
        System.out.println("LinkedList Using Iterator way>>>");
      Iterator<String> list =ll.iterator();
      while(list.hasNext()){
       String str =    list.next();
       System.out.println(str);

      }
    }
}
