package org.tnsif.cg.c2tc.oops;


class BankAccount{//parent Class
	double balance=100000;
	void deposit(double amount) {
		if(amount>0) {
			balance=balance+amount;
			System.out.println("Amount deposited:" + amount);
			System.out.println("Balance:" + balance);
		}
		else {
			System.out.println("Invalid deposit amount");
		}
	}
	void withdraw(double amount) {
		if(amount>0 && amount<=balance) {
			balance=balance-amount;
			System.out.println("Amount withdraw:" + amount);
			System.out.println("Balance after withdraw:" + balance);
		}
		
		
	}
}
//Child class
class SavingsAccount extends BankAccount  
{ 
	void CalculateInterest()
	{
		double rate=5.0;
		double interest=balance*rate/100;
		balance=balance+interest;
		System.out.println("Interest: " +interest);
		System.out.println("Total Balance: " + balance);
	}
}

public class SingleLevelInheritanceDemo {

	public static void main(String[] args) {
		//We need to  create a child class object because it call two classes
		SavingsAccount obj= new SavingsAccount();
		//Bank Account Methods called
		obj.deposit(3000);
		obj.withdraw(2000);
		obj.CalculateInterest();
		
		
	}

}
