package com.CollectionsFrameWork.Set.TreeSet;

import java.util.Iterator;
import java.util.TreeMap;
import java.util.TreeSet;

public class TreeSetDeccending {
    public static void main(String args[]) {
        TreeSet<String> set = new TreeSet<String>();
        set.add("Ravi");
        set.add("Vijay");
        set.add("Ajay");
        System.out.println("Traversing element through Iterator in descending order");
        Iterator<String> itr=set.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
    }

    }
