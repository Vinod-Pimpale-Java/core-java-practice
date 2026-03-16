// Used when you want to execute an loop at least once as the condition is checked at last
// Syntax initialization;
           // do{
//          Statement;
//          inc/dec;
            //}
// while(Condition);
// }
package com.LoopingStatement;

public class DoWhileLoop {

    public static void main(String[] args) {

        int i=1;
        do{
            System.out.println("Value of i is>>>"+i);
            i++;
        }
      while(i<=10);

      int j=10;
      do{
          System.out.println("Value is j is >>>"+j);
          j++;
      }
      while(j<=20);
    }
}
