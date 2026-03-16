package com.Java8Feactures.LambdaExpression.LambdaWayToWrite;

public class FindLength {
    public static void main(String[] args) {
        //Single statement → No () ,  {} and No return required
        LengthInterface l =str->str.length();
        System.out.println("Length of string is:"+l.getLength("Vinod"));
    }
}
