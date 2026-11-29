// Check whether a string is a rotation of another string
// Check whether one string can be obtained by rotating another string.


import java.util.Scanner;

public class StringRotation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String str1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String str2 = sc.nextLine();

        if (str1.length() == str2.length() &&
            (str1 + str1).contains(str2)) {

            System.out.println("Strings are rotations");

        } else {

            System.out.println("Strings are not rotations");
        }

        sc.close();
    }
}
