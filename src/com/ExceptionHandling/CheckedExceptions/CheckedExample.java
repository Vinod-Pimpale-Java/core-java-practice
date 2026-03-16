package com.ExceptionHandling.CheckedExceptions;

import java.io.FileReader;
import java.io.IOException;

public class CheckedExample {

    public static void main(String args[]){

        try{

            FileReader fr = new FileReader("text.txt");
            fr.close();
        }

        catch (IOException e){

            System.out.println("Checked exception handled"+e);
        }
    }
}
