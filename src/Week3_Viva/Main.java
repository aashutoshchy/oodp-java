package Week3_Viva;

/*
class Animal {
	void bark() {
		System.out.print("Animal Barks");
	}
}

class Dog extends Animal {
	void bark() {
		System.out.print("Dogs barks Bhaw Bhaw!!!");
	}
}

public class Main {
	public static void main(String[] args)  {
		Dog d1 = new Dog();
		d1.bark();
	}
}
*/

class Sum {
	int num1, num2, num3;
	
	void add(int num1, int num2) {
		int sum = num1+ num2;
		System.out.println("Sum is: " + sum);
	}
	
	void add(int num1, int num2, int num3) {
		int sum = num1+ num2 + num3;
		System.out.println("Sum is: " + sum);
	}
}

public class Main {
	public static void main(String[] args) {
		Sum s1 = new Sum();
		s1.add(1, 2);
		s1.add(1, 2, 3);
	}
}

