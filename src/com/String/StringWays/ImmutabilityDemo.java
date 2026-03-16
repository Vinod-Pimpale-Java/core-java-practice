package com.String.StringWays;

public class ImmutabilityDemo {

    public static void main(String[] args) {
        String s= "Java";
        s.concat("Developer");
        System.out.println(s);// it wil give Java only as String is immutable

        //but if you assign it to s again then ti will give hole JavaDeveloper as concat operation

        s = s.concat("Developer");  // here it wil create an new string object due to concat operation
        System.out.println(s);

        //In Java, String is immutable, so concat() does not modify the original object. It creates a new String object. If we don’t assign it back to a variable, the original value remains unchanged.
        //
        //✔ That’s why first it prints Java
        //✔ After reassignment, it prints JavaDeveloper
    }
}
