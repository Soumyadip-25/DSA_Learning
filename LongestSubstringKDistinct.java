// Longest Substring with At Most K Distinct Characters
// Topic: Sliding Window and HashMap

// Problem: Given a string and an integer K, find the length of the longest substring containing at most K distinct characters.

import java.util.Scanner;
import java.util.HashMap;

public class LongestSubstringKDistinct {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        System.out.print("Enter K: ");
        int k = sc.nextInt();

        if (k < 0) {
            System.out.println("Invalid K.");
            sc.close();
            return;
        }

        HashMap<Character, Integer> map = new HashMap<>();

        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < str.length(); right++) {

            char ch = str.charAt(right);

            map.put(ch, map.getOrDefault(ch, 0) + 1);

            while (map.size() > k) {

                char leftChar = str.charAt(left);

                map.put(
                    leftChar,
                    map.get(leftChar) - 1
                );

                if (map.get(leftChar) == 0) {
                    map.remove(leftChar);
                }

                left++;
            }

            maxLength = Math.max(
                maxLength,
                right - left + 1
            );
        }

        System.out.println(
            "Longest Substring Length: " + maxLength
        );

        sc.close();
    }
}