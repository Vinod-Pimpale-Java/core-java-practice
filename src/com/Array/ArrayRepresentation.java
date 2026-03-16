package com.Array;

public class ArrayRepresentation {
    public static void main(String[] args) {
        int[] arr ={10,20,30,40,50};

      System.out.println("Print array using normal way");
      for(int i=0; i<arr.length;i++){
      System.out.println(" "+arr[i]+" ");
      }

      System.out.println("Using for each look or Enhanced for loop");
      //For-each loop is used for simplified traversal of arrays when index is not required.
        // It improves readability and reduces chances of index-related errors.
      for(int Value:arr){
          System.out.println(" "+Value+" ");
      }
      String[] str ={"Vinod", "Gayatri", "Piyush","Tanavi"};
        System.out.println("Print array using normal way");
        for(int i=0;i<str.length;i++){
            System.out.println(" "+str[i]+" ");
        }
        System.out.println("Using for each loop or Enhanced for loop");
        for(String s:str){
            System.out.println(" "+s+" ");
        }
    }
}
