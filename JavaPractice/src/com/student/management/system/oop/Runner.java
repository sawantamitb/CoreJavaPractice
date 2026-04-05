package com.student.management.system.oop;
import static com.student.management.system.oop.Student.*;
public class Runner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Teacher t1 = new Teacher("Amit", 38, "8082503901", "Address 1", "T101","Professor", "Maths", 14);
		//t1.calculateSalary();
		t1.displayPersonInformation();

		Teacher t2 = new Teacher("Amit", 38, "8082503901", "Address 1","T102", "Professor", "Maths", 14);
		//t1.calculateSalary();
		t2.displayPersonInformation();

		Teacher t3 = new Teacher("Amit", 38, "8082503901", "Address 1", "T103", "Professor", "Maths", 14);
		//t3.calculateSalary();
		t3.displayPersonInformation();
		// System.out.println(p.toString());
		 	
	
		// Student Data
		// Upcasting & Downcasting (Polymorphism)
//		Person p = new Student("Deepak", 35, "8082503901", "Address 2", 20, 50, 40, 35);
//		Student p = new Student.StudentBuilder("Deepak", 36, "Bhandup", "9382123456")
//		((Student) p).displayStudentInformation();
//		p.updateInformation("Sector 1", "8765123456");
//		((Student) p).displayStudentInformation();
//		p.updateInformation("8700123451",true);
//		((Student) p).displayStudentInformation();
//		p.updateInformation("Sector 10");
//		((Student) p).displayStudentInformation();
		
		Person s1 = new Student
				.StudentBuilder("Ramesh", 35, "Address 2","8082503901")
				.setRollnumber(11)
				.setMarksInEnglish(67)
				.setMarksInMaths(89)
				.setMarksInScience(88)
				.build();
				
		((Student) s1).displayStudentInformation();
		
		Person s2 = new Student
				.StudentBuilder("Amit", 35, "Address 2","8082503901")
				.setRollnumber(11)
				.setMarksInEnglish(67)
				.setMarksInMaths(89)
				.setMarksInScience(88)
				.build();
				
		((Student) s2).displayStudentInformation();
		
		System.out.println("------------------------------------------------------");
		System.out.println("Total Students Added: "+getStudentCount());
		System.out.println("Total Teacher Added: "+Teacher.getTeacherCount());
		System.out.println("Total Persons Added: "+Person.getPersonCount());
		System.out.println("------------------------------------------------------");
		
		/*
		 * Teacher t1 = new
		 * Teacher("Deepak",35,"8976123456","Address 2","T101","Professor","Maths",15);
		 * t1.displayPersonInformation();
		 */
	}
}
