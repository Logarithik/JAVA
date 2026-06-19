class VariablesAndPattern {

    int instanceVar = 10;

    static int staticVar = 20;

    void showVariables() {
        int localVar = 30;

        System.out.println("Instance Variable: " + instanceVar);
        System.out.println("Static Variable: " + staticVar);
        System.out.println("Local Variable: " + localVar);
    }

    public static void main(String[] args) {

        VariablesAndPattern obj = new VariablesAndPattern();


        obj.showVariables();

        System.out.println("\nPattern:");
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}