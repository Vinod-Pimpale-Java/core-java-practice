package com.Array;
////JaggedArray means multidimentational arrays with different numbers
// of row and columns into it 2*3,2*4,3*2 likewise.
//It is also called Ragged Array.
public class JaggedArray {
    public static void main(String[] args) {
        int[][] arr = new int[3][];
        arr[0] = new int[]{1, 2};
        arr[1] = new int[]{3, 4, 5, 6};
        arr[2] = new int[]{7};


        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

    }
}
