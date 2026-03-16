package com.Multithreading.WaysToCreateThread;
// By extending the Thread Class
public class MyThread extends Thread{

    public void run(){
        System.out.println("Thread running...");
    }

    public static void main(String[] args) {
        MyThread tr = new MyThread();
        tr.start();
    }
}
