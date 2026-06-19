package search;

import java.util.Scanner;

public class linearsearch {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int num = sc.nextInt();

        int arr[] = new int[num];

        System.out.println("Enter array elements:");
        for (int i = 0; i < num; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter key to search: ");
        int key = sc.nextInt();

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                System.out.println("Element found at index: " + i);
                sc.close();
                return;
            }
        }

        System.out.println("Element not found");
        sc.close();
    }
}