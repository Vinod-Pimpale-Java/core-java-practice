package com.Java8Feactures.LambdaExpression.LambdaWayToWrite;

public class PrintingMessage {
    public static void main(String[] args) {
        // as interface printable method display() has now argument in it use used lambda without parameter
        //as () -> { body }
        //p is a reference variable of type Printable.
        Printable p = ()->{
            System.out.println("Print the message:Hello Vinod");
        };
        p.display();
    }
}
