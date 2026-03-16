package com.CollectionsFrameWork.List.LinkedList;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class ArrayToList {
    public static void main(String[] args) {
        String str[] = { "Vinod", "Pravin", "Ashwini", "Swati" };
        System.out.println("Printing array>>>" + Arrays.toString(str));
        List<String> ll = new LinkedList<String>();
        //Converting Array to List
        for(String string:str){ // passing string object here
            ll.add(string);

        }
    }
}
