package com.CollectionsFrameWork.Set.HashSet;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetUsingIteratorWay {
    public static void main(String[] args) {
        HashSet<String> hs = new HashSet<String>();
        hs.add("Vinod");
        hs.add("Gayatri");
        hs.add("Sudisha");
        hs.add("Piyush");
        hs.add("Shraddha");
        hs.add("Priyanka");
        hs.add("Shraddha");// duplicates will be ignored into HashSet
       Iterator<String> set = hs.iterator();
       while(set.hasNext()){
          System.out.println(set.next());

       }
    }
}
