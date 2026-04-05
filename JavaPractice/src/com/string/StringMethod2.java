package com.string;

public class StringMethod2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x = 10, y = 10;
		String n1 = "Amit";
		String n2 = "Amit";
		String n3 = "amit";
		String n4 = "       a mit ";
		String n5 = "";

		// length trim method
		System.out.println("Length: " + n4.length());
		System.out.println("Length: " + n4.trim().length());
		
		// upper case & lower case method
		System.out.println("Length: " + n3.toUpperCase());
		System.out.println("Length: " + n2.toLowerCase());

		// concat method
		System.out.println(n2.concat("_Sawant"));

		// ChatAt Method
		System.out.println(n4.charAt(9));

		// contains Method
		System.out.println(n2.contains("it"));

		// Isempty Method
		System.out.println(n5.isEmpty());

	}

}
