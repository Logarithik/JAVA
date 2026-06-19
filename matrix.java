/*
import java.util.Scanner;

public class matrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int r = sc.nextInt();
        int c = sc.nextInt();

        int[][] a = new int[r][c];

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println();

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}

import java.util.Scanner;

public class matrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter rows and columns:");
        int r = sc.nextInt();
        int c = sc.nextInt();

        int[][] a = new int[r][c];
        int[][] b = new int[r][c];
        int[][] sum = new int[r][c];

        System.out.println("Enter elements for first 2D array:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter elements for second 2D array:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                b[i][j] = sc.nextInt();
            }
        }

        System.out.println("\nFirst 2D Array:");
        displayArray(a, r, c);

        System.out.println("\nSecond 2D Array:");
        displayArray(b, r, c);

        System.out.println("\nSum of both arrays:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                sum[i][j] = a[i][j] + b[i][j];
            }
        }
        displayArray(sum, r, c);

        sc.close();
    }

    public static void displayArray(int[][] arr, int r, int c) {
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
*/
import java.util.Scanner;

public class matrix+ {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter rows and columns:");
        int r = sc.nextInt();
        int c = sc.nextInt();

        int[][] a = new int[r][c];
        int[][] b = new int[r][c];
        int[][] transpose = new int[r][c];
        int[][] sum = new int[r][c];

        System.out.println("Enter elements for first 2D array:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                a[j][i] = sc.nextInt();
            }
        }

        System.out.println("Enter elements for second 2D array:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                b[j][i] = sc.nextInt();
            }
        }

        System.out.println("\nFirst 2D Array:");
        displayArray(a, r, c);

        System.out.println("\nSecond 2D Array:");
        displayArray(b, r, c);

        System.out.println("\nSum of both arrays:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                sum[i][j] = a[i][j] + b[i][j];
            }
        }
        displayArray(sum, r, c);

        transpose(a, transpose, r, c);
        System.out.println("\nTranspose of first array:");
        displayArray(transpose, r, c);

        sc.close();
    }

    public static void displayArray(int[][] arr, int r, int c) {
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print(arr[j][i] + " ");
            }
            System.out.println();
        }
    }

    public static void transpose(int[][] arr,int[][] transpose, int r, int c){
        for(int i=0; i<r; i++){
            for(int j=0; j<c; j++){
                transpose[j][i] = arr[i][j];
            }
        }
    }

}