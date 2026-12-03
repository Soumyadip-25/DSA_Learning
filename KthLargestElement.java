// Find the Kth Largest Element
// Topic: Sorting and Arrays

// Problem: Given an array and an integer K, find the Kth largest element.

import java.util.Scanner;
import java.util.Arrays;

public class KthLargestElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter K: ");
        int k = sc.nextInt();

        if (k < 1 || k > n) {
            System.out.println("Invalid value of K.");
            sc.close();
            return;
        }

        Arrays.sort(arr);

        int result = arr[n - k];

        System.out.println("Kth Largest Element: " + result);

        sc.close();
    }
}