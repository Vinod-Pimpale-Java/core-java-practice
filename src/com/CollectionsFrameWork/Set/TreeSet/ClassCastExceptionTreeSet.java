package com.CollectionsFrameWork.Set.TreeSet;

import com.AccessSpecifiers.Employee;

import java.util.TreeSet;

public class ClassCastExceptionTreeSet {
    // main method
    public static void main(String[] argvs)
    {
        // creating objects of the class Employee
        com.AccessSpecifiers.Employee obj1 = new com.AccessSpecifiers.Employee();

        com.AccessSpecifiers.Employee obj2 = new com.AccessSpecifiers.Employee();

        TreeSet<com.AccessSpecifiers.Employee> ts =  new TreeSet<Employee>();

        // adding the employee objects to
        // the TreeSet class
        ts.add(obj1);
        ts.add(obj2);

        System.out.println("The program has been executed successfully.");

    }
}
