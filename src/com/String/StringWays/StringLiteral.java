package com.String.StringWays;

public class StringLiteral {

   String s1 = "Java";
     String s2 = "Java";
     String s3 = new String("Java");


    public static void main(String[] args) {

        StringLiteral sr = new StringLiteral();


        System.out.println(sr.s1==sr.s2); // String already present so == just check the reference and refers to same pool object
        System.out.println(sr.s1 ==sr.s3); // False for s3 two objects will be created 1 in Heap and 1 in Loop and s3 will refer to object in Heap
        System.out.println(sr.s1.equals(sr.s3)); // True as .equals check the content of string not the object location/ reference.
    }
}
