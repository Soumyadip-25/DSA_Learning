// Jump Game
// Topic: Greedy Algorithm

// Problem: Given an array where each element represents the maximum number of steps you can jump forward from that position, determine whether you can reach the last index.

import java.util.Scanner;

public class JumpGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter jump lengths:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        if (n == 0) {
            System.out.println("false");
            sc.close();
            return;
        }

        int maxReach = 0;
        boolean canReach = true;

        for (int i = 0; i < n; i++) {

            if (i > maxReach) {
                canReach = false;
                break;
            }

            maxReach = Math.max(maxReach, i + arr[i]);
        }

        System.out.println(
            "Can reach the last index: " + canReach
        );

        sc.close();
    }
}