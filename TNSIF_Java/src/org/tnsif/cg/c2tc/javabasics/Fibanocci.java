package org.tnsif.cg.c2tc.javabasics;

public class Fibanocci {

	public static void main(String[] args) {
		int a=0,b=1;
		for(int i=0;i<=5;i++) {
			System.out.println(a+ " ");
			int c=a+b;
			a=b;
			b=c;
		}
	}

}
