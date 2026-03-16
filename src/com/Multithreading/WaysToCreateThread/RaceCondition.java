package com.Multithreading.WaysToCreateThread;
//Race condition happens when multiple threads access and modify shared
// data without synchronization, leading to unpredictable results.
public class RaceCondition {
    int counter =0;

    public void increment() {
        counter++; // Not atomic
    }
    public static void main(String[] args) throws  InterruptedException {
        final RaceCondition rc = new RaceCondition();

        Thread t1 = new Thread(new Runnable() {
            public void run() {
                for (int i = 0; i < 1000; i++) {
                    rc.increment();
                }
            }


        });
        Thread t2 = new Thread(new Runnable() {
            public void run() {
                for (int i = 0; i < 1000; i++) {
                    rc.increment();
                }
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();
        System.out.println("Final counter value: " + rc.counter);
    }
}

