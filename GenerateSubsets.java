// Generate All Subsets of an Array
// Topic: Backtracking

// Problem: Given an array of distinct integers, generate all possible subsets, including the empty subset and the complete array.

import java.util.Scanner;
import java.util.ArrayList;

public class GenerateSubsets {

    static void generate(
        int[] arr,
        int index,
        ArrayList<Integer> current
    ) {

        // Base condition
        if (index == arr.length) {
            System.out.println(current);
            return;
        }

        // Include the current element
        current.add(arr[index]);

        generate(arr, index + 1, current);

        // Backtrack: Remove the current element
        current.remove(current.size() - 1);

        // Exclude the current element
        generate(arr, index + 1, current);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter distinct array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("All possible subsets:");

        generate(arr, 0, new ArrayList<Integer>());

        sc.close();
    }
}