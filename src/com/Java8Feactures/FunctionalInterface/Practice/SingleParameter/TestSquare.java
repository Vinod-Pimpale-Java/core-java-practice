package com.Java8Feactures.FunctionalInterface.Practice.SingleParameter;

public class TestSquare {
    public static void main(String[] args) {
        Square sq = (a)->a*a;
        System.out.println("Square of the number is "+sq.calculate(6));
    }
}
