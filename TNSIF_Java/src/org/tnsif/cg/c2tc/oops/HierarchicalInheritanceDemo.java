package org.tnsif.cg.c2tc.oops;

class BankAccount2// Parent class
{
	double balance = 20000;

	void deposit(double amount) {
		if (amount > 0) {
			balance = balance + amount;
			System.out.println("Deposit successfully");
		} else {
			System.out.println("Invalid amount");
		}
	}
}

class SavingAccount extends BankAccount2 //subclass
{
	void calculateInterest() {
		double interest = balance * 5 / 100;
		System.out.println("Interest: " +interest);
	}
}

class CurrentAccount extends BankAccount2 //subclass
{

	void withdraw(double amount) {
		double overdraftLimit = 10000;
		if (amount <= balance + overdraftLimit) {
			balance = balance - amount;
			System.out.println("Withdraw Successful");
			System.out.println("Balance:" + balance);
		} else {
			System.out.println("Overdraft Limit Exceeded");
		}
	}
}

public class HierarchicalInheritanceDemo {
//we need to create a two object here because there is no connectivity between them
	public static void main(String[] args) {
		SavingAccount savings=new SavingAccount();
		savings.deposit(10000);
		savings.calculateInterest();
	    CurrentAccount current=new CurrentAccount();
	    current.deposit(20000);
	    current.withdraw(200);
	   
		
	}

}
