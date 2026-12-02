// Find the Square Root of a Number
// Topic: Binary Search

// Problem: Find the integer square root of a given non-negative number without using Math.sqrt().

// The answer should be the floor of the actual square root.

import java.util.Scanner;

public class IntegerSquareRoot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        long n = sc.nextLong();

        if (n < 0) {
            System.out.println("Negative numbers are not allowed.");
            sc.close();
            return;
        }

        long low = 0;
        long high = n;
        long answer = 0;

        while (low <= high) {

            long mid = low + (high - low) / 2;

            if (mid <= n / mid && mid != 0) {
                answer = mid;
                low = mid + 1;
            } else if (mid == 0) {
                answer = 0;
                low = 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.println("Integer Square Root: " + answer);

        sc.close();
    }
}