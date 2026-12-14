package org.tnsif.cg.c2tc.javabasics;

public class Factorial {

	public static void main(String[] args) {
        int num=5;
        int factorial=1;
        for(int i=1;i<=num;i++) {
        	factorial=factorial*i;
        }
        System.out.println("Factorial Number:"+factorial);
	}

}
