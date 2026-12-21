package org.tnsif.cg.c2tc.array;

public class ArrayDemo1 {

	public static void main(String[] args) {
	//	int nums[] = { 5, 6, 7, 8 };// static initialization
	//	System.out.println(nums[2]);
	//	nums[2] = 9;// update the value
	//	System.out.println(nums[2]);	}

	//	int nums[]=new int[4];
		//nums[0]=2;
		//nums[1]=10;
		//nums[2]=20;
		//nums[3]=50;
	//	System.out.println(nums[0]);
		//System.out.println(nums[1]);
		//System.out.println(nums[2]);
		// System.out.println(nums[3]);
		
		//using for loop
		int nums[]=new int[4];
		nums[0]=2;
		nums[1]=10;
		nums[2]=20;
		nums[3]=50;
		for(int i=0;i<=3;i++) {
			System.out.println(nums[i]);
		}
}

}