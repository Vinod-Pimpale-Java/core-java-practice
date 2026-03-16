package com.ExceptionHandling.CustomException;

public class CustomExceptionDemo {

    public static void validateAge(int age) throws InvalidAgeException{
        if(age<18){
            throw new InvalidAgeException("Age Must be 18 or above 18");
        }
        System.out.println("You are eligible");
    }

    public static void main(String[] args) {
        try{
            validateAge(30);
        }catch(InvalidAgeException e){
            System.err.println("Exception caught"+" "+e.getMessage());
        }
        System.out.println("Program continues...");
    }


}
