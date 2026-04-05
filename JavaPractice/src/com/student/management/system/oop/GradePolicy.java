package com.student.management.system.oop;

public final class GradePolicy {
	
	private static final int A_PLUS;
	private static final int A_GRADE;
	private static final int B_PLUS;
	private static final int B_GRADE;
	private static final int C_PLUS;
	private static final int C_GRADE;
	private static final int D_GRADE;
	private static final int PASSING_MARKS;
	
	private GradePolicy()
	{
		
	}
	static
	{
		System.out.println("Grade Policy Loaded");
		A_PLUS=95;
		A_GRADE=90;
		B_PLUS=80;
		B_GRADE=70;
		C_PLUS=65;
		C_GRADE=50;
		D_GRADE=40;
		PASSING_MARKS=33;
	}
	
	public static String calculateGrade(double percentage)
	{
		if(percentage>=A_PLUS)
		{
			return "A+";
		}
		if(percentage>=A_GRADE)
		{
			return "A";
		}
		if(percentage>=B_PLUS)
		{
			return "B+";
		}
		if(percentage>=B_GRADE)
		{
			return "B";
		}
		if(percentage>=C_PLUS)
		{
			return "C+";
		}
		if(percentage>=C_GRADE)
		{
			return "C";
		}
		if(percentage>=D_GRADE)
		{
			return "D";
		}
		return "F";		
	}

}
