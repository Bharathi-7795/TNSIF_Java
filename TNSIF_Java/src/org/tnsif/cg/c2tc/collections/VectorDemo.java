package org.tnsif.cg.c2tc.collections;

import java.util.Vector;

public class VectorDemo {
//Vector:
	public static void main(String[] args) throws InterruptedException {
		Vector<String> users = new Vector<>();
		users.add("Bharathi");
		users.add("Megha");
		users.add("Kavana");
		users.add("Kumar");

		Thread t1 = new Thread(() -> {
			System.out.println("Thread 1 reading : " + users.get(0));
		});

		Thread t2 = new Thread(() -> {
			users.set(1, "Abhishek");
			System.out.println("Thread 2 updated user");
		});

		Thread t3 = new Thread(() -> {
			System.out.println("Thread 3 checking : " + users.contains("Kumar"));
		});
		t1.start();
		t2.start();
		t3.start();

		t1.join();
		t2.join();
		t3.join();
		
		System.out.println("Final Vector: " + users);
	}

}
