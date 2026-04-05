package com.numberoperation;

import java.math.BigInteger;

public class CalculateFactorialNumberofBigNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 50;
		BigInteger result = BigInteger.ONE;
		if(n==0)
		{
			System.out.println("Factorial of n is 1");
		}
		else 
		{
			while(n>=1)
			{
				result = result.multiply(BigInteger.valueOf(n));
				n--;					
			}
			System.out.println("Factorial of n is "+result);
		}
		
	}

}
