package com.Java8Feactures.LambdaExpression.LambdaWayToWrite;

public class UsingLambdaExpression {
    public static void main(String[] args) {
      Hello h=  ()->{
            System.out.println("Hello Vinod");
        };

        h.sayHello();
         }
}
