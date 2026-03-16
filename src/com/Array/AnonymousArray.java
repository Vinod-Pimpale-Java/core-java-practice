package com.Array;
//An Anonymous Array is an array without a reference variable.
//That means: You create it
        //You use it immediately
        //You don’t store it in a variable

import javax.imageio.stream.ImageInputStream;

// for the create an method with array as parameter
//An Anonymous Array is an array that is created without giving it a reference variable name.
//
//It is used only once, usually when passing an array directly to a method.
public class AnonymousArray {

    public static void  anonymousArray(String[] Str){
   for(int i=0;i<Str.length;i++){
       System.out.println(""+Str[i]+"");

   }
    }

    public static void main(String[] args) {
        anonymousArray (new String[]{"Mumbai","Pune","Delhi","Kolkata"});

    }
}
