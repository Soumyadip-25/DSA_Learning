// Climbing Stairs
// Topic: Dynamic Programming

// Problem: You are climbing a staircase with n steps. You can climb either 1 step or 2 steps at a time. Find the total number of distinct ways to reach the top.

import java.util.Scanner;

public class ClimbingStairs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of stairs: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Invalid input.");
            sc.close();
            return;
        }

        if (n <= 1) {
            System.out.println("Number of ways: 1");
            sc.close();
            return;
        }

        int first = 1;
        int second = 1;

        for (int i = 2; i <= n; i++) {
            int current = first + second;

            first = second;
            second = current;
        }

        System.out.println("Number of ways: " + second);

        sc.close();
    }
}