package com.Java8Feactures.MethodRefrence;

import java.util.Arrays;
import java.util.List;

//Reference instance method of a particular object.
public class InstanceMethodReference {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Vinod","Angad","Pimpale");
        list.forEach(System.out::println);
    }
    //Explanation: In this code, forEach() iterates over the list elements and
    // System.out::println is an instance method reference that calls println() for each element.
    // It is a shorter version of the lambda expression x -> System.out.println(x).
}
