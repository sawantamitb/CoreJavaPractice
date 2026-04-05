package com.stringoperation;

import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicateWordFromString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String name = "Time after Time";
		Set<String> linkedhashset = new LinkedHashSet<String>();
		StringBuilder sb = new StringBuilder();		
		String inputarray[] = name.split(" ");
		for (String c : inputarray) {
			if (linkedhashset.add(c)) {
				sb.append(c+" ");				
			}
		}
		System.out.println(sb);
	}
}
