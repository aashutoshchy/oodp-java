package Week2_Tutorial;

class Person {
	String name;
	int age;
	
	void displayInfo() {
		System.out.print("Name is: " + name);
		System.out.print("Age is: " + age);
	}
}

class Employee extends Person {
	int employeeId;
}


class GrandParent {
	void displayParent() {
		System.out.print("\nI am Grand Parent.");
	}
}

class Parent extends GrandParent {
	void displayGrant() {
		System.out.print("\nI am Parent");
	}
}

class Child extends Parent {
	void displayChild() {
		System.out.print("\nI am Child");
	}
}

// Task 5
class Animal {
	String name, color;
	double weight;
	int age;
	
	void displayInfo() {
		System.out.print("\nName: " + name);
		System.out.print("\nAge: " + age);
		System.out.print("\nColor: " + weight);
		System.out.print("\nWeight: " + color);
	}
}

class Dog extends Animal{
	String breed;
	boolean isIndoor;
	
	void displayInfo() {
		super.displayInfo();
//		System.out.print
	}
}

class Cat extends Animal{
	double height;
}

public class Inheritance {
	public static void main(String[] args) {
		
		// Task 3
		Employee em1 = new Employee();
		em1.employeeId = 101;
//		System.out.print(em1.employeeId);
		
		// Task 4
//		Child child1 = new Child();
//		child1.displayChild();
//		
//		child1.displayParent();
//		
//		child1.displayGrant();
		
		// Task 5
		Dog kukur = new Dog();
		kukur.name = "Sanjay";
		kukur.age = 21;
		kukur.breed = "German Shephard";
		kukur.color = "White";
		kukur.displayInfo();
		
	}
}
