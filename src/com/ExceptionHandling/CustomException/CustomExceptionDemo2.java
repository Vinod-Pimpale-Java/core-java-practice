package com.ExceptionHandling.CustomException;

public class CustomExceptionDemo2 {

    public static void accountBalance(double balance) throws InsufficientFund{
        if(balance<100000.00){
            throw new InsufficientFund("Account has insufficient Fund");

        }
        System.out.println("Amount Deducted");
    }

    public static void main(String[] args) {
        try{
            accountBalance(300000);
        }catch(InsufficientFund e){
            System.err.println("Exception caught"+" "+e.getMessage());

        }
        System.out.println("Program continues...");
        System.out.println(100+100+"Java");
        System.out.println(100+100+"Java"+100+100);

    }
}
