package com.String.StringMethods;



public class StringMethodsPractice {

    public static void main(String[] args) {
        String str = "Java BackEnd Developer";

        String str2 =".net Backend Developer";

        System.out.println(str.length()); //Returns total number of characters including spaces.
        System.out.println(str.trim());//Removes leading and trailing spaces before and after string
        System.out.println(str.toUpperCase());//Converts all characters to uppercase.
        System.out.println(str.toLowerCase());//Converts all characters to lowercase.
        System.out.println(str.substring(2,5));//Returns characters from index 2 to 5 (end index excluded).
        System.out.println(str.concat("Developer"));//Checks whether the string contains the given word (returns true/false).
        System.out.println(str.startsWith("Jav"));//Checks if the string starts with the given prefix.
        System.out.println(str.endsWith("er"));//Checks if the string ends with the given suffix.
        System.out.println(str.replace("Java",".net"));
        System.out.println(str.charAt(6));// gives the character at index 6
        System.out.println(str.indexOf("v"));// Give the index of particular character into string
        System.out.println(str.equals(str2));// Check and compare actual content of two strings
        System.out.println(str.compareTo(str2));// Compare the two strings alphabetically length wise if length is equal gives o/p 0 ,
                                                // if 1st string length is small give negative number ,
                                               // if 1st string length is large gives positive value

        System.out.println(str.concat(str2));// concat two strings if two strings are different
        String[] arr = str.split(" ");  // Splits string into array.
        for(String str3 : arr){
            System.out.println(str3);
        }


    }
}
