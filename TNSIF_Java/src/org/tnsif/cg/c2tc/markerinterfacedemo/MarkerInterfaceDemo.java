package org.tnsif.cg.c2tc.markerinterfacedemo;

public class MarkerInterfaceDemo {

	public static void main(String[] args) {
		Registration s1=new Student(101,"Bharathi",12000,"Python");
		Registration s2=new Student(102,"Megha",30000,"Java");
		
		if(s1 instanceof Registration) {
			System.out.println("Student is Registred");
		}
		else
		{
			System.out.println("Student is not Registered");
		}

	}

}