import java.util.Scanner;
public class Dowhile {
    public static void main(String[] args) {
        Scanner sr= new Scanner(System.in);
        System.out.print("Enter number:");
        int num=sr.nextInt();
        int i=0;
        do{
            if(i%2==0){
                System.out.println(i);            
            }
            i++;
        }while(i<=num);
        sr.close();
        }
    }

