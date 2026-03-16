package com.Multithreading.ThreadMethods;


//Creates new thread
//Calls run() internally
//Runs in parallel
public class StartMethod extends  Thread {

    public static void main(String[] args) {
        Thread tr = new Thread();
        tr.start(); // JVM Internally calls run() method
    }
}
