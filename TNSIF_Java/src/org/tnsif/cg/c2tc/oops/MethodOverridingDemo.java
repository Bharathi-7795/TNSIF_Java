package org.tnsif.cg.c2tc.oops;

class Bank3// parent class
{
	void getLoanInterestRate() {
		System.out.println("General bank interest rate");
	}
}

//subclass
class SBI1 extends Bank3 {
	void getLoanInterestRate() {
		System.out.println("SBI interest rate:7%");
	}
}
//sub class
class HDFC1 extends Bank3 {
	void getLoanInterestRate() {
		System.out.println("HDFC Interest rate:7.6%");
	}
}
//these two overriding the implementation
public class MethodOverridingDemo {

	public static void main(String[] args) {
		SBI1 sbi = new SBI1();
		sbi.getLoanInterestRate();
		HDFC1 hdfc = new HDFC1();
		hdfc.getLoanInterestRate();
	}

}
