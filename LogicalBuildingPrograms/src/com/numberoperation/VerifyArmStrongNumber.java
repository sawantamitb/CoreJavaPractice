package com.numberoperation;

public class VerifyArmStrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int number = 153, lastdigit = 0;
		int originalnumber = number;
		int armstrongnumber = 0;

		while (number != 0) {
			lastdigit = number % 10;
			number = number / 10;
			armstrongnumber = armstrongnumber + (lastdigit * lastdigit * lastdigit);
		}

		if (originalnumber == armstrongnumber) {
			System.out.println(originalnumber + " is the armstrong number.");
		} else {
			System.out.println(originalnumber + " is not the armstrong number.");
		}
	}

}
