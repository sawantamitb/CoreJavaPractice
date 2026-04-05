package com.oops.constructor;

public class Runner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Student defaultconstructor = new Student();
		
		
		System.out.println("Private Customer calling");
		Student privateconstructor = Student.studentEnglishMark(20, 86);
		/*
		 * System.out.println("Roll Number "+privateconstructor.getRollnumber());
		 * System.out.println("English Marks "+privateconstructor.getMarksInEnglish());
		 */
		System.out.println(privateconstructor);
		System.out.println();
		
		Student constructorparamerized = new Student(100, "AS", 2405, 88, 89, 90, "A+");
		/*
		 * System.out.println(constructorparamerized.getRollnumber());
		 * System.out.println(constructorparamerized.getName());
		 * System.out.println(constructorparamerized.getAge());
		 * System.out.println(constructorparamerized.getMarksInEnglish());
		 * System.out.println(constructorparamerized.getMarksInMaths());
		 * System.out.println(constructorparamerized.getMarksInScience());
		 * System.out.println(constructorparamerized.getGrade());
		 */	
		System.out.println(constructorparamerized);
		System.out.println();
		
		// Update default constructor values
		System.out.println("Setting the values to print updated values");
		constructorparamerized.setRollnumber(1);
		constructorparamerized.setName("Amit");
		constructorparamerized.setAge(38);
		constructorparamerized.setMarksInEnglish(67);
		constructorparamerized.setMarksInMaths(67);
		constructorparamerized.setMarksInScience(88);
		constructorparamerized.setGrade("A");
		
		System.out.println("Updated values printing");
		/*
		 * System.out.println(constructorparamerized.getRollnumber());
		 * System.out.println(constructorparamerized.getName());
		 * System.out.println(constructorparamerized.getAge());
		 * System.out.println(constructorparamerized.getMarksInEnglish());
		 * System.out.println(constructorparamerized.getMarksInMaths());
		 * System.out.println(constructorparamerized.getMarksInScience());
		 * System.out.println(constructorparamerized.getGrade());
		 */
		System.out.println(constructorparamerized);
		System.out.println();
		
		Student copyconstructor = new Student(defaultconstructor);
		System.out.println("This is copying the default constructor values");
		/*
		 * System.out.println(defaultconstructor.getRollnumber());
		 * System.out.println(defaultconstructor.getName());
		 * System.out.println(defaultconstructor.getAge());
		 * System.out.println(defaultconstructor.getMarksInEnglish());
		 * System.out.println(defaultconstructor.getMarksInMaths());
		 * System.out.println(defaultconstructor.getMarksInScience());
		 * System.out.println(defaultconstructor.getGrade());
		 */
		System.out.println(defaultconstructor);
		System.out.println();
		
		System.out.println("Compare the two objects using equals method");
		System.out.println(defaultconstructor.equals(defaultconstructor));
		System.out.println(defaultconstructor.equals(constructorparamerized));
		System.out.println(defaultconstructor.equals(copyconstructor));
		System.out.println(defaultconstructor.equals(privateconstructor));		
	}
}
