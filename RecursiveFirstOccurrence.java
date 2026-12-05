// Find the First Occurrence of a Number Using Recursive Binary Search
// Topic: Recursion and Binary Search

// Problem: Given a sorted array containing duplicate elements, find the first occurrence of a target number using recursive binary search.

import java.util.Scanner;

public class RecursiveFirstOccurrence {

    static int findFirst(int[] arr, int low, int high, int target) {

        if (low > high) {
            return -1;
        }

        int mid = low + (high - low) / 2;

        if (arr[mid] == target) {

            int earlier = findFirst(
                arr, low, mid - 1, target
            );

            if (earlier != -1) {
                return earlier;
            }

            return mid;
        }

        else if (arr[mid] < target) {
            return findFirst(arr, mid + 1, high, target);
        }

        else {
            return findFirst(arr, low, mid - 1, target);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter sorted array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter target: ");
        int target = sc.nextInt();

        int result = findFirst(arr, 0, n - 1, target);

        System.out.println("First Occurrence: " + result);

        sc.close();
    }
}