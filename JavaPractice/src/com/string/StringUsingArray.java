package com.string;

import java.util.Arrays;

public class StringUsingArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String data = "Hello World, How are you?";
		String words[] = data.split(" ");

		for (String temp : words) {
			System.out.println(temp);
		}
		System.out.println(Arrays.toString(words));
	}

}
