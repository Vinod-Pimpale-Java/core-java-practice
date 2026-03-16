package com.CollectionsFrameWork.List.Stack;

import java.util.Stack;

public class StackPushMethod {
    public static void main(String[] args) {
        Stack<String> stk = new Stack<String>();
        System.out.println("Use push() method to add elements");
        stk.push("Vinod");
        stk.push("Gayatri");
        stk.push("Piyush");
        stk.push("Priyanka");
        System.out.println("Printing original Stack");
        System.out.println(stk);
        //Peek() Method View top
        System.out.println("Peek() Method View top " +
                "that is it will show the last pushed element as Stack is LIFO");
        System.out.println(stk.peek());
        System.out.println("Pop() Method Removes from top that is (last inserted)");
        System.out.println(stk.pop());
        System.out.println(stk);
        System.out.println("Empty() check is stack is empty or not");
        System.out.println(stk.empty());





    }
}
