package com.numberoperation;

public class VerifyPalindromeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int number = 121, reversenumber = 0, lastdigit;
		int originalnumber = number;
		System.out.println("Given Number is " + number);

		// code for reverse number

		while (number != 0) 
		{
			lastdigit = number % 10;		
			/*
			 * // check for overflow if (reversenumber > Integer.MAX_VALUE / 10 ||
			 * (reversenumber == Integer.MAX_VALUE / 10 && lastdigit > 7)) { System.out.
			 * println("The given number is out of the range | WARNING OVERFLOWED!!! ");
			 * System.exit(0); } // check for underflow if (reversenumber <
			 * Integer.MIN_VALUE / 10 || (reversenumber == Integer.MIN_VALUE / 10 &&
			 * lastdigit < -8)) { System.out.
			 * println("The given number is out of the range | WARNING UNDERFLOWED!!!");
			 * System.exit(0); }
			 */
			
			// System.out.println("Last Digit Number is "+lastdigit);
			reversenumber = reversenumber * 10 + lastdigit;
			// System.out.println("Reverse Number is "+reversenumber);
			number = number / 10;
			// System.out.println("Updated Number is "+number);
			
		}
		if(reversenumber==originalnumber)
		{
			System.out.println(reversenumber+" is the palindrome number");
		}
		else
		{
			System.out.println(reversenumber+" is not the palindrome number");
		}
		
	}
}
