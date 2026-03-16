package com.Java8Feactures.FunctionalInterface.BuildInInterfaces.Supplier;

import java.util.function.Supplier;

public class SupplierExample2 {
    public static void main(String[] args) {
        Supplier<String> str = ()->"Hello Vinod";
        str.get();
    }
}
