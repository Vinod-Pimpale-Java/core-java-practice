package com.Multithreading.ThreadMethods;
//Wakes up one waiting thread. Must be inside synchronized.
public class NotifyMethod {
    public static void main(String[] args) {
        Object lock = new Object();
        Thread t1 = new Thread(new Runnable() {
            public void run() {
                synchronized (lock) {
                    try {
                        System.out.println("Thread waiting...");
                        lock.wait();
                        System.out.println("Thread resumed");
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        });

        Thread t2 = new Thread(new Runnable() {
            public void run() {
                synchronized (lock) {
                    System.out.println("Notifying thread...");
                    lock.notify();
                }
            }
        });

        t1.start();
        t2.start();
    }
    }



