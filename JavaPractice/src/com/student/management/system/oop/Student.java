package com.student.management.system.oop;

public final class Student extends Person {

	// TODO Auto-generated method stub

	private final int rollnumber;
	private final double marksInEnglish;
	private final double marksInMaths;
	private final double marksInScience;
	private String grade;
	private final double totalMarks;
	private final double calculatepercentage;
	private static int studentcount;

	static {
		studentcount = 0;
	}

	// public Student(String name, int age, String contactnumber, String address,
	// int rollnumber, double marksInEnglish,
	// double marksInMaths, double marksInScience) {
	// super(name, age, contactnumber, address);
	// if (validateAge(age) && validateRollNumber(rollnumber) &&
	// validateMarks(marksInEnglish)
	// && validateMarks(marksInMaths) && validateMarks(marksInScience) &&
	// validateAddress(address)
	// && validateContactMumber(contactnumber)) {
	// this.rollnumber = rollnumber;
	// this.marksInEnglish = marksInEnglish;
	// this.marksInMaths = marksInMaths;
	// this.marksInScience = marksInScience;
	// calculateTotalMarks();
	// calculatePercentage();
	// calculateGrade();
	// studentcount++;
	// }
	// }

	public Student(StudentBuilder sb) {
		super(sb.name, sb.age, sb.contactnumber, sb.address);
		this.rollnumber = sb.rollnumber;
		this.marksInEnglish = sb.marksInEnglish;
		this.marksInMaths = sb.marksInMaths;
		this.marksInScience = sb.marksInScience;
		totalMarks=calculateTotalMarks();
		calculatepercentage=calculatePercentage();
		grade=calculateGrade();
		Student.studentcount++;
	}

	/**
	 * @return the rollnumber
	 */
	public int getRollnumber() {
		return rollnumber;
	}

	/**
	 * @return the marksInEnglish
	 */
	public double getMarksInEnglish() {
		return marksInEnglish;
	}

	/**
	 * @return the marksInMaths
	 */
	public double getMarksInMaths() {
		return marksInMaths;
	}

	/**
	 * @return the marksInScience
	 */
	public double getMarksInScience() {
		return marksInScience;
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

	public final double calculateTotalMarks() { // restrict overriding
		double totalMarks = marksInEnglish + marksInMaths + marksInScience;
		return totalMarks;
		// System.out.println("The Total marks :" + totalMarks);
	}

	public final double calculatePercentage() {
		double calculatepercentage = totalMarks / 3;
		return calculatepercentage;
		// System.out.println("calculatepercentage :" + calculatepercentage);
	}

	public final String calculateGrade() {
		String grade;
		if (calculatepercentage == 0) {
			System.err.println("Error!!! Please check the entered marks for all subjects");
		}
		grade = GradePolicy.calculateGrade(calculatepercentage);
		return grade;
	}

	/**
	 * @return
	 * @see java.lang.String#getBytes()
	 */
	public static int getStudentCount() {
		return studentcount;
	}

	public boolean updateStudentInformation(String contactnumber, boolean update) {
		System.out.println("Requesting for updating contact number");
		boolean parentapprovalstatus = parentApproval();
		if (parentapprovalstatus) {
			if (super.updateInformation(contactnumber, true)) {
				System.out.println("Notifying to the parent");
				return true;
			} else {
				System.err.println("Parent not yet approved");
				return false;
			}
		}
		return false;
	}

	public boolean updateStudentInformation(String address) {
		System.out.println("Requesting for updating addresss");
		// boolean parentapprovalstatus = parentApproval();
		if (super.updateInformation(address)) {
			System.out.println("Notifying to the parent");
			return true;
		} else {
			System.err.println("Parent not yet approved");
			return false;
		}
	}

	public boolean updateStudentInformation() {
		System.out.println("Requesting for updating contact number & addresss");
		boolean parentapprovalstatus = parentApproval();
		if (parentapprovalstatus) {
			if (super.updateInformation(address, contactnumber)) {
				System.out.println("Notifying to the parent");
				return true;
			} else {
				System.err.println("Parent not yet approved");
				return false;
			}
		}
		return false;
	}

	public boolean parentApproval() {
		return true; // dummy
	}

	public void displayStudentInformation() {
		System.out.println("-----------------Student Information-----------------");
		System.out.println("Roll Number " + rollnumber);
		System.out.println("Name " + name);
		System.out.println("Age " + age);
		System.out.println("Address " + address);
		System.out.println("Contact Number " + contactnumber);
		System.out.println("English Marks " + marksInEnglish);
		System.out.println("Maths Marks " + marksInMaths);
		System.out.println("Science Marks " + marksInScience);
		System.out.println("Total Marks " + totalMarks);
		System.out.println("Percentage " + calculatepercentage);
		System.out.println("Grade " + grade);
		System.out.println("------------------------------------------------------");

	}

	public static class StudentBuilder {
		// Mandatory Fields
		private String name;
		private int age;
		private String address;
		private String contactnumber;

		// Optional Fields
		private int rollnumber;
		private double marksInEnglish;
		private double marksInMaths;
		private double marksInScience;

		public StudentBuilder(String name, int age, String address, String contactnumber) {
			if (validateAge(age) && validateAddress(address) && validateContactMumber(contactnumber))
			{
				this.name = name;
				this.age = age;
				this.address = address;
				this.contactnumber = contactnumber;
			}		
		}

		/**
		 * @param rollnumber the rollnumber to set
		 */
		public StudentBuilder setRollnumber(int rollnumber) {
			if(validateRollNumber(rollnumber))
				this.rollnumber = rollnumber;
			return this;
		}

		/**
		 * @param marksInEnglish the marksInEnglish to set
		 */
		public StudentBuilder setMarksInEnglish(double marksInEnglish) {
			if(validateMarks(marksInEnglish))
				this.marksInEnglish = marksInEnglish;
			return this;
		}

		/**
		 * @param marksInMaths the marksInMaths to set
		 */
		public StudentBuilder setMarksInMaths(double marksInMaths) {
			if(validateMarks(marksInMaths))
				this.marksInMaths = marksInMaths;
			return this;
		}

		/**
		 * @param marksInScience the marksInScience to set
		 */
		public StudentBuilder setMarksInScience(double marksInScience) {
			if(validateMarks(marksInScience))
				this.marksInScience = marksInScience;
			return this;
		}

		public Student build() {
			Student s1 = new Student(this);
			return s1;
		}

		private boolean validateAddress(String Address) {
			if (Address.isEmpty()) {
				System.err.println("Error!!! Please check the entered the address");
				return false;
			} else {
				return true;
			}
		}

		private boolean validateContactMumber(String contactnumber) {
			if (!contactnumber.isEmpty() && contactnumber.matches("\\d{10}")) {
				return true;
			} else {
				System.err.println("Error!!! Please check the entered the contact number");
				return false;
			}
		}

		private boolean validateAge(int age) {
			if (age < 1 || age > 50) {
				System.err.println("Error!!! Please check the entered age");
				return false;
			} else {
				return true;
			}
		}

		private boolean validateRollNumber(int rollnumber) {
			if (rollnumber >= 100 || rollnumber < 1) {
				System.err.println("Error!!! Please check the roll number");
				return false;
			} else {
				return true;
			}
		}

		private boolean validateMarks(double marksInEnglish) {
			if (marksInEnglish > 100 || marksInEnglish < 0) {
				System.err.println("Error!!! Please check the entered the marks");
				return false;
			} else {
				return true;
			}
		}
	}

}
