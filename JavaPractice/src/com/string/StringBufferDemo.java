package com.string;

public class StringBufferDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "Hello World";
		String str1 = new String("Hello World");
		StringBuffer sb1 = new StringBuffer("Hello World");

		// length
		System.out.println(sb1.length());

		// concat
		System.out.println(sb1.append(" Java"));

		// chatAt
		System.out.println(sb1.charAt(0));

		// indexof
		System.out.println(sb1.indexOf("o", 5));

		// lastindexof
		System.out.println(sb1.lastIndexOf("l", 10)); // search from backward

		// reverse?
		System.out.println(sb1.reverse());
		System.out.println(sb1.reverse());

		// insert delete in between the string
		System.out.println(sb1.insert(6, "Amit "));
		System.out.println(sb1.deleteCharAt(5));
		System.out.println(sb1.delete(5, 9));
		
		//replace
		System.out.println(sb1.replace(0, 5, "INDIA"));
		
		//capacity
		System.out.println(sb1.capacity());

	}

}
