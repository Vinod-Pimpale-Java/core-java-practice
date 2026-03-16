package com.Multithreading.WaysToCreateThread;
//Deadlock occurs when two threads wait for each other’s locks forever.
public class DeadLock {
    static  final Object  lock1 = new Object();
    static  final Object lock2 = new Object();

    public static void main(String[] args){
        Thread t1 = new Thread(new Runnable() {
            @Override
            public void run() {
                synchronized (lock1){
                    System.out.println("Thread 1: Locked lock1");
                    try{
                        Thread.sleep(1000);
                    }catch(InterruptedException e){
                      System.out.println(e.getMessage());
                    }
                    synchronized (lock2){
                        System.out.println("Thread 1 : Locked lock2");
                    }

                }

            }
        });

        Thread t2 = new Thread(new Runnable() {
            @Override
            public void run() {
                synchronized (lock1) {
                    System.out.println("Thread 2 : Locked lock2");
                    try {
                        Thread.sleep(1000);

                    } catch (InterruptedException e) {
                        System.out.println(e.getMessage());

                    }
                }
                synchronized (lock2){
                    System.out.println("Thread 2: Locked lock 1");
                }

            }
        });
        t1.start();
        t2.start();

    }
}
