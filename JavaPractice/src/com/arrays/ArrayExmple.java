package com.arrays;

import java.lang.reflect.Array;
import java.util.Arrays;

public class ArrayExmple {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// single dimentional array
		System.out.println("Single Dimentional Array Example with foreach");
		int a[] = new int[] { 10, 20, 30, 40, 50 }; // Initialization

		for (int temp : a) {
			System.out.print(temp + " ");
		}
		System.out.println();
		System.out.println(Arrays.toString(a));

		// 2D Arrays
		System.out.println("Multi Dimentional Array Example with foreach");
		int multiarray[][] = { { 1, 2 }, { 4, 5 }, { 7, 8 } };

		for (int[] innerarray : multiarray) {
			for (int element : innerarray) {
				System.out.print(element + " ");
			}
			System.out.println();
		}

		// JaggedArrays using for each
		System.out.println("Jagged Arrays Example with foreach");
		int jaggedarray[][] = { { 1, 2, 3, 4 }, { 4, 5, 6 }, { 7, 8 }, { 9 } };

		boolean found = false;
		outerLoop: for (int[] innerarray : jaggedarray) {
			for (int element : innerarray) {
				System.out.print(element + " ");
				if (element == 5) {
					found = true;
					break outerLoop;
				}
			}
			System.out.println();
			//System.out.println(Arrays.toString(innerarray));
		}

		// JaggedArrays using for loop
		System.out.println("\nJagged Arrays Example with for loop");
		int jaggedarrays[][] = { { 1, 2, 3, 4 }, { 4, 5, 6 }, { 7, 8 }, { 9 } };
		System.out.println("Total Number of Rows " + jaggedarrays.length);
		for (int rowindex = 0; rowindex <= jaggedarrays.length - 1; rowindex++) {
			for (int colindex = 0; colindex <= jaggedarrays[rowindex].length - 1; colindex++) {
				System.out.print(jaggedarrays[rowindex][colindex] + " ");
			}
			System.out.println();
		}
	}
}
