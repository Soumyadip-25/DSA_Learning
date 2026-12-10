// Trapping Rain Water
// Concept: Two Pointers + Array + Greedy

// Problem statement: Given an array representing the height of bars, calculate how much rainwater can be trapped between the bars after rainfall.


import java.util.*;

public class TrappingRainWater {

    public static int trapWater(int[] height) {

        int left = 0;
        int right = height.length - 1;

        int leftMax = 0;
        int rightMax = 0;

        int water = 0;

        while (left <= right) {

            if (height[left] <= height[right]) {

                if (height[left] >= leftMax) {
                    leftMax = height[left];
                } else {
                    water += leftMax - height[left];
                }

                left++;

            } else {

                if (height[right] >= rightMax) {
                    rightMax = height[right];
                } else {
                    water += rightMax - height[right];
                }

                right--;
            }
        }

        return water;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of bars: ");
        int n = sc.nextInt();

        int[] height = new int[n];

        System.out.println("Enter bar heights:");

        for (int i = 0; i < n; i++) {
            height[i] = sc.nextInt();
        }

        System.out.println(
            "Trapped Water: " + trapWater(height)
        );

        sc.close();
    }
}
