// Find the Peak Element
// Topic: Binary Search

// Problem: A peak element is an element that is greater than its neighbouring elements. Find the index of any peak element.

// For boundary elements, only the existing neighbour is considered.

import java.util.Scanner;

public class PeakElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Array must not be empty.");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int low = 0;
        int high = n - 1;

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (arr[mid] < arr[mid + 1]) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        System.out.println("Peak element: " + arr[low]);
        System.out.println("Index: " + low);

        sc.close();
    }
}