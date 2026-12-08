// Minimum Path Sum in a Grid
// Topic: Dynamic Programming

// Problem: Given a grid containing non-negative numbers, find the minimum sum of a path from the top-left corner to the bottom-right corner.

import java.util.Scanner;

public class MinimumPathSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows: ");
        int rows = sc.nextInt();

        System.out.print("Enter columns: ");
        int cols = sc.nextInt();

        if (rows <= 0 || cols <= 0) {
            System.out.println("Invalid grid size.");
            sc.close();
            return;
        }

        int[][] grid = new int[rows][cols];

        System.out.println("Enter grid elements:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                grid[i][j] = sc.nextInt();

                if (grid[i][j] < 0) {
                    System.out.println(
                        "Grid values must be non-negative."
                    );
                    sc.close();
                    return;
                }
            }
        }

        long[][] dp = new long[rows][cols];

        dp[0][0] = grid[0][0];

        // First column
        for (int i = 1; i < rows; i++) {
            dp[i][0] = dp[i - 1][0] + grid[i][0];
        }

        // First row
        for (int j = 1; j < cols; j++) {
            dp[0][j] = dp[0][j - 1] + grid[0][j];
        }

        // Remaining cells
        for (int i = 1; i < rows; i++) {

            for (int j = 1; j < cols; j++) {

                dp[i][j] = grid[i][j] + Math.min(
                    dp[i - 1][j],
                    dp[i][j - 1]
                );
            }
        }

        System.out.println(
            "Minimum Path Sum: " + dp[rows - 1][cols - 1]
        );

        sc.close();
    }
}