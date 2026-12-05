// Find the Minimum Element in a Rotated Sorted Array
// Topic: Binary Search

// Problem: A sorted array has been rotated at an unknown position. Find its minimum element using binary search.

// Assume all elements are distinct.

import java.util.Scanner;

public class MinimumInRotatedArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid array size.");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter rotated sorted array:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int low = 0;
        int high = n - 1;

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (arr[mid] > arr[high]) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        System.out.println("Minimum Element: " + arr[low]);

        sc.close();
    }
}