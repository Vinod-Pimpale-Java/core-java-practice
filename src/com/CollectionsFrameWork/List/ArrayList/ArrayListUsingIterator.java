package com.CollectionsFrameWork.List.ArrayList;

import java.util.ArrayList;
import java.util.Iterator;

//WAP TO Iterating ArrayList using Iterator using generics
public class ArrayListUsingIterator {
    public static void main(String[] args) {
        ArrayList< String> al = new ArrayList<String>();
        al.add("Mango");// Adding elements into Arraylist
        al.add("Apple");
        al.add("Banana");
        al.add("Grapes");
        al.add("Grapes");
        // Traversing list through Iterator
        Iterator<String> itr = al.iterator(); // Getting iterator
        while (itr.hasNext()){// Checking does iterator has element present
            System.out.println(itr.next());// Printing the element and mov to next element
        }

    }
}
