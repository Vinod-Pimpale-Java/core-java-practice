package com.Multithreading.ThreadMethods;

public class SleepMethod {

    public static void main(String[] args) throws Exception {

        System.out.println("Thread Start");
        Thread.sleep(2000); //Pauses current thread for given time Does NOT release lock
        System.out.println("Thread Ends");

    }
}
