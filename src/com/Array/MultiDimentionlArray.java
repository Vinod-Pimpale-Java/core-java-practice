package com.Array;
//A Multidimensional Array means an array of arrays.
//It is used to store data in rows and columns (like matrix or table).
public class MultiDimentionlArray {

    public static void main(String[] args) {
        int[][] arr = {
                {1,2,3},
                {4,5,6}
        };
        for(int i = 0; i < arr.length; i++) {
            for(int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();// For new line
  }
    }
}


