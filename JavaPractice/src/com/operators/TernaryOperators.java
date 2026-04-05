package com.operators;

public class TernaryOperators {

	public static void main(String[] args) {
		int a=10,b=20,max;
		System.out.println("Max Value "+(max=a>b?a:b));
		
		boolean isEven= (a%2==0?true:false);
		System.out.println("Is Even? "+isEven);
	}

}

