package com.Array;
//In Java, array is an object.
//The class name of an array is generated internally by the JVM in a special format.
//For example, int[] has class name [I, and String[] has class name [Ljava.lang.String;.
// To find the class name of the array us the method as getClass().getName() method.
public class ClassNameOfArray {
    public static void main(String[] args) {
   int[] arr ={10,20,30,40,50,60};
     Class c=arr.getClass();

     String className=  c.getName();
        System.out.println("Class name is >>>" + className);
    }
}
