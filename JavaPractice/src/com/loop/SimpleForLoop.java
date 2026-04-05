package com.loop;

public class SimpleForLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// simple for loop
		System.out.println("simple for loop");
		for (int i = 1; i <= 5; i++) {
			System.out.println(i);
		}
		System.out.println();

		// reverse loop
		System.out.println("Reverse for loop");
		for (int j = 5; j >= 1; j--) {
			System.out.println(j);
		}
		System.out.println();
		// Nested Foor Loop
		System.out.println("Nested for loop");
		for (int i = 5, j = 1; i >= 1; i--, j++) {
			System.out.println(i + " " + j);
		}

		// infinite loop
		/*
		 * System.out.println("Infinite for loop"); for (int j = 5;; j++) {
		 * System.out.println(j); }
		 */

	}

}
