package com.operators;

public class UnaryOperators {
	public static void main(String arg[])
	{
		int a;
		a=+5;
		int b;
		b=-a;
		System.out.println("a "+a);
		System.out.println("b "+b);
		
		// Pre increment
		int c,d;
		c=++a;
		d=--a;
		System.out.println("Pre increment decreement");
		System.out.println("c "+c);
		System.out.println("d "+d);
		System.out.println("a "+a);
		
		// Post increment
		int e,f;
		e=b++;
		f=b--;
		System.out.println("Post increment decreement");
		System.out.println("e "+e);
		System.out.println("f "+f);
		System.out.println("b "+b);
		
		boolean isPass= false;
		isPass= !isPass;
		System.out.println("Boolean Result "+isPass);
		
		
		}

}
