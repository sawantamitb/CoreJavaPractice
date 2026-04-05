package com.operators;

public class BitwiseOperators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=5,b=3,result;
		System.out.println("Bitwsie And & OR");
		System.out.println("Bitwsie And "+(a&b));
		System.out.println("Bitwsie OR "+(a|b));
		System.out.println("Bitwsie Exclusive OR "+(a^b)); // if 0 & 1 then 1 else 0
		System.out.println("Bitwsie Complement "+(~a));
		System.out.println("Bitwsie Left Shift "+(a<<1));
		System.out.println("Bitwsie Right Shift "+(a>>2));
	}

}
