package com.CollectionsFrameWork.Map;

import java.util.HashMap;
import java.util.Map;

public class MapGenericWay {
    public static void main(String[] args) {
        Map<Integer, String> map = new HashMap<Integer, String>();
        map.put(100, "Vinod");
        map.put(101, "Gayatri");
        map.put(102, "Piyush");
        // Elements can traverse in any order
  for(Map.Entry m: map.entrySet()){
      System.out.println(m.getKey() + " " + m.getValue());

  }
    }

}

