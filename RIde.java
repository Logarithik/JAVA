class car {
    void price() {
        System.out.println("1000000");
    }
}

class bmw extends car {
    @Override
    void price() {
        System.out.println("2000000");
    }
}

public class RIde {
    public static void main(String[] args) {

        bmw d = new bmw();
        d.price();

        car c = new car();
        c.price();
    }
}