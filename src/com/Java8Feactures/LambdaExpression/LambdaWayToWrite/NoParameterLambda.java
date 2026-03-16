package com.Java8Feactures.LambdaExpression.LambdaWayToWrite;

public class NoParameterLambda {
    public static void main(String[] args) {
         Message m = ()->{
             System.out.println("Welcome Vinod");
         };
         m.show();
    }
}
