package com.Multithreading.ThreadMethods;
//Makes thread wait and releases lock. Must be inside synchronized.
//wait() method comes under and Object class not a thread class
public class WaitMethod {
    public static void main(String[] args) {
        Object lock = new Object();  // create lock object
        synchronized (lock) {
            System.out.println("Waiting...");
            try {
                lock.wait(1000);  // wait for 1 sec


                System.out.println("Resumed");
            }
            catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }

}


