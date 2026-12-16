// Koko Eating Bananas
// Concept: Binary Search on Answer

// Problem statement: Koko has several piles of bananas and h hours to finish eating them.

// She can eat at a fixed speed of k bananas per hour.

// Find the minimum integer speed k required to finish all the bananas within h hours.


import java.util.*;

public class KokoEatingBananas {

    public static long findMinimumSpeed(int[] piles, int h) {

        int left = 1;
        int right = 0;

        for (int pile : piles) {
            right = Math.max(right, pile);
        }

        long answer = right;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            long hours = 0;

            for (int pile : piles) {

                hours += (pile + (long) mid - 1) / mid;
            }

            if (hours <= h) {

                answer = mid;
                right = mid - 1;

            } else {

                left = mid + 1;
            }
        }

        return answer;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of piles: ");
        int n = sc.nextInt();

        int[] piles = new int[n];

        System.out.println("Enter banana piles:");

        for (int i = 0; i < n; i++) {
            piles[i] = sc.nextInt();
        }

        System.out.print("Enter available hours: ");
        int h = sc.nextInt();

        if (n == 0 || h < n) {
            System.out.println("Not possible");
        } else {
            System.out.println(
                "Minimum Eating Speed: " +
                findMinimumSpeed(piles, h)
            );
        }

        sc.close();
    }
}
