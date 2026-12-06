// House Robber
// Topic: Dynamic Programming

// Problem: A thief wants to rob houses arranged in a row. Each house contains some money. The thief cannot rob two adjacent houses. Find the maximum amount of money that can be robbed.

import java.util.Scanner;

public class HouseRobber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of houses: ");
        int n = sc.nextInt();

        int[] money = new int[n];

        System.out.println("Enter money in each house:");

        for (int i = 0; i < n; i++) {
            money[i] = sc.nextInt();
        }

        int prev1 = 0;
        int prev2 = 0;

        for (int i = 0; i < n; i++) {

            int current = Math.max(
                prev1,
                prev2 + money[i]
            );

            prev2 = prev1;
            prev1 = current;
        }

        System.out.println("Maximum Money: " + prev1);

        sc.close();
    }
}