package com.stringoperation;

public class PrintTheLengthOfLastWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "        Hello  World     Moon    ";
		int count = 0;
		System.out.println(str);
		str = str.trim();
		System.out.println(str);

		char inputarray[] = str.toCharArray();
		for (int i = inputarray.length - 1; i >= 0; i--) 
		{
			if (inputarray[i] != ' ') 
			{
				count = count + 1;
			} 
			else 
			{
				if (count > 0) 
				{
					System.out.println(count);
					break;
				}
			}
		}
	}
}
