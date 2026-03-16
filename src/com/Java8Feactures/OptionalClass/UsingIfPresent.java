package com.Java8Feactures.OptionalClass;

import java.util.Optional;

//Execute code only if value exists and Returns true if value is present.
public class UsingIfPresent {
    public static void main(String[] args) {

        Optional<String> name = Optional.of("Vinod");

        name.ifPresent(x -> System.out.println("Value is: " + x));
    }
}
