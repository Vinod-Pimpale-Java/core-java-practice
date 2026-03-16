package com.Array;
//Situation	Use
//Print full array at once use	Arrays.toString()
//Print element one by one use	for / for-each loop elements will print one by one below
//Need index use normal for loop
//Only traversal use for-each
import java.util.Arrays;

public class ForEachLoop {
    public static void main(String[] args) {

        int [] arr = {10,20,30,40,50};
        String [] str ={"Gayatri", "Vinod","Piyush","Tanvi"};
         for(int Value:arr){

            // System.out.println("Value of Integer array is>>>"+ Arrays.toString(arr));
             //if you take this inside for loop body the loop execute five time and five time it will print an array
         }
        System.out.println("Value of Integer array is>>>"+ Arrays.toString(arr));
         for(String Value2:str){

         }
        System.out.println("Value of String array is>>>"+Arrays.toString(str));
    }

}
