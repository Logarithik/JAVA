// Parent class
class Animal {
    void eat() {
        System.out.println("Animal is eating");
    }
}

// Child class
class Dog extends Animal {
    void bark() {
        System.out.println("Dog is barking");
    }
}

// Main class
public class SingleInheritanceExample {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.eat();   // method from parent class
        d.bark();  // method from child class
    }
}
/*
// Parent class
class Vehicle {
    void start() {
        System.out.println("Vehicle is starting");
    }
}

// Child class 1
class Car extends Vehicle {
    void drive() {
        System.out.println("Car is driving");
    }
}

// Child class 2
class Bike extends Vehicle {
    void ride() {
        System.out.println("Bike is riding");
    }
}

// Main class
public class HierarchicalInheritanceExample {
    public static void main(String[] args) {
        Car c = new Car();
        c.start();   // inherited method
        c.drive();

        Bike b = new Bike();
        b.start();   // inherited method
        b.ride();
    }
}
    */