package com.Java8Feactures.MethodRefrence;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//A Method Reference is a shortcut syntax to call an existing method using Lambda.
//When a lambda expression only calls one method,
// instead of writing the full lambda we can directly reference that method.
//So think like this:
//Lambda Expression → Method Reference (Shortcut)
//We can use it only when lambda just calls an existing method.
// here lambdas contain logic, not just method calls. so There is no existing method being called.
//So we must create methods first.
public class MethodRefrenceDemo {
    public static void main(String[] args) {
        List<Integer> salaries = Arrays.asList(20000,40000,60000,80000);

     List<Integer> result =   salaries.stream()
             .filter(s -> s > 30000).map(s -> s + 5000).collect(Collectors.toList());
        System.out.println(result);
    }

}
