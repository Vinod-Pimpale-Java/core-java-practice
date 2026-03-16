package com.Java8Feactures.LambdaExpression.LambdaWayToWrite;

public class LambdaWithMultipleParameters {
    public static void main(String[] args) {
     // Here are two parameters so taken (a,b)->
        //(a>b)?a:b This is a ternary operator, condition ? value_if_true : value_if_false
        //No need of {} bracket and return  as there is single statement as >(a>b)?a:b
        Max m = (a,b)->(a>b)?a:b;
        System.out.println(m.max(10,20));
        //When {} and return Are Required if there are multiple statement to write inside body as below
        Max m2 = (a,b) -> {
            System.out.println("Finding max value");
            return (a>b) ? a : b;

        };
        System.out.println(m.max(10,20));

    }
}
