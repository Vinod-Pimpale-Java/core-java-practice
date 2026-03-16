package com.CollectionsFrameWork.Set.LinkedHashSet;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class LinkedHashSetIteratorWay {
    public static void main(String[] args) {
        LinkedHashSet<String> hs = new LinkedHashSet<>();
        hs.add("Raj");
        hs.add("Piyush");
        hs.add("Shraddha");
        hs.add("Manoj");
        hs.add("Shanti");
        hs.add("Shanti");// Duplicated removed
        System.out.println(hs);
        // using Iterator way
        System.out.println("LinkedHashSet Iterator Way");
       Iterator<String> set = hs.iterator();
       while(set.hasNext()){
           System.out.println(set.next());
       }

    }
}
