package com.CollectionsFrameWork.Set.TreeSet;

import java.util.Iterator;
import java.util.TreeSet;

public class TreeSetAdd {
    public static void main(String[] args) {
        //Creating and adding elements
        TreeSet<String> al=new TreeSet<String>();
        al.add("Ravi");
        al.add("Vijay");
        al.add("Ravi");// Duplicates Not Allowed
        al.add("Ajay");
        //Traversing elements
        Iterator<String> itr=al.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
    }
}
