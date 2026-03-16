package com.Java8Feactures.LambdaExpression.LambdaWayToWrite;

public class FindCube {
    public static void main(String[] args) {
        //Normal way of lambda
        Cube c1=(a)->{return a*a*a;};
        // here only one parameter so no need of () and return {} it's optional so below is enhanced lambda
        Cube c = a->a*a*a;
        System.out.println(c1.cube(3));
        System.out.println(c.cube(3));
    }
}
