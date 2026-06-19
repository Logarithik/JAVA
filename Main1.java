public class Main1 {

    // 1️⃣ Student Class
    static class Student {
        String name;
        int age;
        String course;

        // Constructor with name only
        Student(String name) {
            this.name = name;
            this.age = 0;
            this.course = "Not Assigned";
        }

        // Constructor with name and age
        Student(String name, int age) {
            this.name = name;
            this.age = age;
            this.course = "Not Assigned";
        }

        // Constructor with name, age, and course
        Student(String name, int age, String course) {
            this.name = name;
            this.age = age;
            this.course = course;
        }

        void display() {
            System.out.println("Name: " + name);
            System.out.println("Age: " + age);
            System.out.println("Course: " + course);
            System.out.println();
        }
    }

    // 2️⃣ Rectangle Class
    static class Rectangle {
        int length;
        int breadth;

        // Default constructor (1x1)
        Rectangle() {
            length = 1;
            breadth = 1;
        }

        // Constructor with one parameter (square)
        Rectangle(int side) {
            length = side;
            breadth = side;
        }

        // Constructor with two parameters
        Rectangle(int length, int breadth) {
            this.length = length;
            this.breadth = breadth;
        }

        int area() {
            return length * breadth;
        }
    }

    // 3️⃣ BankAccount Class
    static class BankAccount {
        private double balance;

        void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
            }
        }

        void withdraw(double amount) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
            } else {
                System.out.println("Invalid withdrawal");
            }
        }

        double getBalance() {
            return balance;
        }
    }

    // 4️⃣ Employee Class
    static class Employee {
        private double salary;

        void setSalary(double salary) {
            if (salary > 10000) {
                this.salary = salary;
            } else {
                System.out.println("Salary must be greater than 10,000");
            }
        }

        double getSalary() {
            return salary;
        }
    }

    // 🔹 Main Method
    public static void main(String[] args) {

        // Student
        Student s1 = new Student("Arun");
        Student s2 = new Student("Kumar", 20);
        Student s3 = new Student("Priya", 21, "Computer Science");

        s1.display();
        s2.display();
        s3.display();

        // Rectangle
        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle(5);
        Rectangle r3 = new Rectangle(4, 6);

        System.out.println("Area 1: " + r1.area());
        System.out.println("Area 2: " + r2.area());
        System.out.println("Area 3: " + r3.area());

        // BankAccount
        BankAccount acc = new BankAccount();
        acc.deposit(5000);
        acc.withdraw(2000);
        System.out.println("Balance: " + acc.getBalance());

        // Employee
        Employee emp = new Employee();
        emp.setSalary(12000);
        System.out.println("Salary: " + emp.getSalary());
    }
}