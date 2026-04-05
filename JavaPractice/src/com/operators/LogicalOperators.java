package com.operators;

public class LogicalOperators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Logical Operators");
		int a=5,b=10,c=10,d=-2;
		System.out.println("AND Condition");
		System.out.println(a<b && b>d);
		System.out.println(a<b && b<=d);
		System.out.println("OR Condition");
		System.out.println(a<b || b>d);
		System.out.println(a==b || b<=d);
		System.out.println("NOT Condition");
		System.out.println(c!=b);
		System.out.println(!(a<b || b>d));
		System.out.println(!(a==b || b<=d));
		
	}

}
