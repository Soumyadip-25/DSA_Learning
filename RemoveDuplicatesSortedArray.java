// Remove Duplicates from a Sorted Array
// Topic: Two Pointers

// Problem: Given a sorted array, remove duplicate elements in-place and print the unique elements.

import java.util.Scanner;

public class RemoveDuplicatesSortedArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter sorted array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        if (n == 0) {
            System.out.println("Array is empty.");
            sc.close();
            return;
        }

        int j = 0;

        for (int i = 1; i < n; i++) {

            if (arr[i] != arr[j]) {
                j++;
                arr[j] = arr[i];
            }
        }

        int newLength = j + 1;

        System.out.println("Unique elements:");

        for (int i = 0; i < newLength; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println("\nNew length: " + newLength);

        sc.close();
    }
}