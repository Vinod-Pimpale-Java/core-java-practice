package com.Array;

import java.util.Arrays;

// To copy array use System.arraycopy(copyFrom, 2, copyTo, 0, 7); this method
//You can change size while copying like int[] arr2 = Arrays.copyOf(arr1, 6)
//Extra elements become default value (0).
// Three methods Using clone() Method, Arrays.copyOf() ,System.arraycopy()
public class CopyingArray {
    public static void main(String[] args) {
        // declaring a source array
        char[] copyFrom = {'d', 'e', 'c', 'a', 'f', 'f', 'e', 'i', 'n', 'a', 't', 'e', 'd'};
        // declaring a destination array
        char[] copyTo = new char[7];
        // copying array using System.arraycopy() method
        System.arraycopy(copyFrom, 2, copyTo, 0, 7);
        // printing the destination array
        System.out.println(String.valueOf(copyTo));

        //Using Clone Method
        int[] arr1 = {1, 2, 3, 4};
        int[] arr2 = arr1.clone();//Creates new array ,Copies elements, Fast and simple Best for: Quick copy


        //Using Arrays.copyOf()
        int[] arr3 = {1, 2, 3, 4};
        int[] arr4 = Arrays.copyOf(arr1, arr1.length);
        //You can change size while copying Extra elements become default value (0).
        int[] arr5 = Arrays.copyOf(arr1, 6);

        //Using System.arraycopy()
        //Very fast
        //Native method
        //Used internally by JVM
        int[] arr6 = {1, 2, 3, 4};
        int[] arr7 = new int[arr1.length];

        System.arraycopy(arr1, 0, arr2, 0, arr1.length);

        //Using Manual Loop
        //Good for learning
        //Slower than system methods
        int[] arr8 = {1, 2, 3, 4};
        int[] arr9 = new int[arr1.length];

        for (int i = 0; i < arr8.length; i++) {
            arr8[i] = arr9[i];
        }
    }

}