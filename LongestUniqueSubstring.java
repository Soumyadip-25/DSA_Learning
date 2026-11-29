// Find the longest substring without repeating characters
// Find the length of the longest continuous substring containing no repeated characters.


import java.util.Scanner;
import java.util.HashSet;

public class LongestUniqueSubstring {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        HashSet<Character> set = new HashSet<>();

        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < str.length(); right++) {

            char ch = str.charAt(right);

            while (set.contains(ch)) {
                set.remove(str.charAt(left));
                left++;
            }

            set.add(ch);

            maxLength = Math.max(
                maxLength, right - left + 1
            );
        }

        System.out.println("Longest substring length: " + maxLength);

        sc.close();
    }
}
