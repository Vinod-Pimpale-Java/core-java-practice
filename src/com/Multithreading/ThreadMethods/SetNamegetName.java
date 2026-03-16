package com.Multithreading.ThreadMethods;

import java.util.Set;

//he getName() method of thread class is used to return the name of thread.
//The setName() method of thread class is used to change the name of the thread.
public class SetNamegetName extends  Thread {

    public void run(){
             System.out.println("The thread name>>>"+Thread.currentThread().getName());

    }

    public static void main(String[] args) {
        //Creating thread
        SetNamegetName thread = new SetNamegetName();
        System.out.println("The default thread name>>>"+thread.getName());
        thread.getPriority();
        thread.setName("Vinod Pimpale");
        thread.start();
        System.out.println("New thread name is>>>"+Thread.currentThread().getName());

    }
}
