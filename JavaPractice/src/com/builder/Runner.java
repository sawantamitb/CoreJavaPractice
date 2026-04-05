package com.builder;

public class Runner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// cant be create it outside the private class object
		//Emp e1 = new Emp("Amit", 10, 5000);
		//System.out.println(e1.toString());
		
		Emp e2= new Emp.Builder().name("Deepak").salary(35000.00).empId(100).build();
		System.out.println(e2.toString());
	}

}
