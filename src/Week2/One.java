package Week3;

class Vehicle{
	void start() {
		System.out.print("Vehicle Started!!!");
	}
}

class Car extends Vehicle{
	@Override
	void start() {
		System.out.print("Car started!!!");
	}
}

public class One {
	public static void main(String[] args) {
		Car car1 = new Car();
		car1.start();
	}
}
