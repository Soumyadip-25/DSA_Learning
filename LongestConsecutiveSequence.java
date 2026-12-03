// Find the Longest Consecutive Sequence
// Topic: Arrays and HashSet

// Problem: Given an unsorted array, find the length of the longest sequence of consecutive numbers.

// The numbers do not need to be next to each other in the original array.

import java.util.Scanner;
import java.util.HashSet;

public class LongestConsecutiveSequence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        HashSet<Integer> set = new HashSet<>();

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            set.add(arr[i]);
        }

        int longest = 0;

        for (int num : set) {

            // Start counting only from the beginning
            // of a consecutive sequence
            if (num == Integer.MIN_VALUE || !set.contains(num - 1)) {

                int current = num;
                int count = 1;

                while (current != Integer.MAX_VALUE
                        && set.contains(current + 1)) {
                    current++;
                    count++;
                }

                longest = Math.max(longest, count);
            }
        }

        System.out.println("Longest Consecutive Sequence: " + longest);

        sc.close();
    }
}