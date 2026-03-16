package com.Array;
//Since array is an object, we can return it from a method.
public class ReturingArrayFromMethod {
    public int[] getArray(){
        return new int[] {10,20,30,40,50};

    }

    public static void main(String[] args) {
  // Non-Static method so calling by creating an object of class
        ReturingArrayFromMethod rmt = new ReturingArrayFromMethod();
            int[] arr = rmt.getArray();
            for(int i=0; i<arr.length;i++){
                System.out.print(" "+arr[i]+ " ");
            }

    }
}
