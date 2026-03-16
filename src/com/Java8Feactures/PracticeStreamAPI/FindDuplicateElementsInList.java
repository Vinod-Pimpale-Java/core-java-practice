package com.Java8Feactures.PracticeStreamAPI;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FindDuplicateElementsInList {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10,20,10,30,40,50,40,60,10,40);
        Set<Integer> set = new  HashSet<Integer>();
        list.stream().filter(x->!set.add(x))
                    .forEach(System.out::println);
    }
}
