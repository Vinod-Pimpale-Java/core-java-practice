package com.Multithreading.ThreadMethods;

import javax.imageio.stream.ImageInputStream;

//Interrupts sleeping/waiting thread.
public class InterruptMethod implements  Runnable{
    @Override
    public void run() {
        try{  // Here sleep method is used which throws an unchecked exception so used try and catch block
           Thread.sleep(3000);
        }catch (InterruptedException e){
            System.out.println("Thread Interrupted!");

        }

    }

    public static void main(String[] args) {
        InterruptMethod im = new InterruptMethod();
        Thread t1 = new Thread(im);
        t1.start();
        t1.interrupt();
    }
}
