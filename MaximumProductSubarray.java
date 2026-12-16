// Maximum Product Subarray
// Concept: Dynamic Programming + Array

// Problem statement: Given an integer array, find the contiguous subarray having the maximum product.


import java.util.*;

public class MaximumProductSubarray {

    public static int maximumProduct(int[] arr) {

        int maxProduct = arr[0];
        int minProduct = arr[0];

        int result = arr[0];

        for (int i = 1; i < arr.length; i++) {

            int current = arr[i];

            if (current < 0) {

                int temp = maxProduct;
                maxProduct = minProduct;
                minProduct = temp;
            }

            maxProduct = Math.max(
                current,
                maxProduct * current
            );

            minProduct = Math.min(
                current,
                minProduct * current
            );

            result = Math.max(result, maxProduct);
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println(
            "Maximum Product: " + maximumProduct(arr)
        );

        sc.close();
    }
}
