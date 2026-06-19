class DisplayDemo2 {

    void display(int a) {
        System.out.println("Integer value: " + a);
    }

    void display(String s) {
        System.out.println("String value: " + s);
    }
}

class MaxDemo2 {

    int max(int a, int b) {
        return (a > b) ? a : b;
    }

    float max(float a, float b) {
        return (a > b) ? a : b;
    }
}

class Vehicle2 {

    void start() {
        System.out.println("Vehicle is starting");
    }
}

class Bike2 extends Vehicle2 {

    void start() {
        super.start();   // Calling parent class method
        System.out.println("Bike is starting");
    }
}

class Animal2 {

    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog2 extends Animal2 {

    void sound() {
        System.out.println("Dog barks");
    }
}

public class Polymorphism {
    public static void main(String[] args) {
        DisplayDemo2 obj = new DisplayDemo2();
        obj.display(10);
        obj.display("Hello Java");

        MaxDemo2 obj2 = new MaxDemo2();
        System.out.println("Max of integers: " + obj2.max(10, 20));
        System.out.println("Max of floats: " + obj2.max(10.5f, 20.3f));

        Bike2 b = new Bike2();
        b.start();

        Animal2 obj3 = new Dog2();  // ParentReference object = new ChildObject;
        obj3.sound();
    }
}
