package com.swapped;

//Swap of Two Numbers Using Temp Variable

public class SwapofTwoNumbersUsingTempVariable {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		int a=10,b=20;
		int temp;
		
		System.out.println("Before Swapping");
		System.out.println("Value of a "+a);
		System.out.println("Value of b "+b);
		
		temp=a;
		a=b;
		b=temp;
		
		System.out.println("After Swapping");
		System.out.println("Value of a "+a);
		System.out.println("Value of b "+b);

	}

}
