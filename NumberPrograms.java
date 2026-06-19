import java.util.Scanner;

public class NumberPrograms {

    // 1. Neon Number
    static void checkNeon(int n) {
        int square = n * n;
        int sum = 0;

        while (square > 0) {
            sum += square % 10;
            square /= 10;
        }

        if (sum == n) {
            System.out.println(n + " is a Neon Number");
        } else {
            System.out.println(n + " is NOT a Neon Number");
        }
    }

    // 2. Maximum of three numbers
    static int maxOfThree(int a, int b, int c) {
        int max = a;

        if (b > max)
            max = b;
        if (c > max)
            max = c;

        return max;
    }

    // 3. Positive / Negative / Zero
    static void checkNumber(int n) {
        if (n > 0)
            System.out.println("Positive number");
        else if (n < 0)
            System.out.println("Negative number");
        else
            System.out.println("Zero");
    }

    // Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Neon number
        System.out.print("Enter a number for Neon check: ");
        int neon = sc.nextInt();
        checkNeon(neon);

        // Maximum of three numbers
        System.out.print("\nEnter three numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        System.out.println("Maximum number is: " + maxOfThree(a, b, c));

        // Positive / Negative / Zero
        System.out.print("\nEnter a number to check nature: ");
        int num = sc.nextInt();
        checkNumber(num);

        sc.close();
    }
}