// Find the Intersection of Two Arrays
// Topic: HashSet

// Problem: Given two arrays, find the common distinct elements present in both arrays.

import java.util.Scanner;
import java.util.HashSet;

public class IntersectionOfArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of first array: ");
        int n = sc.nextInt();

        int[] arr1 = new int[n];

        System.out.println("Enter first array elements:");

        for (int i = 0; i < n; i++) {
            arr1[i] = sc.nextInt();
        }

        System.out.print("Enter size of second array: ");
        int m = sc.nextInt();

        int[] arr2 = new int[m];

        System.out.println("Enter second array elements:");

        for (int i = 0; i < m; i++) {
            arr2[i] = sc.nextInt();
        }

        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> result = new HashSet<>();

        // Store first array elements
        for (int num : arr1) {
            set.add(num);
        }

        // Find common elements
        for (int num : arr2) {

            if (set.contains(num)) {
                result.add(num);
            }
        }

        System.out.println("Intersection:");

        for (int num : result) {
            System.out.print(num + " ");
        }

        sc.close();
    }
}