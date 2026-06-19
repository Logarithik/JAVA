import java.util.Scanner;
public class While {
    public static void main(String[] args) {
        Scanner sr=new Scanner(System.in);
        System.out.print("Enter the num:");
        int num=sr.nextInt();
        int i=0;
        while(i<=num){
            if(i%2==0){
                System.out.println("Even num in " +num +":" +i);
            }
            i++;
        sr.close();
        }
    }
    
}
