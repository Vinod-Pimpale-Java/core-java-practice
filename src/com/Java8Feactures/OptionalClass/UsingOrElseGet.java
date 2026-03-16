package com.Java8Feactures.OptionalClass;

import java.util.Optional;

//orElseGet() → executes lambda only if value is absent
//Returns value if present or calls Supplier for default (lazy).
public class UsingOrElseGet {
    public static void main(String[] args) {
        Optional<String> name = Optional.ofNullable(null);

        String result = name.orElseGet(() -> "Generated Value");

        System.out.println(result);
    }
}
