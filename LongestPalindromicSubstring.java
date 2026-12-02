// Find the Longest Palindromic Substring
// Topic: Strings

// Problem: Find the longest substring that reads the same forward and backward.

import java.util.Scanner;

public class LongestPalindromicSubstring {

    static int expandAroundCenter(String s, int left, int right) {

        while (left >= 0 && right < s.length()
                && s.charAt(left) == s.charAt(right)) {

            left--;
            right++;
        }

        return right - left - 1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        if (s.length() == 0) {
            System.out.println("Empty string.");
            sc.close();
            return;
        }

        int start = 0;
        int maxLength = 0;

        for (int i = 0; i < s.length(); i++) {

            // Odd length palindrome
            int len1 = expandAroundCenter(s, i, i);

            // Even length palindrome
            int len2 = expandAroundCenter(s, i, i + 1);

            int currentLength = Math.max(len1, len2);

            if (currentLength > maxLength) {
                maxLength = currentLength;
                start = i - (currentLength - 1) / 2;
            }
        }

        String result = s.substring(start, start + maxLength);

        System.out.println("Longest Palindromic Substring: " + result);

        sc.close();
    }
}