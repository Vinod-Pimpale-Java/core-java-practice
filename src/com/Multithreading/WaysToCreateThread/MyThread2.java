package com.Multithreading.WaysToCreateThread;
//Creating thread using Interface implements class by Runnable Interface
//If our class is already extending another class don't use extend keyword
// it will avoid multiple interface
//Here in interface method we have create object of theread expicitely we don't use class object
// here we pass object of class into thread object.
public class MyThread2 implements Runnable{
    @Override
    public void run() {
        for(int i=0;i<=10;i++)
     System.out.println(i);

        System.out.println("Runnable running");

    }

    public static void main(String[] args) {
        MyThread2 t2 = new MyThread2();
        Thread t = new Thread();
        t.start();

    }
}
