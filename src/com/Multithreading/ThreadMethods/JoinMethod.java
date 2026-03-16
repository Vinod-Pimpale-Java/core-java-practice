package com.Multithreading.ThreadMethods;

public class JoinMethod implements Runnable{
    @Override
    public void run() {
     System.out.println("Child thread Done");
    }

    public static void main(String[] args) throws InterruptedException{
        JoinMethod jd = new JoinMethod();
        Thread td = new Thread();

        td.start();
        try{   // join() Makes one thread wait for another to finish.
              // throws a checked exception so we must use excepeption handling concept here
            td.join(2000);
        }catch(InterruptedException e){
            System.err.println(e.getMessage());

        }


        System.out.println("Main thread ends");


    }
}
