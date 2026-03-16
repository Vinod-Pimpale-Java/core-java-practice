package com.Java8Feactures.FunctionalInterface.Practice.NoParameter;

public class NoParameter {
    public static void main(String[] args) {
        Message m = ()->System.out.println("Hello Vinod");
        m.read();
    }
}
