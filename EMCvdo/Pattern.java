/*
package EMCvdo;
import java.util.Scanner;
public class Pattern {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0;i<=n;i++){
            for(int j=0;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        sc.close();
    }
    
}
*/

package EMCvdo;
import java.util.Random;
import java.util.Scanner;
public class Pattern {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        Random rand=new Random();
        int newnum=0;
        while(newnum!=5){
            newnum=rand.nextInt(n);
            System.out.println(newnum);
        }
        
        sc.close();
    }
}
