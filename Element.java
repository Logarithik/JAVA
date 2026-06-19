/*
import java.util.Scanner;

class Element {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input rows and columns
        System.out.print("Enter rows: ");
        int r = sc.nextInt();
        System.out.print("Enter columans: ");
        int c = sc.nextInt();

        int[][] arr = new int[r][c];

        // Input elements
        System.out.println("Enter elements:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        // 1️⃣ Sum of rows
        System.out.println("\nRow sums:");
        for (int i = 0; i < r; i++) {
            int rowSum = 0;
            for (int j = 0; j < c; j++) {
                rowSum += arr[i][j];
            }
            System.out.println("Row " + i + " = " + rowSum);
        }

        // 1️⃣ Sum of columns
        System.out.println("\nColumn sums:");
        for (int j = 0; j < c; j++) {
            int colSum = 0;
            for (int i = 0; i < r; i++) {
                colSum += arr[i][j];
            }
            System.out.println("Column " + j + " = " + colSum);
        }

        // 2️⃣ Max and Min
        int max = arr[0][0];
        int min = arr[0][0];

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (arr[i][j] > max)
                    max = arr[i][j];
                if (arr[i][j] < min)
                    min = arr[i][j];
            }
        }

        System.out.println("\nMaximum element = " + max);
        System.out.println("Minimum element = " + min);

        // 3️⃣ Sum of diagonal elements (only if square matrix)
        if (r == c) {
            int diagSum = 0;
            for (int i = 0; i < r; i++) {
                diagSum += arr[i][i];           // Primary diagonal
                diagSum += arr[i][r - i - 1];   // Secondary diagonal
            }

            if (r % 2 == 1) {
                diagSum -= arr[r / 2][r / 2]; // Remove duplicate middle
            }

            System.out.println("\nSum of diagonal elements = " + diagSum);
        } else {
            System.out.println("\nDiagonal sum not possible (not a square matrix)");
        }

        // 4️⃣ Boundary elements
        System.out.println("\nBoundary elements:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (i == 0 || i == r - 1 || j == 0 || j == c - 1) {
                    System.out.print(arr[i][j] + " ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }

        sc.close();
    }
}

*/


