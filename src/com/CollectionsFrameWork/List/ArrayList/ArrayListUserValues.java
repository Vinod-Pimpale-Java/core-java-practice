package com.CollectionsFrameWork.List.ArrayList;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class ArrayListUserValues {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();

        Scanner sc = new Scanner(System.in);
        for (int i = 1; i <= 5; i++) {
            System.out.println("Enter 5 mobile numbers>>>"+i+":");
            String mobileNumber = sc.next();
            list.add(mobileNumber);
        }
        Iterator<String> itr = list.iterator();
        while(itr.hasNext()) {
            System.out.println(itr.next());
        }

    }
}
