package com.Multithreading.ThreadMethods;

public class RunMethodByExtendKeyword extends Thread{

    public void run(){

        System.out.println("Thread is running");
    }

    public static void main(String[] args) {
        RunMethodByExtendKeyword runbyextend = new RunMethodByExtendKeyword();

        runbyextend.run();
    }
}
