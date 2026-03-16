package com.Multithreading.ThreadMethods;
//The isAlive() method of thread class tests if the thread is alive.
//A thread is considered alive when the start() method of thread class has been called and
// the thread is not yet dead.
//This method returns true if the thread is still running and not finished.
class IsAliveMethod extends Thread {
  public void run(){

      try{
Thread.sleep(3000);

System.out.println("Is run() method is alive>>>"+Thread.currentThread().isAlive());
      }catch(InterruptedException e){
          System.out.println(e.getMessage());

      }

    }

    public static void main(String[] args) {
      IsAliveMethod t1 = new IsAliveMethod();
        System.out.println("before start method thread is alive ? >>>" + t1.isAlive());
        t1.start();

        System.out.println("after start method thread is alive ? >>>" + t1.isAlive());
        t1.stop();
        System.out.println("after stop method thread is alive ? >>>" + t1.isAlive());



    }
}
