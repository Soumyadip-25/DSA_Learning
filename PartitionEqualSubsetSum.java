// Partition Equal Subset Sum
// Concept: Dynamic Programming + 0/1 Knapsack

// Problem statement: Given an array of positive integers, determine whether it can be divided into two subsets having equal sums.


import java.util.*;

public class PartitionEqualSubsetSum {

    public static boolean canPartition(int[] arr) {

        int totalSum = 0;

        for (int num : arr) {
            totalSum += num;
        }

        if (totalSum % 2 != 0) {
            return false;
        }

        int target = totalSum / 2;

        boolean[] dp = new boolean[target + 1];

        dp[0] = true;

        for (int num : arr) {

            for (int j = target; j >= num; j--) {

                dp[j] = dp[j] || dp[j - num];
            }
        }

        return dp[target];
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter positive elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println(
            "Can be partitioned: " + canPartition(arr)
        );

        sc.close();
    }
}
