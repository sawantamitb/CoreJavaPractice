package com.methods;

public class CalculatorApp {
	public static void main(String[] args) {
		double num1 = 10, result;
		int num2 = 5;
		
		calculateSum(num1, num2);
		result = calculateSubstraction(num1, num2);
		System.out.println("Substraction " + result);
		calculateMultiplicationofTwoNumbers(num1, num2);
		calculateDivisionofTwoNumbers(num1, num2);
	}

	private static void calculateDivisionofTwoNumbers(double num1, int num2) {
		double result;
		result = num1 / num2;
		System.out.println("Quotient " + result);
	}

	
	private static void calculateMultiplicationofTwoNumbers(double num1, int num2) {
		double result;
		result = num1 * num2;
		System.out.println("Multiplication " + result);
	}

	// void method
	private static void calculateSum(double num1, int num2) {
		double result = num1 + num2;
		System.out.println("Addition " + result);
	}

	// return method
	private static double calculateSubstraction(double num1, int num2) {
		double result = num1 - num2;
		return result;
	}

}
