// Longest Repeating Character Replacement
// Concept: Sliding Window + HashMap

// Problem statement: Given a string containing uppercase English letters and an integer k, find the length of the longest substring that can be converted into a string containing the same character by replacing at most k characters.


import java.util.*;

public class LongestRepeatingCharacterReplacement {

    public static int characterReplacement(String s, int k) {

        int[] frequency = new int[26];

        int left = 0;
        int maxFrequency = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {

            char current = s.charAt(right);

            frequency[current - 'A']++;

            maxFrequency = Math.max(
                maxFrequency,
                frequency[current - 'A']
            );

            int windowLength = right - left + 1;

            while (windowLength - maxFrequency > k) {

                frequency[s.charAt(left) - 'A']--;

                left++;

                windowLength = right - left + 1;
            }

            maxLength = Math.max(maxLength, windowLength);
        }

        return maxLength;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter uppercase string: ");
        String s = sc.nextLine();

        System.out.print("Enter replacement limit: ");
        int k = sc.nextInt();

        System.out.println(
            "Longest Repeating Substring Length: " +
            characterReplacement(s, k)
        );

        sc.close();
    }
}
