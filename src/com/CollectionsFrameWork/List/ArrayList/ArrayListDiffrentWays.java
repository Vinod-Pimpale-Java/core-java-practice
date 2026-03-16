package com.CollectionsFrameWork.List.ArrayList;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.function.Consumer;

//Iterating ArrayList through four remaining ways
//Let's see an example to traverse the ArrayList elements through other four  ways
//1.Using List Iterator
//2.Using  for loop
//3.Using forEach() method
//4.Using  forEachRemaining() method
public class ArrayListDiffrentWays {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("Vinod");
        list.add("Gayatri");
        list.add("Vishal");
        list.add("Tanavi");
        list.add("Snehal");
        list.add("Piyush");
        System.out.println("Traversing list through List Iterator:");
        // Here, element iterates in forward order
        System.out.println("Traversing list forward through ListIterator method:");
        Iterator<String> itr = list.iterator();
        while (itr.hasNext()) {
            String str = itr.next(); //it gives next element in listIterator is has previous method
            System.out.println(str);
        }
        // Here, element iterates in backward/reverse order
        System.out.println("Traversing list backward through ListIterator method:");
        ListIterator<String> itr2 = list.listIterator(list.size());
        while (itr2.hasPrevious()) { // listIterator is has hasPrevious and previous method
            String str2 = itr2.previous();// hasPrevious check element present into listIterator or not
            // previous method moves to previous element
            System.out.println(str2);
        }
        // Here, element iterates forward by Iterator
        System.out.println("Traversing list forward through Iterator method:");
        // next() Move to next element
        for (String str3 : list) { // Iterator has only one hasNext Method
            System.out.println( str3);

        }
        System.out.println("Traversing list through for loop:");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
        System.out.println("Traversing list through forEach() method:");

        for (String str4 : list) {
            System.out.println(str4);
        }
        System.out.println("Traversing list through forEachRemaining() method:");
        Iterator<String> itr5 = list.iterator();//forEachRemaining() is just a shortcut method of Iterator.
        itr.forEachRemaining(new java.util.function.Consumer<String>() {
            @Override
            public void accept(String str5) {  //accept() is called for each element in the list.

                //So internally Java calls he Iterator logic of while loop
                // while(hasNext()) {
                //    action.accept(next());
                //}
                System.out.println(str5);
            }
        });

    }
}
