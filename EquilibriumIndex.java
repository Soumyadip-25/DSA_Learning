// Find the Equilibrium Index of an Array
// Topic: Prefix Sum

// Problem: Find an index where the sum of all elements to its left equals the sum of all elements to its right.

// The element at the equilibrium index is excluded from both sums.

import java.util.Scanner;

public class EquilibriumIndex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        int totalSum = 0;

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            totalSum += arr[i];
        }

        int leftSum = 0;
        int equilibriumIndex = -1;

        for (int i = 0; i < n; i++) {

            int rightSum = totalSum - leftSum - arr[i];

            if (leftSum == rightSum) {
                equilibriumIndex = i;
                break;
            }

            leftSum += arr[i];
        }

        if (equilibriumIndex != -1) {
            System.out.println("Equilibrium Index: " + equilibriumIndex);
        } else {
            System.out.println("No equilibrium index found.");
        }

        sc.close();
    }
}