import java.util.Scanner;

public class Calculator2 {
    //add
    int add(int a,int b){
        return a+b;
    }
    
    double add(double a, double b){
        return a+b;
    }
    //subtract
    int subtract(int a,int b){
        return a-b;
    }
    
    double subtract(double a, double b){
        return a-b;
    }
    //multiply
    int multiply(int a,int b){
        return a*b;
    }
    
    double multiply(double a, double b){
        return a*b;
    }
    //divide
    int divide(int a,int b){
        return a/b;
    }
    
    double divide(double a, double b){
        return a/b;
    public static void main(String[] args) {
        Calculator2 cal=new Calculator2();
        Scanner sc=new Scanner(System.in);
        double n1=sc.nextDouble();
        double n2=sc.nextDouble();
        System.out.println("Add int:"+ cal.add(n1,n2));
        System.out.println("Add double:"+ cal.add(n1,n2));
        System.out.println("Subtract int:"+ cal.subtract(n1,n2));
        System.out.println("Subtract double:"+ cal.subtract(n1,n2));
        System.out.println("Multiply int:"+ cal.multiply(n1,n2));
        System.out.println("Multiply double:"+ cal.multiply(n1,n2));
        System.out.println("Divide int:"+ cal.divide(n1,n2));
        System.out.println("Divide double"+ cal.divide(n1,n2));
        sc.close();
    }
}
}