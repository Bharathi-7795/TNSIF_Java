package org.tnsif.cg.c2tc.exceptionhandling;

public class StringIndexOutOfBoundException {

	public static void main(String[] args) {
		String str="Hello";//5 char ,start=0,end=4
		try {
		char ch=str.charAt(5);
		System.out.println(ch);
		}
		catch(Exception e) {
			System.out.println(e);
		}
	}

}
