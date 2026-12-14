package org.tnsif.cg.c2tc.oops;

class Employee{
	String name;
	int id;
	double salary;
	void display()
	{
		System.out.println("EmployeeName" +name);
		System.out.println("EmployeeID" +id);
		System.out.println("EmployeeSalary" +salary);
	}
}



public class BeforeEncapsulation {

	public static void main(String[] args) {
      Employee emp=new Employee();
      emp.name="Bharathi";
      emp.id=149;
      emp.salary=50000;
      emp.display();
      
      
	}

}
