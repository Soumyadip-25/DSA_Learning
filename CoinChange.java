// Coin Change Problem
// Topic: Dynamic Programming

// Problem: Given a set of coin denominations and a target amount, find the minimum number of coins required to make that amount. You can use each denomination unlimited times.

import java.util.Scanner;
import java.util.Arrays;

public class CoinChange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of coin types: ");
        int n = sc.nextInt();

        int[] coins = new int[n];

        System.out.println("Enter coin denominations:");

        for (int i = 0; i < n; i++) {
            coins[i] = sc.nextInt();
        }

        System.out.print("Enter target amount: ");
        int amount = sc.nextInt();

        if (amount < 0) {
            System.out.println("Invalid amount.");
            sc.close();
            return;
        }

        for (int coin : coins) {
            if (coin <= 0) {
                System.out.println("Coin values must be positive.");
                sc.close();
                return;
            }
        }

        int[] dp = new int[amount + 1];

        Arrays.fill(dp, amount + 1);

        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {

            for (int coin : coins) {

                if (coin <= i) {
                    dp[i] = Math.min(
                        dp[i],
                        1 + dp[i - coin]
                    );
                }
            }
        }

        if (dp[amount] > amount) {
            System.out.println("Change cannot be made.");
        } else {
            System.out.println("Minimum Coins: " + dp[amount]);
        }

        sc.close();
    }
}