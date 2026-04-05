package com.stringoperation;

import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicateLettersFromString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String name = "Java";
		Set<Character> linkedhashset = new LinkedHashSet<Character>();
		StringBuilder sb = new StringBuilder();
		char inputarray[] = name.toCharArray();
		for (char c : inputarray) {
			if (linkedhashset.add(c)) {
				sb.append(c+" ");				
			}
		}
		System.out.println(sb);
	}
}
