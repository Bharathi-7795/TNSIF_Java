package org.tnsif.cg.c2tc.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayListDemo {
//ArrayList: student names
	public static void main(String[] args) {
		List<String> students = new ArrayList<>();
		//adding a value
		students.add("Bharathi");
		students.add("Megha");
		students.add("Hema");
		students.add(1,"Manya");
		System.out.println("List : " + students);
		
	   System.out.println("Index 2 : " +students.get(2));
	   students.set(2, "Dhanush");
	   students.remove(1);
	   System.out.println("Update List : " + students);
	   System.out.println("Has Hema : " +students.contains("Hema"));
	   System.out.println("Size :" +students.size());
	   Collections.sort(students);
	   System.out.println("Sorted List : " +students);
		
	}

}
