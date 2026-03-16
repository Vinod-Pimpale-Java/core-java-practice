package com.Multithreading.ThreadMethods;

public class RunMethodByInterface implements  Runnable{
    @Override
    public void run() {

    }

    public static void main(String[] args) {
RunMethodByInterface runbyinterface = new RunMethodByInterface();

Thread tr = new Thread(runbyinterface); // when we use runneable interface we need to
                                       // explicitly create an object of class
                                      //and thread to call run method

        tr.run();
    }
}
