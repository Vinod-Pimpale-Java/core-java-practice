package com.Java8Feactures.LambdaExpression.LambdaWayToWrite;

public class NormalWayBeforeLambda {
    public static void main(String[] args) {
        Hello h = new Hello() {
            @Override
            public void sayHello() {
                System.out.println("Hello Vinod");
            }
        };
        h.sayHello();
    }
}
