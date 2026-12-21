package org.tnsif.cg.c2tc.multipleinheritance;


interface BankAccount
{
	default void transactionDetails()
	{
		System.out.println("Bank Account Details");
	}
}
interface UPIPayment
{
	default void transactionDetails()
	{
		System.out.println("UPI Payment Details");
	}
}
class PhonePay implements BankAccount,UPIPayment
{

	@Override
	public void transactionDetails() {
		System.out.println("PhonePay Transaction Details");
		
		BankAccount.super.transactionDetails();
		UPIPayment.super.transactionDetails();
	}
	
}

public class MultipleInterfaceDemo2 {

	public static void main(String[] args) {
		PhonePay pay=new PhonePay();
		pay.transactionDetails();

	}

}
