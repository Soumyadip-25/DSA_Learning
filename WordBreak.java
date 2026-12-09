// Word Break Problem
// Concept: Dynamic Programming + HashSet

// Problem statement: Given a string and a dictionary of words, determine whether the string can be segmented into a sequence of valid dictionary words.


import java.util.*;

public class WordBreak {

    public static boolean wordBreak(String s, Set<String> dictionary) {

        int n = s.length();

        boolean[] dp = new boolean[n + 1];

        dp[0] = true;

        for (int i = 1; i <= n; i++) {

            for (int j = 0; j < i; j++) {

                String word = s.substring(j, i);

                if (dp[j] && dictionary.contains(word)) {

                    dp[i] = true;
                    break;
                }
            }
        }

        return dp[n];
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String s = sc.nextLine();

        System.out.print("Enter dictionary size: ");
        int n = Integer.parseInt(sc.nextLine());

        Set<String> dictionary = new HashSet<>();

        System.out.println("Enter dictionary words:");

        for (int i = 0; i < n; i++) {
            dictionary.add(sc.nextLine());
        }

        if (wordBreak(s, dictionary)) {
            System.out.println("True");
        } else {
            System.out.println("False");
        }

        sc.close();
    }
}


