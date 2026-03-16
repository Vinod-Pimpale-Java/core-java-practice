package com.ExceptionHandling.CustomException;

public class InsufficientFund extends  RuntimeException{

    int amount;

    public InsufficientFund(String message){

        super(message);
    }
}
