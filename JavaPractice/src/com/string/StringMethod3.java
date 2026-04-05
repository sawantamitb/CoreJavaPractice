package com.string;

public class StringMethod3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String data = "Hello World";

		// substring (start position, before the nth position)
		System.out.println(data.substring(2, 5));

		// replace string
		System.out.println(data.replace("l", "L"));

		// indexof (return the index of first occurence)
		System.out.println(data.indexOf("o"));

		// lastindexof (return the last index of occurence)
		System.out.println(data.lastIndexOf("o"));

	}

}
