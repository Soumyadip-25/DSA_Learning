// Assign Cookies
// Topic: Greedy Algorithm and Sorting

// Problem: You have a number of children, each with a greed factor, and cookies of different sizes.

// A child is satisfied if the cookie size is greater than or equal to their greed factor.

// Find the maximum number of children who can be satisfied.

import java.util.Scanner;
import java.util.Arrays;

public class AssignCookies {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of children: ");
        int n = sc.nextInt();

        int[] greed = new int[n];

        System.out.println("Enter greed factors:");

        for (int i = 0; i < n; i++) {
            greed[i] = sc.nextInt();
        }

        System.out.print("Enter number of cookies: ");
        int m = sc.nextInt();

        int[] cookies = new int[m];

        System.out.println("Enter cookie sizes:");

        for (int i = 0; i < m; i++) {
            cookies[i] = sc.nextInt();
        }

        Arrays.sort(greed);
        Arrays.sort(cookies);

        int i = 0;
        int j = 0;
        int satisfied = 0;

        while (i < n && j < m) {

            if (cookies[j] >= greed[i]) {
                satisfied++;
                i++;
                j++;
            } else {
                j++;
            }
        }

        System.out.println(
            "Maximum satisfied children: " + satisfied
        );

        sc.close();
    }
}