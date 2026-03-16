package com.CollectionsFrameWork.List.LinkedList;

import java.util.Iterator;
import java.util.LinkedList;

public class LinkedListReverse {
    public static void main(String[] args) {
        LinkedList<String> ll = new LinkedList<String>();
        ll.add("OmSai");
        ll.add("Prvain");
        ll.add("Swati");
        ll.add("Ashwini");
        ll.add("Piyush");
        ll.add("Anuj");
        ll.add("Gaurav");
       Iterator<String> list= ll.descendingIterator();
       while(list.hasNext()){
       String str=    list.next();
       System.out.println(str);
       }
    }
}
