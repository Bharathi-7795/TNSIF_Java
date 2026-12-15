package org.tnsif.cg.c2tc.userdefinedinputs;

import java.util.Scanner;

public class ScannerCharDemo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String:");
		char ch = sc.next().charAt(3);
		System.out.println("The first character of the string : " + ch);
		sc.close();

	}

}
