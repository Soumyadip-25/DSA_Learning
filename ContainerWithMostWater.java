// Container With Most Water
// Topic: Two Pointers

// Problem: Given an array where each element represents the height of a vertical line, find two lines that can hold the maximum amount of water.

import java.util.Scanner;

public class ContainerWithMostWater {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of lines: ");
        int n = sc.nextInt();

        int[] height = new int[n];

        System.out.println("Enter heights:");

        for (int i = 0; i < n; i++) {
            height[i] = sc.nextInt();
        }

        int left = 0;
        int right = n - 1;

        long maxWater = 0;

        while (left < right) {

            int width = right - left;

            int minHeight = Math.min(
                height[left], height[right]
            );

            long area = (long) minHeight * width;

            maxWater = Math.max(maxWater, area);

            // Move the pointer with smaller height
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        System.out.println("Maximum Water: " + maxWater);

        sc.close();
    }
}