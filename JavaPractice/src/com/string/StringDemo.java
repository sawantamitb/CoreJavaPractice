package com.string;

public class StringDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x=10,y=10;
		String n1="Amit";
		String n2="Amit";
		String n3="amit";
		String n4="       a mit ";
		String n5="";
		String data = "Hello World";
		
		System.out.println(n1.hashCode());
		System.out.println(n2.hashCode());
		
		//equal and equalignorecase method
		System.out.println(x==y);
		System.out.println(n1==n2);
		System.out.println(n1.equals(n2));
		System.out.println(n1.equals(n3));
		System.out.println(n1.equalsIgnoreCase(n2));
		System.out.println(n1.equalsIgnoreCase(n3));
		
		// length trim method
		System.out.println("Length: "+n4.length());
		System.out.println("Length: "+n4.trim().length());
		
		// upper case & lower case method
		System.out.println("Length: "+n3.toUpperCase());
		System.out.println("Length: "+n2.toLowerCase());
		
		// concat method
		System.out.println(n2.concat("_Sawant"));
		
		// ChatAt Method
		System.out.println(n4.charAt(9));
		
		// contains Method
		System.out.println(n2.contains("it"));
				
		// ChatAt Method
		System.out.println(n5.isEmpty());		
		
		// substring (start position, before the nth position)
		System.out.println(data.substring(2,5));
		
		// replace string
		System.out.println(data.replace("l","L"));
		
		//indexof (return the index of first occurence)
		System.out.println(data.indexOf("o"));
		
		//lastindexof (return the last index of occurence)
		System.out.println(data.lastIndexOf("o"));
		
	}
}
