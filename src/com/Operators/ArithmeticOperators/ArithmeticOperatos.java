package com.Operators.ArithmeticOperators;

// Used for mathematical calculations
public class ArithmeticOperatos{

	int x = 10;
	int y = 20;

	public static void main(String args[]) {

		int x1 = 10;
		int y1 = 20;

		ArithmeticOperatos ao = new ArithmeticOperatos();

		int a = ao.x + ao.y; // accessing global variables by reacting the object of class

		System.out.println("The addtion of x and y is:" + " " + a);
		System.out.println("The substraction of x and y is: " + " " + (x1 - y1));
		System.out.println("The multiplication of x and y is:" + " " + (x1 * y1));
		System.out.println("The division of x and y is:" + " " + (x1 / y1));
		System.out.println("The modulus of x and y is:" + " " + (x1 % y1));

	}

}
