package org.tnsif.cg.c2tc.array;
import java.util.Scanner;
public class UserInput2DArray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
			System.out.println("Enter a Number of row");
			int rows=sc.nextInt();
			System.out.println("Enter a number of columns");
			int col=sc.nextInt();
			
			int multidimensionarray[][]=new int[rows][col];
			for(int i=0;i<rows;i++) {
				for(int j=0;j<col;j++) {
					multidimensionarray[i][j]=(i+1)*(j+1);
				}
			}
				for(int i=0;i<rows;i++) {
					for(int j=0;j<col;j++) {
						System.out.print(multidimensionarray[i][j] + "  ");
					}
					System.out.println();
			}
sc.close();
	}

}
