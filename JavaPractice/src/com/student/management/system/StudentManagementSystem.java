package com.student.management.system;

import java.util.Scanner;

public class StudentManagementSystem {

	public static String studentName[] = new String[100];
	public static int studentAge[] = new int[100];
	public static double marksInEnglish[] = new double[100];
	public static double marksInMaths[] = new double[100];
	public static double marksInScience[] = new double[100];
	public static String grade[] = new String[100];
	public static int studentRollNumber[] = new int[100];
	public static Scanner scanner = new Scanner(System.in);
	public static int index = 0;

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Reading values from console
		System.out.println("Student Management System\n");
		while (true) {
			int option = selectChoice();
			switch (option) {
			case 1:
				addStudent();
				break;

			case 2:
				setPrintDetails();
				break;

			case 3:
				setPrintAllDetails();
				break;

			case 4:
				exitApplication();
				break;

			default:
				System.out.println("Please select the proper choice\n");
				break;
			}
		}

	}

	public static int selectChoice() {
		System.out.println("1. Add a student");
		System.out.println("2. Print student details");
		System.out.println("3. Print all student details");
		System.out.println("4. Exit");
		System.out.println("Enter an option [1-4]");
		int option = scanner.nextInt();
		return option;
	}

	public static void addStudent() {

		System.out.println("Enter the Student RollNumber");
		studentRollNumber[index] = scanner.nextInt();

		System.out.println("Enter the Student Name");
		studentName[index] = scanner.next();

		System.out.println("Enter the Student Age");
		studentAge[index] = scanner.nextInt();

		System.out.println("Enter the Student English Marks");
		marksInEnglish[index] = scanner.nextDouble();

		System.out.println("Enter the Student Maths Marks");
		marksInMaths[index] = scanner.nextDouble();

		System.out.println("Enter the Student Science Marks");
		marksInScience[index] = scanner.nextDouble();

		// calculate total marks and calculatepercentage
		double totalmarks = marksInEnglish[index] + marksInMaths[index] + marksInScience[index];
		double calculatepercentage = (totalmarks / 3.0);

		if (calculatepercentage >= 90) {
			grade[index] = "A+";
		} else if (calculatepercentage >= 80) {
			grade[index] = "A";
		} else if (calculatepercentage >= 70) {
			grade[index] = "B+";
		} else if (calculatepercentage >= 60) {
			grade[index] = "B";
		} else if (calculatepercentage >= 50) {
			grade[index] = "C+";
		} else if (calculatepercentage >= 40) {
			grade[index] = "C";
		} else {
			grade[index] = "F";
		}
		index++;
		System.out.println("Student information stored successfully");
	}

	public static void setPrintDetails() {
		// Printing the details on the console
		System.out.println("Please enter the index");
		int index = scanner.nextInt();
		System.out.println("Student Roll Number: " + studentRollNumber[index]);
		System.out.println("Student Name: " + studentName[index]);
		System.out.println("Student Age: " + studentAge[index]);
		System.out.println("Student English Marks: " + marksInEnglish[index]);
		System.out.println("Student Maths Marks: " + marksInMaths[index]);
		System.out.println("Student Science Marks: " + marksInScience[index]);
		System.out.println("Student Grade: " + grade[index]);
	}

	public static void setPrintAllDetails() {
		// Printing the details on the console
		System.out.println("Please enter the index");
		int index = scanner.nextInt();
		System.out.println("Student Roll Number: " + studentRollNumber[index]);
		System.out.println("Student Name: " + studentName[index]);
		System.out.println("Student Age: " + studentAge[index]);
		System.out.println("Student English Marks: " + marksInEnglish[index]);
		System.out.println("Student Maths Marks: " + marksInMaths[index]);
		System.out.println("Student Science Marks: " + marksInScience[index]);
		System.out.println("Student Grade: " + grade[index]);
	}

	public static void exitApplication() {
		System.out.println("Exiting the application");
		System.exit(0);
	}
}
