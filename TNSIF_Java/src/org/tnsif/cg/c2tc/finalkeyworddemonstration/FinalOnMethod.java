package org.tnsif.cg.c2tc.finalkeyworddemonstration;

class Bank1 {
	final void showRules() {
		System.out.println("Rule : Minimum balance RS.1000 ");
	}

	void interest() {
		System.out.println("Bank Interest : 4% ");
	}
}

class SavingsAccount extends Bank1 {

	void interest() {
		System.out.println("Saving Interest : 6% ");
	}
}
//void showRules(){//can't override
//}
public class FinalOnMethod {

	public static void main(String[] args) {

		SavingsAccount savings = new SavingsAccount();
		savings.showRules();
		savings.interest();
	}

}
