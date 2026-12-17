package org.tnsif.cg.c2tc.statickeyworddemonstration;
class BillUtil{
	static double  calculateGST(double amount,double gstPercent) {
		return amount*gstPercent/100;
	}
	static double getTotal(double amount,double gstPercent) {
		return amount+calculateGST(amount,gstPercent);
	}
}
public class StaticOnMethod {

	public static void main(String[] args) {
		//No object is created.call with the classname
		System.out.println("Item 1 GST:" + BillUtil.calculateGST(1000,18));
		System.out.println("Item 1 Total:" + BillUtil.getTotal(1000,18));
		
		System.out.println("Item 2 GST:" + BillUtil.calculateGST(100,18));
		System.out.println("Item 2 Total:" + BillUtil.getTotal(100,18));
	} 

}
