package com.ExceptionHandling.UncheckedException;

public class UncheckedException {

    public static void main(String[] args){

        try{

            String str = null;
            System.out.println(str.length());// NullPointerException
        }
        catch(NullPointerException e){

            System.out.println("NullPointerException Handled");


        }
    }
}
