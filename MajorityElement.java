// Find the majority element using HashMap
// Find the element that appears more than n/2 times in an array.


import java.util.Scanner;
import java.util.HashMap;

public class MajorityElement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter element: ");
            arr[i] = sc.nextInt();
        }

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : arr) {

            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        boolean found = false;

        for (int num : map.keySet()) {

            if (map.get(num) > n / 2) {

                System.out.println("Majority element: " + num);

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No majority element found");
        }

        sc.close();
    }
}
