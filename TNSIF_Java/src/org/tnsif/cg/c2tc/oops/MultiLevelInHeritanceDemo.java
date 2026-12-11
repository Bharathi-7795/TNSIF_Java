package org.tnsif.cg.c2tc.oops;
//Super class
class BankAccount1 {
	double balance = 80000;

	void checkBalance() {
		System.out.println("Balance: " + balance);
	}

}
//sub class1
class LoanAmount extends BankAccount1 {// sub class
	double calculateInterest(double loanAmount, double rate) {
		return loanAmount * rate / 100;
	}
}
//sub class2

class HomeLoanAccount extends LoanAmount {
	void calculateTotal(double loanAmount, double interest) {
		double total = loanAmount + interest;
		System.out.println("Loan Amount: " + loanAmount);
		System.out.println("Interest: " + interest);
		System.out.println("Total Amount : " + total);
	}
}

public class MultiLevelInHeritanceDemo {

	public static void main(String[] args) {
		HomeLoanAccount obj = new HomeLoanAccount();
		obj.checkBalance();
		double interest = obj.calculateInterest(100000, 4);
		obj.calculateTotal(100000, interest);

	}

}
