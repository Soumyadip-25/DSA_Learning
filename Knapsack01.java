// 0/1 Knapsack Problem
// Topic: Dynamic Programming

// Problem: Given n items, each having a weight and value, find the maximum total value that can fit into a knapsack of capacity W.

// Each item can either be selected once or not selected at all.

import java.util.Scanner;

public class Knapsack01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();

        int[] weight = new int[n];
        int[] value = new int[n];

        System.out.println("Enter item weights:");
        for (int i = 0; i < n; i++) {
            weight[i] = sc.nextInt();

            if (weight[i] <= 0) {
                System.out.println("Weights must be positive.");
                sc.close();
                return;
            }
        }

        System.out.println("Enter item values:");
        for (int i = 0; i < n; i++) {
            value[i] = sc.nextInt();

            if (value[i] < 0) {
                System.out.println("Values cannot be negative.");
                sc.close();
                return;
            }
        }

        System.out.print("Enter knapsack capacity: ");
        int W = sc.nextInt();

        if (W < 0) {
            System.out.println("Invalid capacity.");
            sc.close();
            return;
        }

        int[][] dp = new int[n + 1][W + 1];

        for (int i = 1; i <= n; i++) {

            for (int w = 0; w <= W; w++) {

                // Do not select current item
                dp[i][w] = dp[i - 1][w];

                // Select current item if it fits
                if (weight[i - 1] <= w) {

                    dp[i][w] = Math.max(
                        dp[i][w],
                        value[i - 1]
                            + dp[i - 1][w - weight[i - 1]]
                    );
                }
            }
        }

        System.out.println("Maximum Value: " + dp[n][W]);

        sc.close();
    }
}