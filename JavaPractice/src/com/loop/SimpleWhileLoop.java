package com.loop;

public class SimpleWhileLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i=1;
		while (i<=2)
		{
			System.out.println(i);
			i++;			
		}
		System.out.println();
		while(true)
		{			
			if(i<=5)
			{
				System.out.println("I am in the while loop");
				i++;
			}
			else
			{
				break;
			}
		}
		System.out.println();
		do
		{
			System.out.println("I am in the do while loop");
			i++;
		}
		while(i<=9);
		
		
		
	}
}
