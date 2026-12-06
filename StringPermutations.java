// Generate All Permutations of a String
// Topic: Backtracking

// Problem: Given a string containing distinct characters, generate all possible arrangements of its characters.

import java.util.Scanner;

public class StringPermutations {

    static void generate(
        char[] arr,
        int index
    ) {

        if (index == arr.length) {
            System.out.println(new String(arr));
            return;
        }

        for (int i = index; i < arr.length; i++) {

            // Swap characters
            char temp = arr[index];
            arr[index] = arr[i];
            arr[i] = temp;

            // Recursive call
            generate(arr, index + 1);

            // Backtrack
            temp = arr[index];
            arr[index] = arr[i];
            arr[i] = temp;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        char[] arr = str.toCharArray();

        System.out.println("All permutations:");

        generate(arr, 0);

        sc.close();
    }
}