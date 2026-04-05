package com.oops.inheritance;

public class Child2 extends Parent {
	private int z;

	public Child2(int x, int y, int z) {
		super(x, y);
		this.z=z;
		// TODO Auto-generated constructor stub
	}

	/**
	 * @return the z
	 */
	public int getZ() {
		return z;
	}

	/**
	 * @param z the z to set
	 */
	public void setZ(int z) {
		this.z = z;
	}

	@Override
	public String toString() {
		return "Child2 [z=" + z + ", toString()=" + super.toString() + "]";
	}
	
	public int add(int x, int y, int z)
	{
		super.x=x;
		super.y=y;
		this.z=z;		
		return x+y+z;
	}

}
