package com.Java8Feactures.OptionalClass;

import java.util.Optional;
//ofNullable() → allows null values
//isPresent() Returns true if value is present.
public class OptionalWithNullValue {
    public static void main(String[] args) {
        Optional<String> name = Optional.ofNullable(null);
        System.out.println(name.isPresent());
    }
}
