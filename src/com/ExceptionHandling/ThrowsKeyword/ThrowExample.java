package com.ExceptionHandling.ThrowsKeyword;

import java.io.IOException;

//The throw keyword is used to explicitly throw an exception instance
// inside a method body, whereas throws is used in the method
// signature to declare exceptions that the method may propagate to its caller.
// throw transfers control immediately,
// while throws only delegates responsibility to the calling method.
public class ThrowExample {

    public static  void methodA() throws IOException {

        throw new IOException("File Error");

    }

    public static void main(String[] args) {
        try{
            methodA();
        }catch(IOException e){
            System.out.println("Handled in main");
        }
    }
}
