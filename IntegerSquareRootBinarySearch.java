// Find Square Root Using Binary Search
// Concept: Binary Search + Mathematics

// Problem statement: Given a non-negative integer n, find its integer square root without using Math.sqrt().

// The integer square root is the largest integer whose square is less than or equal to n.


import java.util.*;

public class IntegerSquareRootBinarySearch {

    public static long findSquareRoot(long n) {

        if (n < 2) {
            return n;
        }

        long left = 1;
        long right = n / 2;
        long answer = 0;

        while (left <= right) {

            long mid = left + (right - left) / 2;

            if (mid <= n / mid) {

                answer = mid;
                left = mid + 1;

            } else {

                right = mid - 1;
            }
        }

        return answer;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a non-negative integer: ");
        long n = sc.nextLong();

        if (n < 0) {
            System.out.println("Invalid input");
        } else {
            System.out.println(
                "Integer Square Root: " + findSquareRoot(n)
            );
        }

        sc.close();
    }
}
