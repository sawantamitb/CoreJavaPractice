package com.swapped;

//Swap of Two Numbers Using Temp Variable

public class SwapofTwoNumbersUsingExOR {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		int a=10,b=20;
		int temp;
		
		System.out.println("Before EXOR");
		System.out.println("Value of a "+a);
		System.out.println("Value of b "+b);
		System.out.println();
		a=a^b;
		System.out.println("Value of a "+a);
		b=a^b;
		System.out.println("Value of b "+b);
		a=a^b;
		System.out.println("Value of a "+a);
		
	}

}
