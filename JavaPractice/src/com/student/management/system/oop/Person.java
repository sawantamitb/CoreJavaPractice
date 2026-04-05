package com.student.management.system.oop;

public abstract class Person {

	protected String name;
	protected int age;
	protected String contactnumber;
	protected String address;
	private static int personcount;
	static
	{
		personcount=0;
	}

	public Person(String name, int age, String contactnumber, String address) {
		super();
		if (validateAddress(address) && validateContactMumber(contactnumber)) {
			this.name = name;
			this.age = age;
			this.contactnumber = contactnumber;
			this.address = address;
			personcount++;
		}
	}
	
	/**
	 * @param 
	 * @return total count
	 * @see 
	 */
	public static int getPersonCount() {
		return personcount;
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
	 * @return the contactnumber
	 */
	public String getContactnumber() {
		return contactnumber;
	}

	/**
	 * @param contactnumber the contactnumber to set
	 */
	public void setContactnumber(String contactnumber) {
		if (validateContactMumber(contactnumber)) {
			this.contactnumber = contactnumber;
			}
	}

	/**
	 * @return the address
	 */
	public String getAddress() {
		return address;
	}

	/**
	 * @param address the address to set
	 */
	public void setAddress(String address) {
		if (validateAddress(address)) {
			this.address = address;
		}
	}

	public boolean validateAddress(String Address) {
		if (Address.isEmpty()) {
			System.err.println("Error!!! Please check the entered the address");
			return false;
		} else {
			return true;
		}
	}

	public boolean validateContactMumber(String contactnumber) {
		if (!contactnumber.isEmpty() && contactnumber.matches("\\d{10}")) {
			return true;
		} else {
			System.err.println("Error!!! Please check the entered the contact number");
			return false;
		}
	}

	public boolean validateAge(int age) {
		if (age < 1 || age > 50) {
			System.err.println("Error!!! Please check the entered age");
			return false;
		} else {
			return true;
		}
	}
	protected boolean updateInformation(String adderess) 
	{		
		if(validateAddress(adderess))
		{
			this.address=adderess;	
			System.out.println("Updated address");
			return true;
		}
		else
		{
			return false;
		}	
	}
	protected boolean updateInformation(String contactnumber,boolean update) 
	{		
		if(validateContactMumber(contactnumber))
		{
			this.contactnumber=contactnumber;
			System.out.println("Updated contant number");
			return true;
		}
		else
		{
			return false;
		}	
	}

	protected boolean updateInformation(String adderess, String contactnumber) 
	{		
		if(validateAddress(adderess) && validateContactMumber(contactnumber))
		{
			this.address=adderess;
			this.contactnumber=contactnumber;
			return true;
		}
		else
		{
			return false;
		}	
	}
}
