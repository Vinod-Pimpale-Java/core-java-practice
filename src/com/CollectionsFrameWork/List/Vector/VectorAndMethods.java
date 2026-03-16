package com.CollectionsFrameWork.List.Vector;
//Vector is exactly like ArrayList BUT it is synchronised, so it is slower
//It is a legacy class (introduced in Java 1.0)
import java.util.Vector;

public class VectorAndMethods {
    public static void main(String[] args) {

        Vector<String> v = new Vector<String>();

        v.add("Vinod");
        v.add("Gayatri");
        v.add("Priyanka");

        System.out.println("Vector: " + v);
        System.out.println("Remove element at index 2");
        v.remove(2); // Remove element at index 2

        System.out.println(v);
    }
}

