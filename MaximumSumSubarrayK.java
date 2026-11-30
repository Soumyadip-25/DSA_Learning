// Maximum Sum Subarray of Size K
// Topic: Sliding Window

// Problem: Given an array and an integer K, find the maximum sum of any continuous subarray containing exactly K elements.

import java.util.Scanner;

public class MaximumSumSubarrayK {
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

        if (k <= 0 || k > n) {
            System.out.println("Invalid value of K.");
            sc.close();
            return;
        }

        int windowSum = 0;

        // Calculate the first window
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }

        int maxSum = windowSum;

        // Slide the window
        for (int i = k; i < n; i++) {

            windowSum = windowSum + arr[i] - arr[i - k];

            if (windowSum > maxSum) {
                maxSum = windowSum;
            }
        }

        System.out.println("Maximum Sum: " + maxSum);

        sc.close();
    }
}