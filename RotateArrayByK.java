// Rotate an Array by K Positions
// Topic: Array Manipulation

// Problem: Rotate an array to the right by K positions.

import java.util.Scanner;

public class RotateArrayByK {

    static void reverse(int[] arr, int start, int end) {

        while (start < end) {

            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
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

        System.out.print("Enter rotation count K: ");
        int k = sc.nextInt();

        if (n == 0) {
            System.out.println("Array is empty.");
            sc.close();
            return;
        }

        k = ((k % n) + n) % n;

        // Reverse the entire array
        reverse(arr, 0, n - 1);

        // Reverse first K elements
        reverse(arr, 0, k - 1);

        // Reverse remaining elements
        reverse(arr, k, n - 1);

        System.out.println("Rotated array:");

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}