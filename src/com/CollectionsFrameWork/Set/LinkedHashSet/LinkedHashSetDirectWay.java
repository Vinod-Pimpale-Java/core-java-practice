package com.CollectionsFrameWork.Set.LinkedHashSet;

import java.util.LinkedHashSet;

public class LinkedHashSetDirectWay {
    public static void main(String[] args) {
        LinkedHashSet hs = new LinkedHashSet();
        hs.add("Vinod");
        hs.add("Gayatri");
        hs.add("Piyush");
        hs.add("Manoj");
        hs.add("Shraddha");
        hs.add("Manoj");// duplicats are ignored
        hs.add("Yogita");
        System.out.println(hs);

    }
}
