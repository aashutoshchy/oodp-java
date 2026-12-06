package Week2;

class Animal {
    Animal() {
        System.out.println("Animal created");
    }
}

class Dog extends Animal {
    Dog() {
        super();
        System.out.println("Dog created");
    }
}

public class Five {
    public static void main(String[] args) {
        Dog d = new Dog();
    }
}