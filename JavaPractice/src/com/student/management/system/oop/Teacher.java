package com.student.management.system.oop;

public final class Teacher extends Person {

	private String EMP_ID;
	private String professionaldetail;
	private String subject;
	private int experience;
	private double salary;

	final private static double BASE_SALARY = 30000;
	final private static double BONUS = 2000;
	private static int teachercount;
	static
	{
		teachercount=0;
	}
	

	public Teacher(String name, int age, String contactnumber, String address, String EMP_ID, String professionaldetail, String subject, int experience) {
		super(name, age, contactnumber, address);
		if (validateAge(age) && validateAddress(address) && validateContactMumber(contactnumber) && validateEmpID(EMP_ID)
				&& validateExperience(experience)) {
			this.EMP_ID = EMP_ID;
			this.professionaldetail = professionaldetail;
			this.subject = subject;
			this.experience = experience;
			calculateSalary();
			teachercount++;
		}		
	}

	
	
	/**
	 * @param 
	 * @return total count
	 * @see 
	 */
	public static int getTeacherCount() {
		return teachercount;
	}

	/**
	 * @return the empID
	 */
	public String getEmpID() {
		return EMP_ID;
	}

	
	
	/**
	 * @return the professionaldetail
	 */
	public String getProfessionaldetail() {
		return professionaldetail;
	}

	/**
	 * @param professionaldetail the professionaldetail to set
	 */
	public void setProfessionaldetail(String professionaldetail) {
		this.professionaldetail = professionaldetail;
	}

	/**
	 * @return the subject
	 */
	public String getSubject() {
		return subject;
	}

	/**
	 * @param subject the subject to set
	 */
	public void setSubject(String subject) {
		this.subject = subject;
	}

	/**
	 * @return the experience
	 */
	public int getExperience() {
		return experience;
	}

	/**
	 * @param experience the experience to set
	 */
	public void setExperience(int experience) {
		this.experience = experience;
	}

	/**
	 * @return the salary
	 */
	public double getSalary() {
		return salary;
	}

	/**
	 * @param salary the salary to set
	 */
	public void setSalary(double salary) {
		this.salary = salary;
	}

	/**
	 * @return the basesalary
	 */
	public static double getBasesalary() {
		return BASE_SALARY;
	}

	/**
	 * @return the bonus
	 */
	public static double getBonus() {
		return BONUS;
	}

	public final boolean validateEmpID(String empID) {
		if (!empID.isEmpty() && empID.matches("T{1}\\d{3}")) {
			return true;
		} else {
			System.err.println("Error!!! Please check the entered the emp ID");
			return false;
		}
	}

	public boolean validateExperience(int experience) {
		if (experience > 0 && experience < 35) {
			return true;
		} else {
			System.err.println("Error!!! Please check the entered the years of experience");
			return false;
		}
	}

	protected final void calculateSalary() { // restected for method overriding
		salary = BASE_SALARY + experience * BONUS;
	}
	
	public boolean updateTeacherInformation() {
		System.out.println("Requesting for updating contact number & addresss");
		boolean hrapprovalstatus = getHRApproval();
		if (hrapprovalstatus) {
			if (super.updateInformation(address, contactnumber)) {
				System.out.println("Notifying to the HR");
				return true;
			} else {
				System.err.println("HR not yet approved");
				return false;
			}
		}
		return false;
	}

	public boolean getHRApproval() {
		return true; // dummy
	}

	public void displayPersonInformation() {
		System.out.println("-----------------Teacher Information-----------------\n");
		System.out.println("Emp ID " + EMP_ID);
		System.out.println("Name " + name);
		System.out.println("Age " + age);
		System.out.println("Address " + address);
		System.out.println("Contact Number " + contactnumber);
		System.out.println("Professional " + professionaldetail);
		System.out.println("Subject " + subject);
		System.out.println("Years of experience " + experience);
		System.out.println("Salary " + salary);
		System.out.println("------------------------------------------------------");

	}
	
	


}
