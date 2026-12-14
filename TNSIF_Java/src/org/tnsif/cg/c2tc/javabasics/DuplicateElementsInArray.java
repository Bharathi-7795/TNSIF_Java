package org.tnsif.cg.c2tc.javabasics;

public class DuplicateElementsInArray {
   public static void main(String[] args) {
	   int arr[]= {10,20,10,30,40,50};
	   System.out.println("Duplicate Elements");
	   for(int i=0;i<arr.length;i++) {
		   for(int j=i+1;j<arr.length;j++) {
			   if(arr[i]==arr[j]) {
				   System.out.println(arr[i]);
				   break;
			   }
		   }
		   }
	   }
}
