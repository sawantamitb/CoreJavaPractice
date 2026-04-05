package com.stringoperation;

public class PrintEvenOddWordsFromString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "Sky is the blue & vast";
		StringBuffer str3 = new StringBuffer();
		StringBuilder sb = new StringBuilder();
		String data[] = str.split(" ");
		for (String word : data) {
			if (word.length() % 2 == 0) 
			{
				sb.append(word);
				sb.append(" ");
			}				
		}
		System.out.println("Even Words :"+sb.toString());				
	}
}
