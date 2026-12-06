package Week2;

class Vehicle {
    void start() {
        System.out.println("Vehicle is starting");
    }
}

class Car extends Vehicle {
    @Override
    void start() {
        super.start();
        System.out.println("Car is starting");
    }
}

public class Six {
    public static void main(String[] args) {
        Car c = new Car();
        c.start();
    }
}