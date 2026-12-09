// Largest Rectangle in a Histogram
// Topic: Stack – Monotonic Stack

// Problem: Given an array representing the heights of histogram bars, find the area of the largest rectangle that can be formed.

// Each bar has a width of 1.

import java.util.Scanner;
import java.util.Stack;

public class LargestRectangleHistogram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of bars: ");
        int n = sc.nextInt();

        int[] heights = new int[n];

        System.out.println("Enter histogram heights:");

        for (int i = 0; i < n; i++) {
            heights[i] = sc.nextInt();

            if (heights[i] < 0) {
                System.out.println("Heights cannot be negative.");
                sc.close();
                return;
            }
        }

        Stack<Integer> stack = new Stack<>();

        long maxArea = 0;

        for (int i = 0; i <= n; i++) {

            int currentHeight = (i == n) ? 0 : heights[i];

            while (!stack.isEmpty() &&
                   heights[stack.peek()] > currentHeight) {

                int height = heights[stack.pop()];

                int width;

                if (stack.isEmpty()) {
                    width = i;
                } else {
                    width = i - stack.peek() - 1;
                }

                long area = (long) height * width;

                maxArea = Math.max(maxArea, area);
            }

            if (i < n) {
                stack.push(i);
            }
        }

        System.out.println("Largest Rectangle Area: " + maxArea);

        sc.close();
    }
}