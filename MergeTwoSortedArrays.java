// Merge Two Sorted Arrays
// Topic: Two Pointers

// Problem: Given two sorted arrays, merge them into one sorted array.

import java.util.Scanner;

public class MergeTwoSortedArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of first array: ");
        int n = sc.nextInt();

        int[] arr1 = new int[n];

        System.out.println("Enter first sorted array:");

        for (int i = 0; i < n; i++) {
            arr1[i] = sc.nextInt();
        }

        System.out.print("Enter size of second array: ");
        int m = sc.nextInt();

        int[] arr2 = new int[m];

        System.out.println("Enter second sorted array:");

        for (int i = 0; i < m; i++) {
            arr2[i] = sc.nextInt();
        }

        int[] result = new int[n + m];

        int i = 0;
        int j = 0;
        int k = 0;

        // Compare elements of both arrays
        while (i < n && j < m) {

            if (arr1[i] <= arr2[j]) {
                result[k] = arr1[i];
                i++;
            } else {
                result[k] = arr2[j];
                j++;
            }

            k++;
        }

        // Copy remaining elements of first array
        while (i < n) {
            result[k] = arr1[i];
            i++;
            k++;
        }

        // Copy remaining elements of second array
        while (j < m) {
            result[k] = arr2[j];
            j++;
            k++;
        }

        System.out.println("Merged sorted array:");

        for (int x = 0; x < n + m; x++) {
            System.out.print(result[x] + " ");
        }

        sc.close();
    }
}