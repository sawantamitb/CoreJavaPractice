package com.conditional;

public class GradeCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int calculatepercentage = 71;
		char grade;
		if (calculatepercentage > 90) 
		{
			grade = 'A';
		} else if (calculatepercentage <= 90 && calculatepercentage >= 80) {
			grade = 'B';
		} else if (calculatepercentage < 80 && calculatepercentage >= 70) {
			grade = 'C';
		} else if (calculatepercentage < 70 && calculatepercentage >= 60) {
			grade = 'D';
		} else {
			grade = 'E';
		}
		System.out.println(grade);
	}

}
