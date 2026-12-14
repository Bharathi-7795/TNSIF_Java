package org.tnsif.cg.c2tc.oops;

class Employee1 {
	// Generate setter and getter by right clicking the variables
	private String name;
	private int employeid;
	private double salary;

	// Rearrange the set and get
	public void setName(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public void setEmployeid(int employeid) {
		this.employeid = employeid;
	}

	public int getEmployeid() {
		return employeid;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public double getSalary() {
		return salary;
	}

}

public class UsingEncapsulation {
	public static void main(String[] args) {
		Employee1 emp = new Employee1();
		emp.setName("Bharathi N D");
		emp.setEmployeid(149);
		emp.setSalary(50000);
		System.out.println("Employeeid:" + emp.getEmployeid());
		System.out.println("EmployeeName:" + emp.getName());
		System.out.println("EmployeeSalary:" + emp.getSalary());

	}

}
