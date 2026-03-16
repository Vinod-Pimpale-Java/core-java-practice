package com.Java8Feactures.LambdaExpression.LambdaWayToWrite;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SortingList {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(5,10,7,2,9,3);
        //sort() is method of list interface is internally looks like void sort(Comparator<? super E> c)
        //it required comparator interface
        // lambada internally implements comparator interface as below
        //interface Comparator<T> {
        //    int compare(T o1, T o2);}
        //(a,b) -> a-b this means (a,b) -> { return a - b;
        //}
        list.sort((a,b)->a-b);
        //return value is Negative	a comes before b
        //return value is Positive	b comes before a
        //return value is 0	both equal
        System.out.println(list);
    }
}
