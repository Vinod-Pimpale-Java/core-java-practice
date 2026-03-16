package com.Multithreading.ThreadMethods;
//Gives hint to scheduler to pause current thread.
public class YieldMethod extends  Thread{
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("in control>>>" + Thread.currentThread().getName());

        }

    }

    public static void main(String[] args) {

        //Creating two threads
        YieldMethod t1 = new YieldMethod();
        YieldMethod t2 = new YieldMethod();
        t1.start();
        t2.start();

        for(int i=0;i<10;i++){
            t1.yield();// main thread paused Control is given to child thread

            System.out.println("in control>>>"+Thread.currentThread().getName());

        }

    }
}
