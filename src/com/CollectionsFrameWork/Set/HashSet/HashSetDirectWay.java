package com.CollectionsFrameWork.Set.HashSet;

import java.util.HashSet;

public class HashSetDirectWay {
    public static void main(String[] args) {
        HashSet<String> hs = new HashSet<String>();
        hs.add("One");
        hs.add("Two");
        hs.add("Three");
        hs.add("Four");
        hs.add("Five");
        hs.add("One");// Duplicate not Inserted
        System.out.println(hs);
    }

}
