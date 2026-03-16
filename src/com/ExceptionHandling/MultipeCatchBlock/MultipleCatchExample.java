package com.ExceptionHandling.MultipeCatchBlock;

//Note Java checks catch blocks from top to bottom.
//If a parent exception is written first, it will catch all child exceptions,
// making the child catch block unreachable.
//Therefore, we must always write more specific child exceptions first
// then parent as JVM checks catch block from top to bottom so child exceptions first
// and general exceptions later.i.e. Unchecked first and then checked as per the Exception Hierarchy
public class MultipleCatchExample {


    public static  void main(String [] args){

        try{

            int arr[] = new int[5];
            arr[10]=50;// ArrayIndexOutOfBoundException

        }

        catch(ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index issue");
        }
            catch(RuntimeException e){
              System.out.println("Runtime Issue");

            }

        catch(Exception e){

            System.out.println("General Exception");
        }
        }
    }

