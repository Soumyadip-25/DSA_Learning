// Longest Increasing Subsequence (LIS)
// Concept: Dynamic Programming + Binary Search

// Problem statement: Given an array of integers, find the length of the longest strictly increasing subsequence.

// A subsequence maintains the original relative order of elements but does not need to be contiguous.


import java.util.*;

public class LongestIncreasingSubsequence {

    public static int findLIS(int[] arr) {

        ArrayList<Integer> tails = new ArrayList<>();

        for (int num : arr) {

            int left = 0;
            int right = tails.size();

            // Find first element >= num
            while (left < right) {

                int mid = left + (right - left) / 2;

                if (tails.get(mid) < num) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }

            if (left == tails.size()) {
                tails.add(num);
            } else {
                tails.set(left, num);
            }
        }

        return tails.size();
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
            "Length of LIS: " + findLIS(arr)
        );

        sc.close();
    }
}
