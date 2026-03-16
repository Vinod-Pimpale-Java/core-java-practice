package com.Array;
//It happens when you try to access an index that does not exist in the array.
// it Throws ArrayIndexOutOfBoundsException
public class ArrayOutOfIndex {
    public static void main(String[] args) {
        int[] arr= {10,20,30,40,50,60};
        for(int i=0;i<=arr.length;i++){
            System.out.println(arr[i]);

        }
    }


}
