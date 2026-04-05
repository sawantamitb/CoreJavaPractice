package com.operators;

public class InstanceOperator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// instanceof -> object belong to certain class or not
		StringBuilder name = new StringBuilder();
		if(name instanceof Object)
		{
			System.out.println("Yes");
		}
		else
		{
			System.out.println("No");
		}
		
		Integer a = new Integer(10);
		if(a instanceof Integer)
		{
			System.out.println("Yes");
		}
		else
		{
			System.out.println("No");
		}
	}

}
