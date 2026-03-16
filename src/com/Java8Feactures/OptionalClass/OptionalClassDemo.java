package com.Java8Feactures.OptionalClass;

import java.util.Optional;

//Optional is a container object which may or may not contain a non-null value.
//Introduced in Java 8 to avoid NullPointerException.
//Helps write cleaner code without lots of null checks.
public class OptionalClassDemo {
    public static void main(String[] args) {
        Optional<String> name = Optional.of("Vinod");
        System.out.println(name.get());
    }
    //Optional.of() → used when value is not null

}
