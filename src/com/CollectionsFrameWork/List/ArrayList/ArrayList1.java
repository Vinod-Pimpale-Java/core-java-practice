package com.CollectionsFrameWork.List.ArrayList;

import java.util.ArrayList;

//WAP FOR Iterating  SIMPLE ARRAYLIST USING SOP
public class ArrayList1 {
    public static void main(String[]args){
        ArrayList al = new ArrayList();
          al.add("Mango");
          al.add("Banana");
          al.add(5);// Can add Heterogeneous elements
          al.add("Orange");
          al.add("Orange");// Can Add duplicates
          al.add(null);// Can Add null
          System.out.println("The ArrayList is>>>"+al);
    }
}
