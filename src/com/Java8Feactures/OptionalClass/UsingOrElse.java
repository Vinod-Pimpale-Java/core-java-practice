package com.Java8Feactures.OptionalClass;

import java.util.Optional;

//Return default value if Optional is empty.
public class UsingOrElse {
    public static void main(String[] args) {
        Optional<String> name = Optional.ofNullable(null);
        String result = name.orElse("Default name");
        System.out.println(result);
    }
}
