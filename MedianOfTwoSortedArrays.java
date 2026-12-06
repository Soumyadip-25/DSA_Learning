// Find the Median of Two Sorted Arrays
// Topic: Binary Search

// Problem: Given two sorted arrays, find the median of the combined sorted array without completely merging them.

import java.util.Scanner;

public class MedianOfTwoSortedArrays {

    static double findMedian(int[] a, int[] b) {

        // Always binary search the smaller array
        if (a.length > b.length) {
            return findMedian(b, a);
        }

        int n = a.length;
        int m = b.length;

        int low = 0;
        int high = n;

        while (low <= high) {

            int cutA = low + (high - low) / 2;
            int cutB = (n + m + 1) / 2 - cutA;

            int leftA = (cutA == 0)
                ? Integer.MIN_VALUE : a[cutA - 1];

            int rightA = (cutA == n)
                ? Integer.MAX_VALUE : a[cutA];

            int leftB = (cutB == 0)
                ? Integer.MIN_VALUE : b[cutB - 1];

            int rightB = (cutB == m)
                ? Integer.MAX_VALUE : b[cutB];

            if (leftA <= rightB && leftB <= rightA) {

                if ((n + m) % 2 == 0) {

                    return ((double) Math.max(leftA, leftB)
                        + Math.min(rightA, rightB)) / 2.0;
                }

                return Math.max(leftA, leftB);
            }

            else if (leftA > rightB) {
                high = cutA - 1;
            }

            else {
                low = cutA + 1;
            }
        }

        throw new IllegalArgumentException(
            "Arrays must be sorted."
        );
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first array size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter first sorted array:");

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter second array size: ");
        int m = sc.nextInt();

        int[] b = new int[m];

        System.out.println("Enter second sorted array:");

        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
        }

        if (n + m == 0) {
            System.out.println("Both arrays cannot be empty.");
        } else {
            System.out.println(
                "Median: " + findMedian(a, b)
            );
        }

        sc.close();
    }
}