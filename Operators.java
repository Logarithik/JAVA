import java.util.Scanner;
public class Operators {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        /*
        System.out.print("Enter the num:");
        int a=sc.nextInt();
        System.out.print("Enter the num:");
        int b=sc.nextInt();

        System.out.println("-----Arithmetic Operations-----");
        System.out.println("Addition =" + a+b);
        System.out.println("Subtraction =" + (a-b));
        System.out.println("Multiplication ="+(a*b));
        System.out.println("Division ="+(a/b));
        System.out.println("Modulas ="+(a%b));
        System.out.println("-----Assignment Operations-----");
        System.out.println("+= ="+ (a+=b));
        System.out.println("-= ="+ (a-=b));
        System.out.println("*= ="+ (a*=b));
        System.out.println("/= ="+ (a/=b));
        System.out.println("%= ="+ (a%=b));
        System.out.println("-----Logical Opertions-----");
        System.out.println("AND =" + ((a>b)&&(b>a)));
         System.out.println("OR =" + ((a>b)||(b>a)));
         System.out.println("NOT =" + ((a>b)!=(b>a)));
    }
    
}


        int marks=sc.nextInt();
        System.out.print("Enter your marks:");
        if(marks>90){
        System.out.print("A grade");}
        else if(marks<75 && marks>=55){
            System.out.print("B grade");
        }
        else if(marks>=45 && marks<55){
            System.out.print("C grade");
        }
        else{
            System.out.print("Fail");
        }
    }
    
}
    


System.out.print("Enter the character:");
char ch= sc.next().charAt(0);
 if (ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' ||
            ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U') {
            System.out.println("Vowel");
        } else {
            System.out.println("Not a vowel");
        }

        

    System.out.print("Enter the month(1-12) :")
    int month=sc.nextInt();
    String monthname;
    switch(month){
        case 1:
            month="January";
            break;
        case 2:
            month="February";
            break;
        case 3:
            month="March";
            break;
        case 4:
            month="April";
            break;
        case 5:
            month="May";
            break;
        case 6:
            month="June";
            break;
        case 7:
            month="July";
            break;
        case 8:
            month="August";
            break;
        case 9:
            month="September";
            break;
        case 10:
            month="October";
            break;
        case 11:
            month="November";
            break;
        case 12:
            month="December";
            break;
    }

    
   System.out.print("Enter the number:");
   int a=sc.nextInt();
   for(int i=0;i<a;i++){
    if(i%2==0){
        System.out.println(i);
    }
   }
    */

   System.out.print("Enter the number :");
   int a=sc.nextInt();
   for(int i=1;i<=10;i++){

    System.out.println(i+" x "+a+" = "+(i*a));
   }
        sc.close();

}
}