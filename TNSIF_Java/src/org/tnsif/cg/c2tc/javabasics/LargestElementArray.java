package org.tnsif.cg.c2tc.javabasics;

public class LargestElementArray {

	public static void main(String[] args) {
int arr[]= {10,20,80,50,15};
int largest=arr[0];
for(int i=1;i<arr.length;i++) {
	if(arr[i]>largest) {
		largest=arr[i];
	}
}
System.out.println("The largest element:" + largest);
	}

}
