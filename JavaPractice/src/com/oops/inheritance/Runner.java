package com.oops.inheritance;

public class Runner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Child1 c= new Child1(1,3);
		System.out.println(c.toString());
		System.out.println(c.add(1, 3));
		
		Child2 c2 = new Child2(4,5,6);
		c2.add(4,5,6);
		System.out.println(c2.toString());
		System.out.println(c2.add(4,5,6));
		
	}

}
