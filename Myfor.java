//Multiplication Table

/*import java.util.Scanner;

 public class Myfor {
 public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 System.out.print("Enter a number :");
 int n = sc.nextInt();
 for (int i = 1; i <= 10; i++) {
 System.out.println(i + "*" + n + " =" + n * i);
 }
 sc.close();
 }
 }
 
 // Palindrome

 import java.util.Scanner;

 public class Myfor {
     public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         System.out.print("Enter a number :");
         int n = sc.nextInt();
         int original = n;
         int reversed = 0;
         while (n > 0) {
             int digit = n % 10;
             reversed = reversed * 10 + digit;
             n = n / 10;
         }
         if (original == reversed) {
             System.out.println("Palindrome");
         } else {
             System.out.println("Not a Palindrome");
         }
         sc.close();
     }
 }  */
public class Myfor {
    public static void main(String[] args) {
        int i = 1;
        do {
            System.out.println(i);
            i += 2;
        } while (i <= 100);
    }
}