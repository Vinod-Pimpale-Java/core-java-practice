package com.Multithreading.ThreadMethods;

public class GetIdMethod implements  Runnable{
    @Override
    public void run() {
        {
            System.out.println("thread is running....");

        }
    }

    public static void main(String[] args) {
      GetIdMethod id = new GetIdMethod();
        Thread t1 = new Thread(id);
        Thread t2 = new Thread(id);
        Thread t3 = new Thread(id);
        Thread t4 = new Thread(id);

        System.out.println("first thread name is>>>" + t1.getName());
        System.out.println("second thread name  is>>>" + t2.getName());
        System.out.println("thired thread name  is>>>" + t3.getName());
        System.out.println("fourth thread name  is>>>" + t4.getName());
        System.out.println("first thread Id is>>>" + t1.getId());
        System.out.println("second thread Id is>>>" + t2.getId());
        System.out.println("thired thread Id is>>>" + t3.getId());
        System.out.println("fourth thread Id is>>>" + t4.getId());

        t1.start();
        t2.start();
        t3.start();
        t4.start();

    }
}
