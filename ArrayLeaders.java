// Find the Leaders in an Array
// Topic: Arrays

// Problem: An element is called a leader if it is greater than or equal to every element to its right. Find all leaders in the array.

import java.util.Scanner;

public class ArrayLeaders {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int maxRight = arr[n - 1];

        System.out.println("Leaders in the array:");

        System.out.print(maxRight + " ");

        for (int i = n - 2; i >= 0; i--) {

            if (arr[i] >= maxRight) {
                maxRight = arr[i];
                System.out.print(maxRight + " ");
            }
        }

        sc.close();
    }
}