import java.util.Scanner;

public class InputExample {
   public InputExample() {
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      System.out.print("Enter your name: ");
      String var2 = var1.nextLine();
      System.out.print("Enter your age: ");
      int var3 = var1.nextInt();
      System.out.print("Enter your height: ");
      double var4 = var1.nextDouble();
      System.out.println("------ OUTPUT ------");
      System.out.println("Name: " + var2);
      System.out.println("Age: " + var3);
      System.out.println("Height: " + var4);
      var1.close();
   }
}