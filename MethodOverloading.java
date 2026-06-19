class MethodOverloading {

    // Method with one parameter
    void add(int a) {
        System.out.println(a + 10);
    }

    // Method with two parameters
    void add(int a, int b) {
        System.out.println(a + b);
    }

    // Method with different data types
    void add(double a, double b) {
        System.out.println(a + b);
    }

    public static void main(String[] args) {
        MethodOverloading obj = new MethodOverloading();

        obj.add(5);
        obj.add(10, 20);
        obj.add(2.5, 3.5);
    }
}