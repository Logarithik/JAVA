import java.util.Scanner;
public class Bus {
    public static void main(String[] args) {
        Scanner sr=new Scanner(System.in);
        System.out.print("Enter the number:");
        int n=sr.nextInt();
        for(int i=1;i<=n;i++){
            if(i%7==0 || i%10==7 ){
                System.out.print("BUZZ ");
                
            }
            else{
                System.out.print(i);
            }
            if(i!=n)
                System.out.print(" , ");
            
        }
        sr.close();
    }
    
}
