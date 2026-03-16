package com.Java8Feactures.FunctionalInterface.Practice.MutiParaeters;

public class Addition {
    public static void main(String[] args) {
        Addable add = (a, b)->a+b;
        System.out.println("Addition is"+add.sum(10,50));
    }
}
