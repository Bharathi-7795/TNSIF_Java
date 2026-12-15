package org.tnsif.cg.c2tc.oops;

class Employee5 {
	int employeeid;
	String employeeName;
	String department;
	double salary;
	// Default constructor

	Employee5() {

	}

	// constructor with 2 parameter
	Employee5(int employeeid, String employeeName) {
		this.employeeid = employeeid;
		this.employeeName = employeeName;
	}

	// constructor with 3 parameter
	Employee5(int employeeid, String employeeName, String department) {
		this.employeeid = employeeid;
		this.employeeName = employeeName;
		this.department = department;
	}

	// constructor with 4 parameter
	Employee5(int employeeid, String employeeName, String department, double salary) {
		this.employeeid = employeeid;
		this.employeeName = employeeName;
		this.department = department;
		this.salary = salary;
	}

	void display() {
		System.out.println("EmployeeId:" + employeeid);
		System.out.println("EmployeeName:" + employeeName);
		System.out.println("EmployeeDepartment:" + department);
		System.out.println("EmployeeSalary:" + salary);
		System.out.println("------------------");
	}
}

public class ConstructorOverloadingDemo {

	public static void main(String[] args) {

		Employee5 e1 = new Employee5();//Default Constructor
		e1.display();

		Employee5 e2 = new Employee5(102, "Sinchana");
		e2.display();

		Employee5 e3 = new Employee5(103, "Hemalatha", "Testing");
		e3.display();

		Employee5 e4 = new Employee5(104, "Bharathi N D", "QA", 60000);
		e4.display();

	}

}
