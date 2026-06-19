// SCANNE RPROGROM
/*
 * import java.util.Scanner;
 * 
 * class Mycode {
 * public static void main(String[] args) {
 * 
 * Scanner sc = new Scanner(System.in);
 * System.out.print("Enter your name : ");
 * String name = sc.nextLine();
 * System.out.print("Enter your age : ");
 * int age = sc.nextInt();
 * System.out.println("Your name is " + name);
 * System.out.println("Your age is " + age);
 * }
 * 
 * }
 */
// operators in java
/*
 * import java.util.Scanner;
 * 
 * public class Mycode {
 * 
 * public static void main(String[] args) {
 * Scanner sc = new Scanner(System.in);
 * System.out.print("Enter first number: ");
 * int num1 = sc.nextInt();
 * System.out.print("Enter your second number: ");
 * int num2 = sc.nextInt();
 * int add = num1 + num2;
 * System.out.println("The addition is: " + add);
 * }
 * }
 */
// even odd program

/*
 * import java.util.Scanner;
 * 
 * public class Mycode {
 * public static void main(String[] args) {
 * Scanner scan = new Scanner(System.in);
 * System.out.print("Enter a number: ");
 * int number = scan.nextInt();
 * if (number % 2 == 0) {
 * System.out.println(number + " is an even number.");
 * } else {
 * System.out.println(number + " is an odd number.");
 * }
 * }
 * }
 */
// greatest number program
/*
 * import java.util.Scanner;
 * 
 * public class Mycode {
 * public static void main(String[] args) {
 * Scanner scan = new Scanner(System.in);
 * System.out.print("Enter num1: ");
 * int num1 = scan.nextInt();
 * System.out.print("Enter num2: ");
 * int num2 = scan.nextInt();
 * System.out.print("Enter num3: ");
 * double num3 = scan.nextInt();
 * if (num1 > num2 && num1 > num3) {
 * System.out.println(num1 + " Num1 is the greatest number.");
 * } else if (num2 > num1 && num2 > num3) {
 * System.out.println(num2 + " Num2 is the greatest number.");
 * } else {
 * System.out.println(num3 + " Num3 is the greatest number.");
 * }
 * }
 * }
 */
// findgrade program
/*
 * import java.util.Scanner;
 * 
 * public class Mycode {
 * public static void main(String[] args) {
 * Scanner scan = new Scanner(System.in);
 * System.out.print("Enter your marks: ");
 * int marks = scan.nextInt();
 * if (marks >= 90) {
 * System.out.println("Your grade is A+");
 * } else if (marks >= 80) {
 * System.out.println("Your grade is A");
 * } else if (marks >= 70) {
 * System.out.println("Your grade is B+");
 * } else if (marks >= 60) {
 * System.out.println("Your grade is B");
 * } else if (marks >= 50) {
 * System.out.println("Your grade is C");
 * } else {
 * System.out.println("You are fail");
 * }
 * }
 * }
 */
// switch case programfor month
import java.util.Scanner;

public class Mycode {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter month number (1-12): ");
        int month = scan.nextInt();
        String monthName;
        switch (month){
            case 1:
                monthName = "January";
                break;
            case 2:
                monthName = "February";
                break;
            case 3:
                monthName = "March";
                break;
            case 4:
                monthName = "April";
                break;
            case 5:
                monthName = "May";
                break;
            case 6:
                monthName = "June";
                break;
            case 7:
                monthName = "July";
                break;
            case 8:
                monthName = "August";
                break;
            case 9:
                monthName = "September";
                break;
            case 10:
                monthName = "October";
                break;
            case 11:
                monthName = "November";
                break;
            case 12:
                monthName = "December";
                break;
            default:
                monthName = "Invalid month number";
             
        }
        
        System.out.println("Month: " + monthName);
        scan.close();
        
        
            
    }
}
