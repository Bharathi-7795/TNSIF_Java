package org.tnsif.cg.c2tc.userdefinedinputs;

import java.util.Scanner;

public class ScannerClassDemo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Name:");
		String studentName = sc.nextLine();
	
		System.out.println("Enter your age:");
		int age = sc.nextInt();
		System.out.println("Name and age:" +studentName+" " + age);
		sc.close();

	}

}
