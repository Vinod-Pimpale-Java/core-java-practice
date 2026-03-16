package com.Java8Feactures.LambdaExpression.LambdaWithThread;

import javax.swing.plaf.synth.SynthOptionPaneUI;

public class MyThread {
    public static void main(String[] args)  {
        //Old Way
        Thread t1 = new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("Thread is running");

            }



        });
        //Using Lambda
        //here given the implementation of functional interface Runnable using lambda
        //Run method don't have any argument so no parameter is taken in lambada
        //Internally it calls Runnable r = () -> System.out.println("Thread running");
        Thread t2 = new Thread(()->System.out.println("Thread is running"));
        t1.start();
        t2.start();

    }
}
