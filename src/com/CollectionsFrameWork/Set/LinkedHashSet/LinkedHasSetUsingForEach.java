package com.CollectionsFrameWork.Set.LinkedHashSet;

import java.util.LinkedHashSet;

public class LinkedHasSetUsingForEach {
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
        System.out.println("LinkedHashSet For each Way");
         for(String str :hs){
             System.out.println(str);
         }
    }
}
