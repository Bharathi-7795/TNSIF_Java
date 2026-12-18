package org.tnsif.cg.c2tc.exceptionhandling;

import java.io.FileNotFoundException;

public class ThrowsDemo {
	void print() {
		System.out.println("Hello World");
	}

	void fileReading() throws FileNotFoundException {//we use throws  While calling method only
		System.out.println("File not found");
	}

	void division() throws ArithmeticException, ClassNotFoundException {
		System.out.println("Can't divide by zero");
	}

	public static void main(String[] args) {
		ThrowsDemo obj = new ThrowsDemo();
		obj.print();
		try {
			obj.fileReading();
		} catch (Exception e) {
			System.out.println(e);
		}
		try {
			obj.division();
		} catch (ArithmeticException e) {
			System.out.println(e);
		} catch (ClassNotFoundException e) {
			System.out.println(e);
		}
	}

}
