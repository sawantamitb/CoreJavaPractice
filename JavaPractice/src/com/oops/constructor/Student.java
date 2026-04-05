package com.oops.constructor;

import java.util.Objects;

public class Student {

	// TODO Auto-generated method stub

	// instance variable
	private int rollnumber;
	private String name;
	private int age;
	private double marksInEnglish;
	private double marksInMaths;
	private double marksInScience;
	private String grade;

	// Default constructor
	public Student() {
		System.out.println("This is default constructor");
		System.out.println("Default Constructor Calling\n");
	}

	// constructor with parameterized
	public Student(int rollnumber, String name, int age, double marksInEnglish, double marksInMaths,
			double marksInScience, String grade) {		
		
		this(); // calling default constructor (Constructor chaining)
		System.out.println("Default constructor called due to this() method in the parameterized constructor");
		System.out.println("Parameterized Constructor Calling");		
		this.rollnumber = rollnumber;
		this.name = name;
		this.age = age;
		this.marksInEnglish = marksInEnglish;
		this.marksInMaths = marksInMaths;
		this.marksInScience = marksInScience;
		this.grade = grade;
	}

	// Copy Constructor
	public Student(Student p) {
		System.out.println("Copy Constructor");
		this.rollnumber = p.rollnumber;
		this.name = p.name;
		this.age = p.age;
		this.marksInEnglish = p.marksInEnglish;
		this.marksInMaths = p.marksInMaths;
		this.marksInScience = p.marksInScience;
		this.grade = p.grade;
	}
	
	// private constructor
	private Student(int rollnumber, double marksInEnglish)
	{
		this.rollnumber = rollnumber;
		this.marksInEnglish=marksInEnglish;		
	}
	
	public static Student studentEnglishMark(int rollnumber, double marksInEnglish)
	{
		// private constructor calling using methods
		Student studentresult=new Student(rollnumber, marksInEnglish);
		return studentresult;		
	}

	/**
	 * @return the rollnumber
	 */
	public int getRollnumber() {
		return rollnumber;
	}

	/**
	 * @param rollnumber the rollnumber to set
	 */
	public void setRollnumber(int rollnumber) {
		this.rollnumber = rollnumber;
	}

	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * @return the age
	 */
	public int getAge() {
		return age;
	}

	/**
	 * @param age the age to set
	 */
	public void setAge(int age) {
		this.age = age;
	}

	/**
	 * @return the marksInEnglish
	 */
	public double getMarksInEnglish() {
		return marksInEnglish;
	}

	/**
	 * @param marksInEnglish the marksInEnglish to set
	 */
	public void setMarksInEnglish(double marksInEnglish) {
		this.marksInEnglish = marksInEnglish;
	}

	/**
	 * @return the marksInMaths
	 */
	public double getMarksInMaths() {
		return marksInMaths;
	}

	/**
	 * @param marksInMaths the marksInMaths to set
	 */
	public void setMarksInMaths(double marksInMaths) {
		this.marksInMaths = marksInMaths;
	}

	/**
	 * @return the marksInScience
	 */
	public double getMarksInScience() {
		return marksInScience;
	}

	/**
	 * @param marksInScience the marksInScience to set
	 */
	public void setMarksInScience(double marksInScience) {
		this.marksInScience = marksInScience;
	}

	/**
	 * @return the grade
	 */
	public String getGrade() {
		return grade;
	}

	/**
	 * @param grade the grade to set
	 */
	public void setGrade(String grade) {
		this.grade = grade;
	}

	public void calculateTotalMarks() {
		double totalMarks = marksInEnglish + marksInMaths + marksInScience;
		System.out.println("The Total marks :" + totalMarks);
	}
	
	@Override
	public String toString() {
		return "Student [Roll Number="+rollnumber+", Name="+name+", Age="+age+
				", Marks In English="+marksInEnglish+", Marks In Maths="+marksInMaths+
				", Marks In Science="+marksInScience+", Grade="+grade+"]";		
	}

	@Override
	public int hashCode() {
		return Objects.hash(age, grade, marksInEnglish, marksInMaths, marksInScience, name, rollnumber);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return age == other.age && Objects.equals(grade, other.grade)
				&& Double.doubleToLongBits(marksInEnglish) == Double.doubleToLongBits(other.marksInEnglish)
				&& Double.doubleToLongBits(marksInMaths) == Double.doubleToLongBits(other.marksInMaths)
				&& Double.doubleToLongBits(marksInScience) == Double.doubleToLongBits(other.marksInScience)
				&& Objects.equals(name, other.name) && rollnumber == other.rollnumber;
	}
}
