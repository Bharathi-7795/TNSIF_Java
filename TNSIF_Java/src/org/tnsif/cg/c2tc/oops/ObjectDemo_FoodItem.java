package org.tnsif.cg.c2tc.oops;

public class ObjectDemo_FoodItem {
	// variable
	String name;
	double price;
	String category;

	// method to display details
	void displayDetails() {
		System.out.println("Food Name" + name);
		System.out.println("Price" + price);
		System.out.println("Category" + category);
		System.out.println("----------------");
	}

	public static void main(String[] args) {
		// Object Creation
		ObjectDemo_FoodItem item1 = new ObjectDemo_FoodItem();
		item1.name = "Big Burger";
		item1.price = 129.44;
		item1.category = "Fast Food";
		// Method Calling
		item1.displayDetails();
		ObjectDemo_FoodItem item2 = new ObjectDemo_FoodItem();
		item2.name = "Panner Pizza";
		item2.price = 229.44;
		item2.category = "Italian";
		item2.displayDetails();
		ObjectDemo_FoodItem item3 = new ObjectDemo_FoodItem();
		item3.name = "Cold Coffee";
		item3.price = 129.44;
		item3.category = "Beverage";
		item3.displayDetails();

	}

}
