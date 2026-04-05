package com.string;

public class StringMethod1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int x = 10, y = 10;
		String n1 = "Amit";
		String n2 = "Amit";
		String n3 = "amit";
		String n4 = "       a mit ";	

		System.out.println(n1.hashCode());
		System.out.println(n2.hashCode());

		// equal and equalignorecase method
		System.out.println(x == y);
		System.out.println(n1 == n2);
		System.out.println(n1.equals(n2));
		System.out.println(n1.equals(n3));
		System.out.println(n1.equalsIgnoreCase(n2));
		System.out.println(n1.equalsIgnoreCase(n3));
		
	}

}
