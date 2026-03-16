package com.Multithreading.ThreadMethods;
//volatile ensures visibility of changes to a variable across threads.
// It does not make operations atomic.
public class VolatileKeyword {
    volatile  boolean running=true;

    public static void main(String[] args) throws  InterruptedException{
        final  VolatileKeyword vk = new VolatileKeyword();
        Thread t1 = new Thread(new Runnable() {
            @Override
            public void run() {
                while(vk.running){
                    // do somework
                }
                System.out.println("Thread Stopped!");
            }
        });
        t1.start();
        Thread.sleep(1000);// main thread waits
        vk.running = false; // change visible to t1;
        t1.join();
    }
}
