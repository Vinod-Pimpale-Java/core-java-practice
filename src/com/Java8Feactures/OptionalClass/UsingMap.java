package com.Java8Feactures.OptionalClass;

import java.util.Optional;

//Transform the value.
//Apply function if value is present, returns Optional of new value.
public class UsingMap {
    public static void main(String[] args) {
        Optional<String> name = Optional.of("Vinod");
        Optional<Integer> length = name.map(x->x.length());
        System.out.println(length.get());
    }
}
