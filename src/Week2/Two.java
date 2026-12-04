package Week2;

class Person{
	String name;
	void displayInfo(String name) {
		System.out.println("Name: " + name);
	}
}

class Employee extends Person{
	String role;
	void displayRole(String role) {
		System.out.println("Emplouee Role is: " + role);
	}
}

class Manager extends Employee {
	String department;
	void displayDepartment(String department) {
		System.out.println("Department: " + department);
	}
}


public class Two {
	public static void main(String[] args) {
		Manager mg = new Manager();
		mg.displayInfo("Ashutosh Chaudhary");
		mg.displayRole("Coder");
		mg.displayDepartment("IT");
	}
}
