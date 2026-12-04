// Reverse a String Using Recursion
// Topic: Recursion

// Problem: Reverse a given string using recursion without using built-in reverse methods.

import java.util.Scanner;

public class ReverseStringRecursion {

    static String reverse(String str, int index) {

        // Base condition
        if (index < 0) {
            return "";
        }

        // Recursive call
        return str.charAt(index) + reverse(str, index - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        String result = reverse(str, str.length() - 1);

        System.out.println("Reversed string: " + result);

        sc.close();
    }
}