package org.tnsif.cg.c2tc.javabasics;

public class StringPalindrome {

	public static void main(String[] args) {
	String str="mom";
	Boolean isPalindrome=true;
	int start=0;
	int end=str.length()-1;
	while(start<end){
		if(str.charAt(start)!=str.charAt(end)) {
			isPalindrome=false;
			break;
		}
		start++;
		end--;
		
	}
	if(isPalindrome) {
		System.out.println("Palindrome String");
	}
	else {
		System.out.println("Not a Palindrome String");
	}
	
	}

}
