// Minimum Number of Platforms Required
// Topic: Greedy Algorithm and Sorting

// Problem: Given the arrival and departure times of trains, find the minimum number of platforms required so that no train has to wait.

import java.util.Scanner;
import java.util.Arrays;

public class MinimumPlatforms {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of trains: ");
        int n = sc.nextInt();

        int[] arrival = new int[n];
        int[] departure = new int[n];

        System.out.println("Enter arrival times:");

        for (int i = 0; i < n; i++) {
            arrival[i] = sc.nextInt();
        }

        System.out.println("Enter departure times:");

        for (int i = 0; i < n; i++) {
            departure[i] = sc.nextInt();
        }

        Arrays.sort(arrival);
        Arrays.sort(departure);

        int platforms = 0;
        int maxPlatforms = 0;

        int i = 0;
        int j = 0;

        while (i < n && j < n) {

            // A train arrives before the previous
            // train departs
            if (arrival[i] <= departure[j]) {
                platforms++;
                maxPlatforms = Math.max(maxPlatforms, platforms);
                i++;
            }

            else {
                platforms--;
                j++;
            }
        }

        System.out.println("Minimum Platforms: " + maxPlatforms);

        sc.close();
    }
}