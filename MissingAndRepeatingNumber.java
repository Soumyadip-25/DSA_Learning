// Find the Missing and Repeating Number
// Topic: Arrays and Hashing

// Problem: An array contains numbers from 1 to n. One number is missing, and another number appears twice. Find both.

import java.util.Scanner;
import java.util.HashMap;

public class MissingAndRepeatingNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        HashMap<Integer, Integer> map = new HashMap<>();

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        int missing = -1;
        int repeating = -1;

        for (int i = 1; i <= n; i++) {
            int count = map.getOrDefault(i, 0);

            if (count == 0) {
                missing = i;
            } else if (count == 2) {
                repeating = i;
            }
        }

        System.out.println("Missing number: " + missing);
        System.out.println("Repeating number: " + repeating);

        sc.close();
    }
}